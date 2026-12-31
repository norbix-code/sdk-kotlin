package ai.norbix.sdk.core

import java.net.URLDecoder

/*
 * Social sign-in for native apps (Android, desktop) and JVM servers — the
 * platform-free half. Two ways: the native way (the provider's own sign-in
 * on the phone gives an ID token → `signInWithIdToken`) and the browser way
 * (start URL in a Custom Tab with `returnUrl` = the app link → callback →
 * exchange). Either way can stop at `merge_required` — the e-mail belongs to
 * a password account that never verified it — and go on with one password
 * step, `mergeSocialSignIn`. The provider SDKs, opening the browser and catching the app
 * link are the app's job; the docs carry copy-ready snippets
 * (docs/api/membership.md).
 */

/**
 * What [ai.norbix.sdk.api.MembershipModule.beginNativeSocialSignIn] gives:
 * the start [url] (on the project's own host, carrying `returnUrl` and the
 * PKCE `codeChallenge`) and the [codeVerifier] to keep in memory until the app's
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
 * The query the gateway puts on the app page (the `returnUrl`, or the
 * environment's Admin Portal `/oauth/callback` when none was sent): `?code=…&provider=…` after a sign-in, `&intent=link` after a
 * link, `?error=merge_required&provider=…&ticket=…&email=…` when the
 * existing password account has to be joined first (see [isMergeRequired]),
 * or `?error=…`. Read with [parse].
 */
data class SocialSignInReturn(
    val code: String? = null,
    val provider: String? = null,
    val intent: String? = null,
    val error: String? = null,
    /** The merge ticket of `error=merge_required` (5 minutes, 5 password tries). */
    val ticket: String? = null,
    /** With `merge_required`: the existing account's e-mail, masked (`o***@example.com`). */
    val email: String? = null,
) {
    /** `true` when the code is a link code (`intent=link`): finish with `linkIdentity`, not the exchange. */
    val isLink: Boolean get() = intent.equals("link", ignoreCase = true)

    /**
     * `true` when the gateway asks for the merge step: `error=merge_required`
     * with a [ticket]. Ask for the existing account's password and call
     * `mergeSocialSignIn(provider, ticket, password, codeVerifier)`.
     */
    val isMergeRequired: Boolean get() = error == SOCIAL_MERGE_REQUIRED_REASON && !ticket.isNullOrEmpty()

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
            return SocialSignInReturn(
                code = v("code"),
                provider = v("provider"),
                intent = v("intent"),
                error = v("error"),
                ticket = v("ticket"),
                email = v("email"),
            )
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
     * The gateway sent `?error=merge_required` (no call was made): the
     * provider proved an e-mail that one of the project's password accounts
     * has but never verified. Show one password step for that account
     * ([email] is masked, `o***@example.com`) and call
     * `mergeSocialSignIn(provider, ticket, password, codeVerifier)` —
     * [codeVerifier] is the start's verifier, handed back here because the
     * merge needs it (the ticket is bound to the start's PKCE challenge), and
     * [env] is the environment the start was built for (the ticket is bound
     * to it too). The ticket lives 5 minutes and allows 5 password tries.
     */
    data class MergeRequired(
        val provider: String,
        val ticket: String,
        val email: String?,
        val codeVerifier: String?,
        val env: String? = null,
    ) : SocialSignInResult() {
        override fun toString(): String = "MergeRequired(provider=$provider, ticket=***, email=$email, codeVerifier=***, env=$env)"
    }

    /**
     * The gateway sent `?error=…` (no call was made): `access_denied` (or
     * another provider error), `email_in_use`, `invite_only`, `user_blocked`,
     * `state_mismatch`, `return_url_not_allowed`, `provider_not_available`,
     * `integration_not_configured`, `provider_error`, `account_not_ready`,
     * `no_users_database`, `sign_in_refused`, `no_code` — or `no_code` from
     * the SDK when the callback carried neither a code nor an error. A
     * `merge_required` without a ticket lands here too.
     */
    data class Failed(val error: String) : SocialSignInResult()
}

/** The `context.Reason` / `?error=` value of the merge step: the existing password account has to be joined first. */
const val SOCIAL_MERGE_REQUIRED_REASON: String = "merge_required"

/**
 * The gateway's code for "merge required" (HTTP 409 from the id-token
 * sign-in or the exchange): `responseStatus.errors[0].context` carries
 * `Reason=merge_required`, `NextStep`, `Provider`, `Email` (masked) and
 * `Ticket`. Read it with [readSocialMergeRequired].
 */
const val SOCIAL_MERGE_REQUIRED_ERROR_CODE: String = "CM-ERRORS-MEMBERSHIP-068"

/** The merge route's 401: the password is wrong; `context.AttemptsLeft` (`"4"`..`"0"`) says how many tries are left. See [socialMergeAttemptsLeft]. */
const val SOCIAL_MERGE_WRONG_PASSWORD_ERROR_CODE: String = "CM-ERRORS-MEMBERSHIP-069"

/** The merge route's 400: the ticket is unknown, spent, expired, for another provider, or the PKCE verifier was wrong or missing (the ticket is then spent). Start the sign-in again. */
const val SOCIAL_MERGE_TICKET_INVALID_ERROR_CODE: String = "CM-ERRORS-MEMBERSHIP-070"

/**
 * The merge step of a social sign-in as the gateway described it in a
 * `CM-ERRORS-MEMBERSHIP-068` answer, read by [readSocialMergeRequired]:
 * show one password step for the existing account ([email] is masked) and call
 * `mergeSocialSignIn(provider, ticket, password, codeVerifier)`.
 */
data class SocialMergeRequired(
    val provider: String,
    val ticket: String,
    /** The existing account's e-mail, masked (`o***@example.com`). */
    val email: String?,
    /** The gateway's explanation. */
    val message: String?,
    /** What the app does now, in words (`context.NextStep`). */
    val nextStep: String?,
) {
    override fun toString(): String = "SocialMergeRequired(provider=$provider, ticket=***, email=$email, message=$message, nextStep=$nextStep)"
}

/**
 * The merge step a refused `signInWithIdToken` / `exchangeSocialSignInCode`
 * asks for, or `null` when [error] is anything else: a [NorbixError] whose
 * own code, or the code of an error in its list, is
 * [SOCIAL_MERGE_REQUIRED_ERROR_CODE], with `Ticket` and `Provider` in that
 * error's `context`. On the web the same answer arrives as
 * `?error=merge_required` on the app page ([SocialSignInReturn.isMergeRequired],
 * [SocialSignInResult.MergeRequired]).
 */
fun readSocialMergeRequired(error: Throwable?): SocialMergeRequired? {
    val norbix = error as? NorbixError ?: return null
    val item = norbix.errors.firstOrNull { it.errorCode == SOCIAL_MERGE_REQUIRED_ERROR_CODE }
    if (item == null && norbix.code != SOCIAL_MERGE_REQUIRED_ERROR_CODE) return null
    val context = item?.context ?: norbix.errors.firstOrNull { it.context.isNotEmpty() }?.context ?: emptyMap()
    fun v(name: String): String? = contextValue(context, name)
    val ticket = v("Ticket") ?: return null
    val provider = v("Provider") ?: return null
    return SocialMergeRequired(
        provider = provider,
        ticket = ticket,
        email = v("Email"),
        message = item?.message ?: norbix.message,
        nextStep = v("NextStep"),
    )
}

/**
 * The password tries left after a merge refused with
 * [SOCIAL_MERGE_WRONG_PASSWORD_ERROR_CODE] (`context.AttemptsLeft`, 4 down to
 * 0 — at 0 the ticket is spent: start the sign-in again), or `null` when
 * [error] is anything else or carries no count.
 */
fun socialMergeAttemptsLeft(error: Throwable?): Int? {
    val norbix = error as? NorbixError ?: return null
    val item = norbix.errors.firstOrNull { it.errorCode == SOCIAL_MERGE_WRONG_PASSWORD_ERROR_CODE }
    if (item == null && norbix.code != SOCIAL_MERGE_WRONG_PASSWORD_ERROR_CODE) return null
    val context = item?.context ?: norbix.errors.firstOrNull { it.context.isNotEmpty() }?.context ?: emptyMap()
    return contextValue(context, "AttemptsLeft")?.trim()?.toIntOrNull()
}

/** A context value by name, whatever the casing of the key (`Ticket` / `ticket`); numbers are read as text. */
private fun contextValue(context: Map<String, Any?>, name: String): String? {
    val key = context.keys.firstOrNull { it.equals(name, ignoreCase = true) } ?: return null
    return when (val value = context[key]) {
        null -> null
        is String -> value.takeIf { it.isNotEmpty() }
        is Number -> if (value.toDouble() == kotlin.math.floor(value.toDouble())) value.toLong().toString() else value.toString()
        else -> value.toString().takeIf { it.isNotEmpty() }
    }
}

/**
 * The exchange, the ID-token sign-in or the merge step as a plain request,
 * for an app that sends it with its own HTTP client (OkHttp, Ktor,
 * `HttpURLConnection`): `POST` [url] with [headers] and the JSON [body]. No
 * credentials: all three calls are anonymous.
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
 * val start = NativeSocialSignIn.begin(projectId = "pr_…", provider = "google", returnUrl = "com.example.app://auth/callback")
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
     * [projectId], as `NorbixApi` does) with [returnUrl] (the app link saved
     * in Membership → app return addresses) and a fresh PKCE challenge, and
     * the verifier to keep in memory.
     */
    fun begin(
        projectId: String,
        provider: String,
        returnUrl: String,
        env: String? = null,
        baseUrl: String = DEFAULT_API_URL,
        version: String = "v3",
    ): NativeSocialSignInStart {
        requireProvider(provider)
        requireReturnUrl(returnUrl)
        val pkce = Pkce.create()
        val linkEnv = env?.ifBlank { null }
        return NativeSocialSignInStart(
            url = startUrl(projectId, provider, returnUrl = returnUrl, codeChallenge = pkce.codeChallenge, env = linkEnv, baseUrl = baseUrl, version = version),
            codeVerifier = pkce.codeVerifier,
            provider = provider,
            env = linkEnv,
        )
    }

    /**
     * The start URL alone, the same string `api.membership.socialSignInUrl`
     * builds: `{project host}/{version}/membership/auth/social/{provider}?projectId=…[&env=…][&returnUrl=…][&codeChallenge=…]`.
     */
    fun startUrl(
        projectId: String,
        provider: String,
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

    /**
     * The native sign-in as a plain request: `POST` on the project host's
     * `/{version}/membership/auth/social/{provider}/id-token` with the
     * `norbix-project-id` header, `norbix-env` for a non-PROD [env], and the
     * body `{ idToken?, accessToken?, rawNonce?, givenName?, familyName? }`
     * (only the values given). Same answer as the exchange. Nothing is sent.
     */
    fun idTokenRequest(
        projectId: String,
        provider: String,
        idToken: String? = null,
        accessToken: String? = null,
        rawNonce: String? = null,
        givenName: String? = null,
        familyName: String? = null,
        env: String? = null,
        baseUrl: String = DEFAULT_API_URL,
        version: String = "v3",
    ): SocialSignInExchangeRequest {
        val body = idTokenBody(provider, idToken, accessToken, rawNonce, givenName, familyName)
        val root = projectApiBaseUrl(baseUrl, projectId).project.trimEnd('/')
        val headers = linkedMapOf("Content-Type" to "application/json", "norbix-project-id" to projectId)
        env?.ifBlank { null }?.takeIf { it != "PROD" }?.let { headers["norbix-env"] = it }
        return SocialSignInExchangeRequest(
            url = "$root/$version/membership/auth/social/$provider/id-token",
            headers = headers,
            body = body,
        )
    }

    /**
     * The id-token body with only the values given (blank = not given). An
     * ID token or (Facebook on Android) an access token is required.
     */
    internal fun idTokenBody(
        provider: String,
        idToken: String?,
        accessToken: String?,
        rawNonce: String?,
        givenName: String?,
        familyName: String?,
    ): LinkedHashMap<String, String> {
        requireProvider(provider)
        val body = linkedMapOf<String, String>()
        idToken?.ifBlank { null }?.let { body["idToken"] = it }
        accessToken?.ifBlank { null }?.let { body["accessToken"] = it }
        require(body.isNotEmpty()) { "idToken is required (or accessToken for Facebook on Android)." }
        rawNonce?.ifBlank { null }?.let { body["rawNonce"] = it }
        givenName?.trim()?.ifEmpty { null }?.let { body["givenName"] = it }
        familyName?.trim()?.ifEmpty { null }?.let { body["familyName"] = it }
        return body
    }

    /**
     * The merge step as a plain request: `POST` on the project host's
     * `/{version}/membership/auth/social/{provider}/merge` with the
     * `norbix-project-id` header, `norbix-env` for a non-PROD [env], and the
     * body `{ ticket, password, codeVerifier? }` — [codeVerifier] is the
     * start's verifier (required when the start had a `codeChallenge`, so
     * always for `begin`; leave it out after an id-token sign-in). Same
     * answer as the exchange. Nothing is sent.
     */
    fun mergeRequest(
        projectId: String,
        provider: String,
        ticket: String,
        password: String,
        codeVerifier: String? = null,
        env: String? = null,
        baseUrl: String = DEFAULT_API_URL,
        version: String = "v3",
    ): SocialSignInExchangeRequest {
        val body = mergeBody(provider, ticket, password, codeVerifier)
        val root = projectApiBaseUrl(baseUrl, projectId).project.trimEnd('/')
        val headers = linkedMapOf("Content-Type" to "application/json", "norbix-project-id" to projectId)
        env?.ifBlank { null }?.takeIf { it != "PROD" }?.let { headers["norbix-env"] = it }
        return SocialSignInExchangeRequest(
            url = "$root/$version/membership/auth/social/$provider/merge",
            headers = headers,
            body = body,
        )
    }

    /** The merge body: `ticket` and `password` are required, `codeVerifier` only when given (blank = not given). */
    internal fun mergeBody(
        provider: String,
        ticket: String,
        password: String,
        codeVerifier: String?,
    ): LinkedHashMap<String, String> {
        requireProvider(provider)
        require(ticket.isNotBlank()) { "ticket is required: the ticket of the merge_required answer." }
        require(password.isNotEmpty()) { "password is required: the existing account's password." }
        val body = linkedMapOf("ticket" to ticket, "password" to password)
        codeVerifier?.ifBlank { null }?.let { body["codeVerifier"] = it }
        return body
    }

    /** The browser way on a phone needs the app link to come back to. */
    internal fun requireReturnUrl(returnUrl: String) {
        require(returnUrl.isNotBlank()) {
            "returnUrl is required: your app link, saved in Norbix Cloud under Membership → app return addresses (e.g. com.example.app://auth/callback)."
        }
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

/**
 * A nonce for the native sign-in: [raw] is a fresh random string (32 bytes
 * from `SecureRandom`, base64url, 43 characters) and [sha256] its SHA-256 as
 * lower-case hex. Give the provider what it asks for — Apple and Facebook
 * Limited Login take [sha256], Google Credential Manager / Google Sign-In
 * take [raw] — and always send [raw] to `signInWithIdToken(rawNonce = …)`.
 * A token with a nonce works once.
 */
data class NorbixNonce(val raw: String, val sha256: String) {
    override fun toString(): String = "NorbixNonce(raw=***, sha256=$sha256)"

    companion object {
        private val random = java.security.SecureRandom()

        /** A fresh nonce. */
        @JvmStatic
        fun make(): NorbixNonce {
            val bytes = ByteArray(32).also(random::nextBytes)
            val raw = java.util.Base64.getUrlEncoder().withoutPadding().encodeToString(bytes)
            return NorbixNonce(raw, sha256Hex(raw))
        }

        /** SHA-256 of [text] (UTF-8) as lower-case hex — what Apple's `request.nonce` expects. */
        @JvmStatic
        fun sha256Hex(text: String): String =
            java.security.MessageDigest.getInstance("SHA-256").digest(text.toByteArray(Charsets.UTF_8))
                .joinToString("") { "%02x".format(it) }
    }
}
