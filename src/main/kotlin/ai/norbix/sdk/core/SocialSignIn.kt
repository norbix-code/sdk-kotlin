package ai.norbix.sdk.core

import java.net.URLDecoder
import java.nio.charset.StandardCharsets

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
            runCatching { URLDecoder.decode(text, StandardCharsets.UTF_8) }.getOrDefault(text)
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
