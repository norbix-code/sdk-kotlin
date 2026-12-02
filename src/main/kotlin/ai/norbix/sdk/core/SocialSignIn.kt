package ai.norbix.sdk.core

import java.net.URLDecoder

/*
 * Social sign-in for native apps (Android, desktop) and JVM servers — the
 * platform-free half. Opening the start URL in the system browser (a Custom
 * Tab on Android) and catching the app-scheme redirect are the app's job;
 * the docs carry copy-ready snippets (docs/api/membership.md).
 */

/**
 * What [ai.norbix.sdk.api.MembershipModule.beginNativeSocialSignIn] gives:
 * the start [url] (on the project's own host, carrying `mode` and the PKCE
 * `codeChallenge`) and the [codeVerifier] to keep in memory until the app's
 * callback arrives. [provider] and [env] are what the start was built with;
 * pass the whole object to `completeNativeSocialSignIn` so the exchange goes
 * to the same environment.
 */
data class NativeSocialSignInStart(
    val url: String,
    val codeVerifier: String,
    val provider: String,
    val env: String? = null,
) {
    /** The verifier is a secret until the exchange: never print it. */
    override fun toString(): String =
        "NativeSocialSignInStart(url=$url, codeVerifier=***, provider=$provider, env=$env)"
}

/**
 * The query the gateway puts on the app page (the mode's Callback URL or the
 * `returnUrl`): `?code=…&provider=…` after a sign-in, `&intent=link` after a
 * link, or `?error=…`. Read with [parse].
 */
data class SocialSignInReturn(
    val code: String? = null,
    val provider: String? = null,
    val intent: String? = null,
    val error: String? = null,
) {
    /** `true` when the code is a link code (`intent=link`): finish with `linkIdentity`, not the exchange. */
    val isLink: Boolean get() = intent.equals("link", ignoreCase = true)

    companion object {
        /**
         * Reads the return from the callback the app received — a whole URI
         * (`com.example.app://auth/callback?code=…`, an App Link
         * `https://…?code=…`) or only its query, with or without the leading
         * `?`. A `#fragment` is ignored. Pure string work: no `java.net.URI`
         * (it refuses some app-scheme URIs) and no `android.net.Uri`.
         * Never throws; missing values are `null`.
         */
        fun parse(callback: String): SocialSignInReturn {
            var s = callback.trim()
            val hash = s.indexOf('#')
            if (hash >= 0) s = s.substring(0, hash)
            val q = s.indexOf('?')
            val query = when {
                q >= 0 -> s.substring(q + 1)
                // A bare query: "code=…&provider=…". A URI with no query has no values.
                s.contains('=') && !s.contains("://") -> s
                else -> ""
            }
            val values = HashMap<String, String>()
            for (part in query.split('&')) {
                if (part.isEmpty()) continue
                val eq = part.indexOf('=')
                val key = decode(if (eq >= 0) part.substring(0, eq) else part)
                val value = if (eq >= 0) decode(part.substring(eq + 1)) else ""
                // The first value wins, like the gateway reads its own query.
                values.putIfAbsent(key, value)
            }
            fun v(name: String) = values[name]?.ifEmpty { null }
            return SocialSignInReturn(code = v("code"), provider = v("provider"), intent = v("intent"), error = v("error"))
        }

        private fun decode(text: String): String =
            // The "UTF-8" overload: the Charset one needs Android API 33.
            runCatching { URLDecoder.decode(text, "UTF-8") }.getOrDefault(text)
    }
}

/** What `completeNativeSocialSignIn` ends with. */
sealed class SocialSignInResult {
    /**
     * Signed in: the exchange answer — `bearerToken`, `userId`,
     * `displayName`, `expiresAt`, `meta.credentialVersion`. The client does
     * not store the token by itself; call `setBearerToken`.
     */
    data class SignedIn(val provider: String, val answer: Map<String, Any?>) : SocialSignInResult() {
        val bearerToken: String? get() = answer["bearerToken"] as? String
        val userId: String? get() = answer["userId"] as? String
        override fun toString(): String = "SignedIn(provider=$provider, userId=$userId, bearerToken=***)"
    }

    /**
     * A link code (`intent=link`): the start was `startLinkIdentity`. Finish
     * with `linkIdentity(userId, code, codeVerifier)` as the same signed-in
     * user. No call was made.
     */
    data class LinkCode(val provider: String?, val code: String) : SocialSignInResult() {
        override fun toString(): String = "LinkCode(provider=$provider, code=***)"
    }

    /**
     * The gateway sent `?error=…` (no call was made): `access_denied` (or
     * another provider error), `email_in_use`, `invite_only`, `user_blocked`,
     * `state_mismatch`, `return_url_not_allowed`, `provider_not_available`,
     * `integration_not_configured`, `provider_error`, `account_not_ready`,
     * `no_users_database`, `sign_in_refused`, `no_code` — or `no_code` from
     * the SDK when the callback carried neither a code nor an error.
     */
    data class Failed(val error: String) : SocialSignInResult()
}

/**
 * The exchange as a plain request, for an app that sends it with its own
 * HTTP client (OkHttp, Ktor, `HttpURLConnection`): `POST` [url] with
 * [headers] and the JSON [body]. No credentials: the exchange is anonymous.
 */
data class SocialSignInExchangeRequest(
    val url: String,
    val headers: Map<String, String>,
    val body: Map<String, String>,
) {
    /** [body] as JSON (`{"code":"…","codeVerifier":"…"}`). */
    fun jsonBody(): String = com.google.gson.Gson().toJson(body)

    override fun toString(): String = "SocialSignInExchangeRequest(url=$url, headers=$headers, body=***)"
}

/**
 * The native pair with no client at all — optional. `NorbixApi` runs on
 * Android too (`api.membership.beginNativeSocialSignIn` /
 * `completeNativeSocialSignIn`); use this pair when the app sends the
 * exchange call with its own HTTP client. Everything here is pure (string
 * work, `SecureRandom`, SHA-256, Gson); nothing is sent.
 *
 * ```
 * val start = NativeSocialSignIn.begin(projectId = "pr_…", provider = "google", mode = "android")
 * // open start.url in a Custom Tab; on the app callback:
 * val back = SocialSignInReturn.parse(callbackUri)
 * val req = NativeSocialSignIn.exchangeRequest(projectId = "pr_…", back = back, start = start)
 * // POST req.url, req.headers, req.jsonBody() with your HTTP client
 * ```
 */
object NativeSocialSignIn {
    /** The SDK's default API address; the start goes to the project's own host under it. */
    const val DEFAULT_API_URL: String = "https://api.norbix.ai"

    private val providerSlug = Regex("^[A-Za-z0-9_-]{1,40}$")

    /**
     * The start URL (on the project host worked out from [baseUrl] and
     * [projectId], as `NorbixApi` does) with `mode` and a fresh PKCE
     * challenge, and the verifier to keep in memory.
     */
    fun begin(
        projectId: String,
        provider: String,
        mode: String,
        env: String? = null,
        baseUrl: String = DEFAULT_API_URL,
        version: String = "v3",
    ): NativeSocialSignInStart {
        requireProvider(provider)
        require(mode.isNotBlank()) { "mode is required: the integration's OAuth mode whose Callback URL is the app's scheme." }
        val pkce = Pkce.create()
        val linkEnv = env?.ifBlank { null }
        return NativeSocialSignInStart(
            url = startUrl(projectId, provider, mode = mode, codeChallenge = pkce.codeChallenge, env = linkEnv, baseUrl = baseUrl, version = version),
            codeVerifier = pkce.codeVerifier,
            provider = provider,
            env = linkEnv,
        )
    }

    /**
     * The start URL alone, the same string `api.membership.socialSignInUrl`
     * builds: `{project host}/{version}/membership/auth/social/{provider}?projectId=…[&env=…][&mode=…][&returnUrl=…][&codeChallenge=…]`.
     */
    fun startUrl(
        projectId: String,
        provider: String,
        mode: String? = null,
        returnUrl: String? = null,
        codeChallenge: String? = null,
        env: String? = null,
        baseUrl: String = DEFAULT_API_URL,
        version: String = "v3",
    ): String {
        val root = projectApiBaseUrl(baseUrl, projectId).project.trimEnd('/')
        val query = linkedMapOf<String, String?>()
        query["projectId"] = projectId.ifBlank { null }
        env?.ifBlank { null }?.takeIf { it != "PROD" }?.let { query["env"] = it }
        query["mode"] = mode
        query["returnUrl"] = returnUrl
        query["codeChallenge"] = codeChallenge
        val qs = query.filterValues { it != null }.entries.joinToString("&") { (k, v) -> "${enc(k)}=${enc(v!!)}" }
        val path = "/$version/membership/auth/social/${enc(provider).replace("+", "%20")}"
        return if (qs.isEmpty()) "$root$path" else "$root$path?$qs"
    }

    /**
     * The exchange for [back] (a sign-in return with a code, not a link and
     * not an error) and [start]: URL on the project host, the
     * `norbix-project-id` header, `norbix-env` for a non-PROD start, and the
     * body `{ code, codeVerifier }`. The answer is `bearerToken`, `userId`,
     * `displayName`, `expiresAt`, `meta.credentialVersion`.
     */
    fun exchangeRequest(
        projectId: String,
        back: SocialSignInReturn,
        start: NativeSocialSignInStart,
        baseUrl: String = DEFAULT_API_URL,
        version: String = "v3",
    ): SocialSignInExchangeRequest {
        require(back.error == null) { "The callback is an error (${back.error}): there is nothing to exchange." }
        require(!back.isLink) { "The callback is a link code: finish it with linkIdentity, not the exchange." }
        val code = requireNotNull(back.code) { "The callback has no code." }
        val provider = back.provider ?: start.provider
        requireProvider(provider)
        val root = projectApiBaseUrl(baseUrl, projectId).project.trimEnd('/')
        val headers = linkedMapOf("Content-Type" to "application/json", "norbix-project-id" to projectId)
        start.env?.takeIf { it != "PROD" }?.let { headers["norbix-env"] = it }
        return SocialSignInExchangeRequest(
            url = "$root/$version/membership/auth/social/$provider/exchange",
            headers = headers,
            body = linkedMapOf("code" to code, "codeVerifier" to start.codeVerifier),
        )
    }

    /** A provider slug (google, apple, …): letters, digits, `-` and `_` only, so it is safe in a path. */
    internal fun requireProvider(provider: String) {
        require(providerSlug.matches(provider)) {
            "provider must be a slug such as google, apple, microsoft, github, facebook, x or okta (got '$provider')."
        }
    }

    // The "UTF-8" overload: the Charset one needs Android API 33.
    private fun enc(value: String): String = java.net.URLEncoder.encode(value, "UTF-8")
}
