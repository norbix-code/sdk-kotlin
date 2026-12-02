package ai.norbix.sdk.core

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.net.URI
import java.net.URLEncoder
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.nio.charset.StandardCharsets
import java.time.Duration

/**
 * Authorization scope of a single request.
 *
 * - [PROJECT]          — needs `apiKey` or `bearerToken`; the project id goes
 *                        out as the `norbix-project-id` header.
 * - [ACCOUNT]          — also needs an account id (`norbix-account-id` header).
 * - [UNAUTHENTICATED]  — used by login / public endpoints.
 * - [OPTIONAL]         — auth is sent when the client has a token, never
 *                        required — used by the signed notification preview links.
 */
enum class Scope { PROJECT, ACCOUNT, UNAUTHENTICATED, OPTIONAL }

/**
 * Mutable runtime config for [Transport]. One Transport == one base URL,
 * so each top-level client (NorbixApi, NorbixHub) owns its own instance.
 */
data class TransportConfig(
    var apiKey: String? = null,
    var bearerToken: String? = null,
    var projectId: String,
    var accountId: String? = null,
    /**
     * Project environment every request targets, sent as the `norbix-env`
     * header. `PROD` (the default) sends no header; a non-PROD env scopes every
     * read and write to that environment's integrations.
     */
    var env: String = "PROD",
    /**
     * Norbix region every request targets (e.g. `nb-eu-germany`), sent as the
     * `nb-region` header. Unlike [env] there is no default region: when unset
     * (`null`, the default) no header is sent and the backend picks its own
     * default.
     */
    var region: String? = null,
    /**
     * Language every request asks for, sent as the standard `Accept-Language`
     * header (e.g. `lt` or `lt-LT, en;q=0.8`; q-values are honoured by the
     * gateway). Like [region] there is no default: when unset (`null`, the
     * default) no header is sent and the gateway answers in the project's
     * default language. The answer names its language in `Content-Language`.
     */
    var language: String? = null,
    var baseUrl: String,
    var version: String = "v3",
    var timeoutMs: Long = 30_000,
    var defaultHeaders: Map<String, String> = emptyMap(),
    /**
     * Round 1 switch, kept for source compatibility: a non-null value turns
     * on [useProjectHost]. The value itself is no longer read.
     */
    @Deprecated("Use useProjectHost; the project host now follows from baseUrl itself (projectApiBaseUrl).")
    var projectHostBaseUrl: String? = null,
    /**
     * When `true`, every call goes to the project's own host worked out from
     * [baseUrl] and the current project id by [projectApiBaseUrl] — e.g.
     * `https://pr-<32 hex>.api.norbix.ai` on a norbix.ai address, or a
     * `{projectHostLabel}` template filled in — and so do browser links
     * (the social sign-in start). Only the API client sets it; the Hub never does.
     */
    var useProjectHost: Boolean = false,
    /**
     * Called when the server renews the stored bearer token. A project user's
     * token lives a sliding 12 hours (30 days with `rememberMe`), never more
     * than 90 days from sign-in; while it is in use, an answer may carry a
     * fresh token in the `norbix-session-token` header. The client then uses
     * the new token for every later call and calls this so the app can save
     * it (the old token still works until it expires).
     *
     * Only for the stored token ([bearerToken], `login`, `setBearerToken`):
     * never for an API key or a per-call `bearerToken`.
     */
    var onSessionToken: ((String) -> Unit)? = null,
)

/** The response header that carries a renewed bearer token (sessions, D18). */
const val SESSION_TOKEN_HEADER: String = "norbix-session-token"

class Transport(
    var config: TransportConfig,
    private val client: HttpClient = HttpClient.newBuilder()
        .connectTimeout(Duration.ofMillis(config.timeoutMs))
        .build(),
    private val gson: Gson = Gson(),
) : AutoCloseable {
    fun send(
        path: String,
        method: String,
        request: Map<String, Any?> = emptyMap(),
        scope: Scope = Scope.PROJECT,
        bearerToken: String? = null,
        timeoutMs: Long? = null,
        env: String? = null,
        region: String? = null,
        language: String? = null,
    ): Any? {
        val builder = buildRequest(
            path = path,
            method = method,
            request = request,
            scope = scope,
            bearerToken = bearerToken,
            timeoutMs = timeoutMs,
            env = env,
            region = region,
            language = language,
        )
        val sentToken = storedTokenSent(scope, bearerToken)

        val response = try {
            client.send(builder.build(), HttpResponse.BodyHandlers.ofString())
        } catch (ex: Exception) {
            throw NorbixError(code = "NORBIX_NETWORK_ERROR", message = ex.message ?: "Network error")
        }
        takeSessionToken(response, sentToken)

        if (response.statusCode() >= 400) {
            throw NorbixError.fromBody(
                status = response.statusCode(),
                parsed = parseJsonObject(response.body()),
                raw = response.body(),
                retryAfterSeconds = retryAfterSecondsOf(response),
            )
        }
        if (response.body().isBlank()) return null
        val parsed = gson.fromJson(response.body(), Any::class.java)

        // A 2xx does not mean the call worked: the gateway answers a business
        // refusal with HTTP 200 and responseStatus.isSuccess = false, and that
        // is a failure the caller must see (10b-files, issue #67). File
        // content goes through sendBytes and never reaches this line.
        if (NorbixError.saysItFailed(parsed)) {
            throw NorbixError.fromBody(
                status = response.statusCode(),
                parsed = parseJsonObject(response.body()),
                raw = parsed,
                retryAfterSeconds = retryAfterSecondsOf(response),
            )
        }
        return parsed
    }

    /**
     * Send a request and return the whole answer — status, headers and the
     * untouched body.
     *
     * Same credentials, environment, region and language headers as [send], and the
     * same [NorbixError] for any status of 400 or more, but nothing is parsed.
     * Use it when a header of the answer matters — the `Mcp-Session-Id` the
     * MCP endpoint issues on `initialize` — or when the body may be an SSE
     * stream instead of JSON. [body] is sent as is (`application/json`);
     * [query] goes into the URL; [headers] are added last and win.
     */
    fun sendRaw(
        path: String,
        method: String,
        body: String? = null,
        query: Map<String, Any?> = emptyMap(),
        headers: Map<String, String> = emptyMap(),
        scope: Scope = Scope.PROJECT,
        accept: String = "application/json",
    ): RawResponse {
        // Built as a GET so the query lands in the URL; the real verb and the
        // raw body are set right after.
        val builder = buildRequest(
            path = path,
            method = "GET",
            request = query,
            scope = scope,
            bearerToken = null,
            timeoutMs = null,
            env = null,
            region = null,
            language = null,
            accept = accept,
        )
        if (body != null) builder.setHeader("Content-Type", "application/json")
        headers.forEach { (k, v) -> builder.setHeader(k, v) }
        // An Authorization of the caller's own replaces the stored token, so
        // a renewal of the answer is not for this client.
        val sentToken = if (headers.keys.any { it.equals("Authorization", ignoreCase = true) }) {
            null
        } else {
            storedTokenSent(scope, null)
        }
        builder.method(
            method,
            if (body == null) HttpRequest.BodyPublishers.noBody() else HttpRequest.BodyPublishers.ofString(body),
        )

        val response = try {
            client.send(builder.build(), HttpResponse.BodyHandlers.ofString())
        } catch (ex: Exception) {
            throw NorbixError(code = "NORBIX_NETWORK_ERROR", message = ex.message ?: "Network error")
        }
        takeSessionToken(response, sentToken)
        if (response.statusCode() >= 400) {
            throw NorbixError.fromBody(
                status = response.statusCode(),
                parsed = parseJsonObject(response.body()),
                raw = response.body(),
                retryAfterSeconds = retryAfterSecondsOf(response),
            )
        }
        return RawResponse(
            statusCode = response.statusCode(),
            headers = response.headers().map(),
            body = response.body(),
        )
    }

    /**
     * The base URL a call goes to right now.
     *
     * For the API client that is [projectApiBaseUrl]`.project` of
     * [TransportConfig.baseUrl], worked out from the current project id on
     * every call, so the host and the `norbix-project-id` header always name
     * the same project. On norbix.ai it carries no region label: the
     * project's DNS record already points at its region. An address that
     * serves no project hosts, a project id that does not decode and the Hub
     * keep [TransportConfig.baseUrl] (a template without its label).
     */
    fun requestBaseUrl(): String =
        if (projectHostOn()) projectApiBaseUrl(config.baseUrl, config.projectId).project else config.baseUrl

    /**
     * The shared address under [requestBaseUrl]: no project label, no
     * `{projectHostLabel}`. No SDK link is built on it any more (the social
     * sign-in start moved to [requestBaseUrl]); kept for callers that read it.
     */
    fun sharedBaseUrl(): String =
        if (projectHostOn()) projectApiBaseUrl(config.baseUrl, config.projectId).shared else config.baseUrl

    @Suppress("DEPRECATION")
    private fun projectHostOn(): Boolean = config.useProjectHost || config.projectHostBaseUrl != null

    /**
     * Builds the HTTP request every call shares: URL, body, credentials and
     * the environment / region / language selectors.
     */
    internal fun buildRequest(
        path: String,
        method: String,
        request: Map<String, Any?>,
        scope: Scope,
        bearerToken: String?,
        timeoutMs: Long?,
        env: String?,
        region: String?,
        language: String?,
        accept: String = "application/json",
    ): HttpRequest.Builder {
        if (scope == Scope.ACCOUNT && config.accountId.isNullOrBlank()) {
            throw NorbixError(
                code = "NORBIX_ACCOUNT_SCOPE_REQUIRED",
                message = "This endpoint is account-scoped. Configure accountId on the client.",
            )
        }

        val built = buildUrlAndBody(requestBaseUrl(), path, method, config.version, request)

        val builder = HttpRequest.newBuilder()
            .uri(URI.create(built.url))
            .timeout(Duration.ofMillis(timeoutMs ?: config.timeoutMs))
            .header("Accept", accept)
        config.defaultHeaders.forEach { (k, v) -> builder.header(k, v) }

        if (scope == Scope.OPTIONAL) {
            // Auth is sent when the client has a token, never required — the
            // signed notification preview links open with the hash alone.
            val token = bearerToken ?: config.bearerToken ?: config.apiKey
            if (!token.isNullOrBlank()) builder.header("Authorization", "Bearer $token")
        } else if (scope != Scope.UNAUTHENTICATED) {
            val token = bearerToken ?: config.bearerToken ?: config.apiKey
            if (token.isNullOrBlank()) {
                throw NorbixError(
                    code = "NORBIX_NOT_AUTHENTICATED",
                    message = "Not authenticated. Set apiKey/bearerToken or login first.",
                )
            }
            builder.header("Authorization", "Bearer $token")
        }

        // Tenant scope headers. `norbix-project-id` / `norbix-account-id` are the
        // only names the gateway reads from callers (RequestProjectHeader); each
        // is sent only when set, like the TypeScript SDK.
        if (config.projectId.isNotBlank()) builder.header("norbix-project-id", config.projectId)
        config.accountId?.takeIf { it.isNotBlank() }?.let { builder.header("norbix-account-id", it) }

        // Environment selector: per-call override wins over the client default.
        // "PROD" is the backend default, so the header is omitted for it.
        val resolvedEnv = env ?: config.env
        if (!resolvedEnv.isNullOrBlank() && resolvedEnv != "PROD") {
            builder.header("norbix-env", resolvedEnv)
        }

        // Region selector: per-call override wins over the client default.
        // There is no default region, so the header is sent only when resolved.
        val resolvedRegion = region ?: config.region
        if (!resolvedRegion.isNullOrBlank()) {
            builder.header("nb-region", resolvedRegion)
        }

        // Language selector: per-call override wins over the client default.
        // There is no default language, so the header is sent only when
        // resolved; the gateway then falls back to the project default.
        val resolvedLanguage = language ?: config.language
        if (!resolvedLanguage.isNullOrBlank()) {
            builder.setHeader("Accept-Language", resolvedLanguage)
        }

        val bodyPublisher = if (built.body == null) {
            HttpRequest.BodyPublishers.noBody()
        } else {
            builder.header("Content-Type", "application/json")
            HttpRequest.BodyPublishers.ofString(gson.toJson(built.body))
        }
        builder.method(method, bodyPublisher)

        return builder
    }

    /**
     * Same request pipeline as [send], but the success body is handed back as
     * raw bytes instead of being parsed as JSON. Use it for file content: a
     * PDF or a PNG put through a JSON parser is either an exception or
     * silently corrupt text.
     *
     * Errors are mapped exactly as in [send] — on a failure the body is JSON,
     * not a file.
     */
    fun sendBytes(
        path: String,
        method: String = "GET",
        request: Map<String, Any?> = emptyMap(),
        scope: Scope = Scope.PROJECT,
        bearerToken: String? = null,
        timeoutMs: Long? = null,
        env: String? = null,
        region: String? = null,
        language: String? = null,
    ): ByteArray {
        val builder = buildRequest(
            path = path,
            method = method,
            request = request,
            scope = scope,
            bearerToken = bearerToken,
            timeoutMs = timeoutMs,
            env = env,
            region = region,
            language = language,
            accept = "*/*",
        )
        val sentToken = storedTokenSent(scope, bearerToken)

        val response = try {
            client.send(builder.build(), HttpResponse.BodyHandlers.ofByteArray())
        } catch (ex: Exception) {
            throw NorbixError(code = "NORBIX_NETWORK_ERROR", message = ex.message ?: "Network error")
        }
        takeSessionToken(response, sentToken)

        if (response.statusCode() >= 400) {
            val text = String(response.body(), StandardCharsets.UTF_8)
            throw NorbixError.fromBody(
                status = response.statusCode(),
                parsed = parseJsonObject(text),
                raw = text,
                retryAfterSeconds = retryAfterSecondsOf(response),
            )
        }
        // A success here is a file, not a document, so there is no
        // responseStatus to check — the bytes go back untouched.
        return response.body()
    }

    /**
     * The stored bearer token when this request carries it, else `null`: the
     * request is anonymous, carries a per-call token, or (no stored bearer
     * token) the API key. Only the stored bearer token may be renewed.
     */
    private fun storedTokenSent(scope: Scope, perCallToken: String?): String? {
        if (scope == Scope.UNAUTHENTICATED || perCallToken != null) return null
        return config.bearerToken?.takeIf { it.isNotBlank() }
    }

    /**
     * Sessions (D18): an answer to a request that carried the stored bearer
     * token may bring a renewed one in `norbix-session-token`. Swap it in and
     * tell the app. Never for an API key, a per-call token, an empty header,
     * or a token that was replaced while the request was in flight.
     */
    private fun takeSessionToken(response: HttpResponse<*>, sentToken: String?) {
        if (sentToken == null) return
        val renewed = response.headers().firstValue(SESSION_TOKEN_HEADER).orElse(null)?.trim()
        if (renewed.isNullOrEmpty() || renewed == sentToken) return
        val swapped = synchronized(this) {
            if (config.bearerToken != sentToken) {
                false
            } else {
                config.bearerToken = renewed
                true
            }
        }
        if (swapped) config.onSessionToken?.invoke(renewed)
    }

    override fun close() {
        // java.net.http.HttpClient does not expose close() on JDK 17.
        // Hook kept for future migrations (e.g. OkHttp / Ktor client).
    }

    /**
     * The full URL of a `GET` route that a browser navigates to (a link or a
     * redirect, not a call). A navigation carries no headers, so the project id
     * and a non-PROD env go into the query (`?projectId=…&env=…`), followed by
     * [query] in order; null values are left out. [pathParams] are
     * percent-encoded.
     *
     * The link is built on the project's own host ([requestBaseUrl]), the
     * same host the API calls use: the gateway's sign-in callback comes back
     * to that host (its `nb_social` cookie is host-only), and the shared host
     * refuses a project processed in another region (`CM-ERRORS-PROJECTS-040`)
     * before the start runs.
     *
     * [env] overrides the client's env for this link only.
     */
    fun navigationUrl(
        path: String,
        pathParams: Map<String, String> = emptyMap(),
        query: Map<String, String?> = emptyMap(),
        env: String? = null,
    ): String {
        val request = linkedMapOf<String, Any?>()
        pathParams.forEach { (k, v) -> request[k] = enc(v).replace("+", "%20") }
        request["projectId"] = config.projectId.ifBlank { null }
        val linkEnv = env?.ifBlank { null } ?: config.env
        if (linkEnv.isNotBlank() && linkEnv != "PROD") request["env"] = linkEnv
        request.putAll(query)
        return buildUrlAndBody(requestBaseUrl(), path, "GET", config.version, request).url
    }

    private fun buildUrlAndBody(
        baseUrl: String,
        path: String,
        method: String,
        version: String,
        request: Map<String, Any?>,
    ): BuiltRequest {
        var normalized = path.replace("{version}", version)
        val consumed = mutableSetOf<String>()
        val tokenRegex = Regex("""\{([^/{}]+)\}""")
        tokenRegex.findAll(normalized).toList().reversed().forEach { match ->
            // A wildcard token — `{Name*}` in the gateway's own spelling — is
            // the rest of the path. The star is part of the route, not of the
            // parameter name, and the value's slashes stay slashes.
            val token = match.groupValues[1].removeSuffix("*")
            val key = request.keys.firstOrNull { it.equals(token, ignoreCase = true) }
                ?: throw NorbixError(
                    code = "NORBIX_MISSING_PATH_PARAM",
                    message = "Missing path parameter '$token' for $path",
                )
            consumed += key
            normalized = normalized.replace(match.value, request[key].toString())
        }

        val remaining = request.filterKeys { it !in consumed }.filterValues { it != null }
        val root = baseUrl.trimEnd('/')
        val fullPath = if (normalized.startsWith("/")) normalized else "/$normalized"
        val base = "$root$fullPath"

        return if (method == "GET" || method == "DELETE") {
            val query = remaining.entries.flatMap { (k, v) ->
                if (v is List<*>) v.map { "${enc(k)}=${enc(it.toString())}" }
                else listOf("${enc(k)}=${enc(v.toString())}")
            }.joinToString("&")
            BuiltRequest(url = if (query.isBlank()) base else "$base?$query", body = null)
        } else {
            BuiltRequest(url = base, body = if (remaining.isEmpty()) null else remaining)
        }
    }

    private fun parseJsonObject(body: String): Map<String, Any?> {
        if (body.isBlank()) return emptyMap()
        val type = object : TypeToken<Map<String, Any?>>() {}.type
        return runCatching { gson.fromJson<Map<String, Any?>>(body, type) }.getOrDefault(emptyMap())
    }

    private fun enc(value: String): String = URLEncoder.encode(value, StandardCharsets.UTF_8)
}

private data class BuiltRequest(val url: String, val body: Map<String, Any?>?)

/**
 * A whole HTTP answer, as [Transport.sendRaw] returns it. Header names are
 * matched without regard to case.
 */
data class RawResponse(
    val statusCode: Int,
    val headers: Map<String, List<String>>,
    val body: String,
) {
    fun header(name: String): String? =
        headers.entries.firstOrNull { it.key.equals(name, ignoreCase = true) }?.value?.firstOrNull()
}

/** The answer's `Retry-After` as whole seconds; `null` when absent or unreadable. */
private fun retryAfterSecondsOf(response: HttpResponse<*>): Int? =
    NorbixError.retryAfterSecondsOf(response.headers().firstValue("retry-after").orElse(null))
