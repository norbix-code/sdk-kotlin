package ai.norbix.sdk.core

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import okhttp3.Headers
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import java.io.IOException
import java.io.InterruptedIOException
import java.net.URI
import java.net.URLEncoder
import java.util.concurrent.TimeUnit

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

/**
 * Sends every call of one client. The HTTP engine is OkHttp, so the same code
 * runs on the JVM and on Android (API 26 and up): `java.net.http` is not on
 * Android, and `HttpURLConnection` on the JVM cannot send PATCH.
 *
 * Kept as the `java.net.http` transport behaved: redirects are not followed,
 * only a GET is sent again (once, after a dropped keep-alive connection), no
 * cookies are stored, the connect
 * timeout is [TransportConfig.timeoutMs] and the per-call timeout bounds every
 * wait for the server (see [send]).
 */
class Transport(
    var config: TransportConfig,
    private val gson: Gson = Gson(),
) : AutoCloseable {
    private val client: OkHttpClient = sharedClient.newBuilder()
        .connectTimeout(config.timeoutMs, TimeUnit.MILLISECONDS)
        .build()

    /**
     * True after a sign-out: the API key does not stand in for the missing
     * bearer token. A signed-out person's call must fail as not signed in,
     * never run with the server's key. Set by [setBearerToken], cleared by
     * [setApiKey]. Guarded by this object's lock.
     */
    private var keyBlocked = false

    /**
     * Replaces the stored bearer token (`null` or blank clears it). Clearing
     * a token the client held is a sign-out: from then on the API key is not
     * used either, until [setApiKey] gives one again. A client that never
     * held a token is not changed.
     *
     * A sign-out stores `null`, also for a blank [token], so the key given by
     * [setApiKey] afterwards is used. Anywhere else the token is stored as
     * given: a blank token on a client that never held one still stops the
     * key, as it always did.
     */
    internal fun setBearerToken(token: String?) {
        synchronized(this) {
            if (token.isNullOrBlank() && (keyBlocked || !config.bearerToken.isNullOrBlank())) {
                keyBlocked = true
                config.bearerToken = null
            } else {
                config.bearerToken = token
            }
        }
    }

    /** Replaces the API key and allows a key again after a sign-out. */
    internal fun setApiKey(apiKey: String?) {
        synchronized(this) {
            config.apiKey = apiKey
            keyBlocked = false
        }
    }

    /** The API key a call may send when there is no bearer token: none for a signed-out person. */
    private fun usableApiKey(): String? = synchronized(this) { if (keyBlocked) null else config.apiKey }

    /** Whether a call would carry a bearer token or an API key. */
    internal fun hasCredentials(): Boolean =
        !config.bearerToken.isNullOrBlank() || !usableApiKey().isNullOrBlank()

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

        val response = execute(builder, timeoutMs) { it.string() }
        takeSessionToken(response, sentToken)

        if (response.statusCode >= 400) {
            throw NorbixError.fromBody(
                status = response.statusCode,
                parsed = parseJsonObject(response.body),
                raw = response.body,
                retryAfterSeconds = retryAfterSecondsOf(response),
            )
        }
        if (response.body.isBlank()) return null
        val parsed = gson.fromJson(response.body, Any::class.java)

        // A 2xx does not mean the call worked: the gateway answers a business
        // refusal with HTTP 200 and responseStatus.isSuccess = false, and that
        // is a failure the caller must see (10b-files, issue #67). File
        // content goes through sendBytes and never reaches this line.
        if (NorbixError.saysItFailed(parsed)) {
            throw NorbixError.fromBody(
                status = response.statusCode,
                parsed = parseJsonObject(response.body),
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
        builder.method = method
        builder.body = body?.toByteArray(Charsets.UTF_8)

        // An SSE stream (`text/event-stream` only) stays open as long as the
        // server keeps it; a gap between events is not a timeout.
        val streaming = accept.trim().equals("text/event-stream", ignoreCase = true)
        val response = execute(builder, timeoutMs = null, streaming = streaming) { it.string() }
        takeSessionToken(response, sentToken)
        if (response.statusCode >= 400) {
            throw NorbixError.fromBody(
                status = response.statusCode,
                parsed = parseJsonObject(response.body),
                raw = response.body,
                retryAfterSeconds = retryAfterSecondsOf(response),
            )
        }
        return RawResponse(
            statusCode = response.statusCode,
            headers = response.headers.toMultimap(),
            body = response.body,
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

    /**
     * A request for one of the realtime routes (`/event-stream`,
     * `/event-heartbeat`, `/event-unregister`; not versioned). Host,
     * credentials and the project / env / region headers come from the config
     * as it is NOW, like every call, so a renewed token is used on the next
     * connect and heartbeat.
     */
    fun realtimeRequest(
        path: String,
        method: String = "GET",
        query: List<Pair<String, String>> = emptyList(),
    ): ai.norbix.sdk.core.realtime.RealtimeRequest {
        val base = requestBaseUrl().trimEnd('/')
        val qs = if (query.isEmpty()) "" else "?" + query.joinToString("&") { (k, v) -> "${enc(k)}=${enc(v)}" }
        val token = config.bearerToken ?: usableApiKey()
        if (token.isNullOrBlank()) {
            throw NorbixError(
                code = "NORBIX_NOT_AUTHENTICATED",
                message = "Not authenticated. Sign the user in (or set a bearer token) before opening the realtime stream.",
            )
        }
        val headers = mutableListOf<Pair<String, String>>()
        config.defaultHeaders.forEach { (k, v) -> headers.add(k to v) }
        headers.add("Authorization" to "Bearer $token")
        if (config.projectId.isNotBlank()) headers.add("norbix-project-id" to config.projectId)
        config.accountId?.takeIf { it.isNotBlank() }?.let { headers.add("norbix-account-id" to it) }
        if (config.env.isNotBlank() && config.env != "PROD") headers.add("norbix-env" to config.env)
        config.region?.takeIf { it.isNotBlank() }?.let { headers.add("nb-region" to it) }
        return ai.norbix.sdk.core.realtime.RealtimeRequest(base + path + qs, method, headers)
    }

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
    ): PreparedRequest {
        if (scope == Scope.ACCOUNT && config.accountId.isNullOrBlank()) {
            throw NorbixError(
                code = "NORBIX_ACCOUNT_SCOPE_REQUIRED",
                message = "This endpoint is account-scoped. Configure accountId on the client.",
            )
        }

        val built = buildUrlAndBody(requestBaseUrl(), path, method, config.version, request)

        val builder = PreparedRequest(url = built.url, method = method)
        builder.header("Accept", accept)
        config.defaultHeaders.forEach { (k, v) -> builder.header(k, v) }

        if (scope == Scope.OPTIONAL) {
            // Auth is sent when the client has a token, never required — the
            // signed notification preview links open with the hash alone.
            // The API key is never sent for a signed-out person (keyBlocked).
            val token = bearerToken ?: config.bearerToken ?: usableApiKey()
            if (!token.isNullOrBlank()) builder.header("Authorization", "Bearer $token")
        } else if (scope != Scope.UNAUTHENTICATED) {
            val token = bearerToken ?: config.bearerToken ?: usableApiKey()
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

        if (built.body != null) {
            builder.header("Content-Type", "application/json")
            builder.body = gson.toJson(built.body).toByteArray(Charsets.UTF_8)
        }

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

        val response = execute(builder, timeoutMs) { it.bytes() }
        takeSessionToken(response, sentToken)

        if (response.statusCode >= 400) {
            val text = String(response.body, Charsets.UTF_8)
            throw NorbixError.fromBody(
                status = response.statusCode,
                parsed = parseJsonObject(text),
                raw = text,
                retryAfterSeconds = retryAfterSecondsOf(response),
            )
        }
        // A success here is a file, not a document, so there is no
        // responseStatus to check — the bytes go back untouched.
        return response.body
    }

    /**
     * Sends [request] and reads the whole answer with [read]. Any failure to
     * reach the server or to read its answer — no connection, a timeout, a
     * dropped stream — is `NORBIX_NETWORK_ERROR`; an HTTP error status is not
     * a failure here (the caller maps it).
     *
     * Timeouts: connecting is bounded by [TransportConfig.timeoutMs]; every
     * later wait for the server — the answer's headers and each part of its
     * body — by [timeoutMs] (per call) or [TransportConfig.timeoutMs]. A
     * [streaming] answer (an SSE stream) has no read limit.
     */
    private fun <T> execute(
        request: PreparedRequest,
        timeoutMs: Long?,
        streaming: Boolean = false,
        read: (okhttp3.ResponseBody) -> T,
    ): Answer<T> {
        val okRequest = request.toOkHttp()
        val callMs = timeoutMs ?: config.timeoutMs
        val callClient = client.newBuilder()
            // A per-call limit shorter than the client's also bounds connecting.
            .connectTimeout(minOf(client.connectTimeoutMillis.toLong(), callMs), TimeUnit.MILLISECONDS)
            .readTimeout(if (streaming) 0L else callMs, TimeUnit.MILLISECONDS)
            .writeTimeout(callMs, TimeUnit.MILLISECONDS)
            .build()
        fun once(): Answer<T> = callClient.newCall(okRequest).execute().use { response: Response ->
            Answer(response.code, response.headers, read(response.body!!))
        }
        return try {
            try {
                once()
            } catch (ex: IOException) {
                // A GET that failed on a connection the server had already
                // closed (keep-alive) is sent once more on a new connection,
                // as java.net.http did. Never a timeout, never another verb:
                // a POST may have reached the server.
                if (okRequest.method != "GET" || ex is InterruptedIOException) throw ex
                once()
            }
        } catch (ex: Exception) {
            throw NorbixError(code = "NORBIX_NETWORK_ERROR", message = networkErrorMessage(ex))
        }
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
    private fun takeSessionToken(response: Answer<*>, sentToken: String?) {
        if (sentToken == null) return
        val renewed = response.headers[SESSION_TOKEN_HEADER]?.trim()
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
        // Nothing to free: every Transport shares one OkHttp connection pool
        // (idle connections close on their own after a few minutes).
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

    // The "UTF-8" overload: the Charset one is Java 10 and Android API 33 only.
    private fun enc(value: String): String = URLEncoder.encode(value, "UTF-8")

    internal companion object {
        /**
         * One OkHttp client for the whole process, so every Transport shares
         * its connection pool; each Transport derives its own timeouts from it.
         * Redirects are not followed and OkHttp's own retry is off (it could
         * send a POST twice); [execute] sends a GET once more itself. As with
         * the `java.net.http` client before; no cookie jar.
         */
        val sharedClient: OkHttpClient by lazy {
            OkHttpClient.Builder()
                .followRedirects(false)
                .followSslRedirects(false)
                .retryOnConnectionFailure(false)
                .build()
        }

        fun networkErrorMessage(ex: Exception): String {
            // Android refuses network calls on the main thread and says
            // nothing; tell the developer what to do instead.
            if (ex.javaClass.name == "android.os.NetworkOnMainThreadException") {
                return "Network calls are not allowed on the Android main thread. " +
                    "Call the Norbix client from a background thread (for example Dispatchers.IO)."
            }
            return ex.message ?: "Network error"
        }
    }
}

private data class BuiltRequest(val url: String, val body: Map<String, Any?>?)

/** An answer read to the end: status, headers and the body as [read] turned it. */
internal class Answer<T>(val statusCode: Int, val headers: Headers, val body: T)

/**
 * A request ready to send: URL, verb, headers in order and the body bytes.
 * Built by [Transport.buildRequest]; header names match without regard to case.
 */
internal class PreparedRequest(val url: String, var method: String) {
    val headers: MutableList<Pair<String, String>> = mutableListOf()
    var body: ByteArray? = null

    /** Adds a header value; an earlier value of the same name stays. */
    fun header(name: String, value: String) {
        headers += name to value
    }

    /** Sets a header, replacing every earlier value of the same name. */
    fun setHeader(name: String, value: String) {
        headers.removeAll { it.first.equals(name, ignoreCase = true) }
        headers += name to value
    }

    /** The first value of a header, or `null`. */
    fun header(name: String): String? = headers.firstOrNull { it.first.equals(name, ignoreCase = true) }?.second

    fun uri(): URI = URI.create(url)

    fun toOkHttp(): Request {
        val builder = Request.Builder().url(url)
        headers.forEach { (k, v) -> builder.addHeader(k, v) }
        val bytes = body
        val requestBody: RequestBody? = when {
            // The Content-Type header as set (OkHttp would otherwise replace it).
            bytes != null -> bytes.toRequestBody(header("Content-Type")?.toMediaTypeOrNull())
            // POST / PUT / PATCH always carry a body; an empty one, as before.
            method.uppercase() in METHODS_WITH_BODY -> ByteArray(0).toRequestBody(null)
            else -> null
        }
        return builder.method(method, requestBody).build()
    }

    private companion object {
        val METHODS_WITH_BODY = setOf("POST", "PUT", "PATCH")
    }
}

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
private fun retryAfterSecondsOf(response: Answer<*>): Int? =
    NorbixError.retryAfterSecondsOf(response.headers["retry-after"])
