package ai.norbix.sdk.api

import ai.norbix.sdk.core.NativeSocialSignIn
import ai.norbix.sdk.core.NativeSocialSignInStart
import ai.norbix.sdk.core.Pkce
import ai.norbix.sdk.core.Scope
import ai.norbix.sdk.core.SocialSignInResult
import ai.norbix.sdk.core.SocialSignInReturn
import ai.norbix.sdk.core.Transport

class MembershipModule(private val transport: Transport) {
    fun blockUser(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/block",
        method = "PATCH",
        request = request,
        scope = Scope.PROJECT,
    )

    fun saveSystemUserWithPermissions(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/register/service",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun saveGuestUser(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/register/guest",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    /**
     * Signs a person up with a user name and password.
     *
     * `marketingOptIn`: true = the person agreed to news and offers. Leave it
     * out and the person starts with marketing off. Transactional e-mails
     * always go. When given, it wins over a `marketingOptIn` in `request`.
     */
    @JvmOverloads
    fun saveUserNameUser(request: Map<String, Any?> = emptyMap(), marketingOptIn: Boolean? = null): Any? = transport.send(
        path = "/{version}/membership/auth/register/user-name",
        method = "POST",
        request = withMarketingOptIn(request, marketingOptIn),
        scope = Scope.OPTIONAL,
    )

    /**
     * Signs a person up with an e-mail address and password.
     *
     * `marketingOptIn`: true = the person agreed to news and offers. Leave it
     * out and the person starts with marketing off. Transactional e-mails
     * always go. When given, it wins over a `marketingOptIn` in `request`.
     */
    @JvmOverloads
    fun saveEmailUser(request: Map<String, Any?> = emptyMap(), marketingOptIn: Boolean? = null): Any? = transport.send(
        path = "/{version}/membership/auth/register/email",
        method = "POST",
        request = withMarketingOptIn(request, marketingOptIn),
        scope = Scope.OPTIONAL,
    )

    /**
     * Signs a person up with a phone number.
     *
     * `marketingOptIn`: true = the person agreed to news and offers. Leave it
     * out and the person starts with marketing off. Transactional e-mails
     * always go. When given, it wins over a `marketingOptIn` in `request`.
     */
    @JvmOverloads
    fun savePhoneUser(request: Map<String, Any?> = emptyMap(), marketingOptIn: Boolean? = null): Any? = transport.send(
        path = "/{version}/membership/auth/register/phone",
        method = "POST",
        request = withMarketingOptIn(request, marketingOptIn),
        scope = Scope.PROJECT,
    )

    fun savePhoneUserNameWithPermissions(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/register/phone-with-permissions",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun saveEmailUserNameWithPermissions(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/register/email-with-permissions",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun saveUserNameWithPermissions(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/register/user-name-with-permissions",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun deleteUser(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth",
        method = "DELETE",
        request = request,
        scope = Scope.PROJECT,
    )

    fun getUser(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/{id}",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun getUsers(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun getUserPreferences(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/{id}/preferences",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun inviteUser(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/invite",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun assignRolePermissions(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/assign-roles",
        method = "PUT",
        request = request,
        scope = Scope.PROJECT,
    )

    fun unblockUser(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/unblock",
        method = "PATCH",
        request = request,
        scope = Scope.PROJECT,
    )

    fun updateUser(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth",
        method = "PUT",
        request = request,
        scope = Scope.PROJECT,
    )

    fun updateUserPreferences(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/{id}/preferences",
        method = "PUT",
        request = request,
        scope = Scope.PROJECT,
    )

    fun confirmEmailVerification(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/email/confirm-verification",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    fun startEmailVerification(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/email/start-verification",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    fun hasPasskey(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/has-passkey",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    fun passkeyLogout(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/logout",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    fun passkeyAuthenticationOptions(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/passkey/authentication-options",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    fun passkeyRegistrationOptions(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/passkey/registration-options",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    fun verifyPasskeyAuthentication(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/passkey/verify-authentication",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    fun verifyPasskeyRegistration(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/passkey/verify-registration",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    fun listPasskeys(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/passkeys",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun renamePasskey(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/passkeys/{CredentialId}/rename",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun revokePasskey(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/passkeys/{CredentialId}/revoke",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun consumeMagicLink(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/recovery/magic-link/consume",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    fun requestMagicLink(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/recovery/magic-link/request",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    fun useRecoveryCode(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/recovery/use-code",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    fun refreshPasskeyToken(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/token/refresh",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    /**
     * `POST /{version}/membership/auth/{UserId}/link-identity/start` — starts
     * linking a social provider to the signed-in user (yourself only).
     * Request: `userId`, `provider`, optional `returnUrl` (a page on an
     * allowed origin or one of the project's app return addresses) and
     * `codeChallenge`. Answers `authorizeUrl`; send the browser there.
     */
    fun startLinkIdentity(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/{UserId}/link-identity/start",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    /**
     * `POST /{version}/membership/auth/{UserId}/link-identity` — finishes a
     * link as the same signed-in user who started it. Request: `userId` and
     * `code`, the one-time link code from the return page.
     */
    fun linkIdentity(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/{UserId}/link-identity",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    /**
     * `POST /{version}/membership/auth/social/{Provider}/exchange` — trades the
     * one-time code from the social sign-in return page (2 minutes, once) for
     * the project JWT. Request: `provider` and `code`. Answers `bearerToken`,
     * `userId`, `displayName`, `expiresAt`, `meta.credentialVersion`. Sends no
     * credentials: the gateway judges any token it gets, even here, and
     * refuses an old one.
     */
    fun exchangeSocialSignInCode(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/auth/social/{Provider}/exchange",
        method = "POST",
        request = request,
        scope = Scope.UNAUTHENTICATED,
    )

    /**
     * The URL that starts a project social sign-in:
     * `GET {project host}/{version}/membership/auth/social/{provider}?projectId=…[&env=…][&returnUrl=…][&codeChallenge=…]`.
     *
     * Not a call: send the browser there and the gateway redirects to the
     * provider. It is built on the project's own host (`pr-<32 hex>.api.norbix.ai`,
     * the host the API calls use) — the shared host refuses a project from
     * another region. It equals `startUrl` in the public config
     * (`auth.socialSignIn[]`). A navigation carries no headers, so the project
     * id and a non-PROD env travel in the query. [provider]: google, apple,
     * microsoft, github, facebook, x or okta. [returnUrl]: where the user
     * lands — an https page whose origin is in the project's allowed origins
     * (http only on localhost), or exactly one of the project's **app return
     * addresses** (Membership → app return addresses, e.g.
     * `com.example.app://auth/callback` or an App Link). Not sent: the
     * environment's Admin Portal `/oauth/callback`. The page gets
     * `?code=…&provider=…` (or `?error=…`); trade the code with
     * [exchangeSocialSignInCode] within 2 minutes. [codeChallenge]: PKCE S256
     * from `Pkce.create()`; the exchange then needs `codeVerifier`. [env]: this
     * link's environment instead of the client's (the exchange must then send
     * the same env).
     */
    fun socialSignInUrl(
        provider: String,
        returnUrl: String? = null,
        codeChallenge: String? = null,
        env: String? = null,
    ): String =
        transport.navigationUrl(
            path = "/{version}/membership/auth/social/{provider}",
            pathParams = mapOf("provider" to provider),
            query = linkedMapOf("returnUrl" to returnUrl, "codeChallenge" to codeChallenge),
            env = env,
        )

    /**
     * Native pair, first half — the browser way (Android, desktop, any app
     * that opens the system browser). Makes a PKCE pair and the start URL for
     * [provider] with [returnUrl] — your app link, saved in Norbix Cloud under
     * Membership → app return addresses (`com.example.app://auth/callback` or
     * an App Link) — and the `codeChallenge`. Open [NativeSocialSignInStart.url]
     * in a Custom Tab (never a WebView), keep the result in memory, and pass
     * it to [completeNativeSocialSignIn] when the app's callback arrives.
     * [env]: the environment to sign in to (default: the client's). Makes no
     * call. On a phone, the native way ([signInWithIdToken]) needs no browser.
     */
    fun beginNativeSocialSignIn(provider: String, returnUrl: String, env: String? = null): NativeSocialSignInStart {
        NativeSocialSignIn.requireProvider(provider)
        NativeSocialSignIn.requireReturnUrl(returnUrl)
        val pkce = Pkce.create()
        val linkEnv = env?.ifBlank { null }
        return NativeSocialSignInStart(
            url = socialSignInUrl(provider, returnUrl = returnUrl, codeChallenge = pkce.codeChallenge, env = linkEnv),
            codeVerifier = pkce.codeVerifier,
            provider = provider,
            env = linkEnv,
        )
    }

    /**
     * `POST /{version}/membership/auth/social/{Provider}/id-token` — the native
     * way on a phone: sign in with the token the provider's own sign-in gave
     * the app, no browser. Same answer as the code exchange (`bearerToken`,
     * `userId`, `displayName`, `expiresAt`, `meta.credentialVersion`), as
     * [SocialSignInResult.SignedIn].
     *
     * - [provider]: google, apple, microsoft, facebook or okta (GitHub and X
     *   have no ID token: use the browser way).
     * - [idToken]: the provider's ID token (a JWT). Its audience must be the
     *   integration's client id or one of its native client ids (Google:
     *   `nativeClientIds`), the app bundle id / Services ID (Apple), or the
     *   app id (Facebook Limited Login).
     * - [accessToken]: Facebook on Android only — the Facebook access token,
     *   sent instead of an ID token.
     * - [rawNonce]: the random string the app made ([ai.norbix.sdk.core.NorbixNonce.make]) before
     *   it asked the provider. Required when the token carries a nonce.
     * - [givenName] / [familyName]: Apple only, from the first sign-in (Apple
     *   never puts the name in the token).
     * - [env]: the environment to sign in to (default: the client's).
     *
     * Sends no credentials. The client does not store the token: call
     * `setBearerToken`. A refusal throws [ai.norbix.sdk.core.NorbixError]:
     * `CM-ERRORS-MEMBERSHIP-063` (token not valid, `meta.Reason`), `-049`
     * (provider not offered), `-054` (refused: `email_in_use`, `invite_only`, …),
     * `-068` (409, the merge step: the e-mail belongs to a password account
     * that never verified it — read it with
     * [ai.norbix.sdk.core.readSocialMergeRequired] and go on with [mergeSocialSignIn]).
     */
    fun signInWithIdToken(
        provider: String,
        idToken: String? = null,
        accessToken: String? = null,
        rawNonce: String? = null,
        givenName: String? = null,
        familyName: String? = null,
        env: String? = null,
    ): SocialSignInResult.SignedIn {
        val body = NativeSocialSignIn.idTokenBody(provider, idToken, accessToken, rawNonce, givenName, familyName)
        val answer = transport.send(
            path = "/{version}/membership/auth/social/{Provider}/id-token",
            method = "POST",
            request = mapOf<String, Any?>("provider" to provider) + body,
            scope = Scope.UNAUTHENTICATED,
            env = env?.ifBlank { null },
        )
        val map = (answer as? Map<*, *>)?.entries?.associate { (k, v) -> k.toString() to v } ?: emptyMap()
        return SocialSignInResult.SignedIn(provider, map)
    }

    /**
     * `POST /{version}/membership/auth/social/{Provider}/merge` — the merge
     * step of a social sign-in. A sign-in with a trusted provider (Google,
     * Apple, Facebook, GitHub) whose e-mail belongs to a password account
     * that never verified it does not end in `email_in_use` any more: it
     * answers `merge_required` with a short-lived [ticket] (5 minutes) —
     * `?error=merge_required` on the app page ([SocialSignInResult.MergeRequired]
     * from [completeNativeSocialSignIn]) or a 409 `CM-ERRORS-MEMBERSHIP-068`
     * from [signInWithIdToken] / [exchangeSocialSignInCode]
     * ([ai.norbix.sdk.core.readSocialMergeRequired]). Ask the person for that
     * account's [password] once and call this: the gateway checks it, marks
     * the e-mail verified, links the provider and signs the person in. Same
     * answer as the exchange (`bearerToken`, `userId`, `displayName`,
     * `expiresAt`, `meta.credentialVersion`), as [SocialSignInResult.SignedIn].
     *
     * - [provider]: the provider of the `merge_required` answer.
     * - [codeVerifier]: the start's PKCE verifier — required when the start
     *   had a `codeChallenge` (always after [beginNativeSocialSignIn]:
     *   [SocialSignInResult.MergeRequired.codeVerifier] hands it back); leave
     *   it out after an id-token sign-in. A wrong or missing verifier spends
     *   the ticket.
     * - [env]: the environment the start was built for (default: the client's).
     *
     * Sends no credentials. The client does not store the token: call
     * `setBearerToken`. A refusal throws [ai.norbix.sdk.core.NorbixError]:
     * `CM-ERRORS-MEMBERSHIP-069` (401, wrong password; `context.AttemptsLeft`
     * — [ai.norbix.sdk.core.socialMergeAttemptsLeft] — counts 4 down to 0; 5
     * tries per ticket, each also counts toward the account's own lockout; at
     * 0 the ticket is spent), `-070` (400, the ticket is unknown, spent,
     * expired, for another provider, or the verifier was wrong or missing:
     * start the sign-in again), `-054` (`account_locked` / `user_blocked`,
     * after the password was checked). A gateway older than this route
     * answers 404 and still refuses the sign-in with `email_in_use`.
     */
    fun mergeSocialSignIn(
        provider: String,
        ticket: String,
        password: String,
        codeVerifier: String? = null,
        env: String? = null,
    ): SocialSignInResult.SignedIn {
        val body = NativeSocialSignIn.mergeBody(provider, ticket, password, codeVerifier)
        val answer = transport.send(
            path = "/{version}/membership/auth/social/{Provider}/merge",
            method = "POST",
            request = mapOf<String, Any?>("provider" to provider) + body,
            scope = Scope.UNAUTHENTICATED,
            env = env?.ifBlank { null },
        )
        val map = (answer as? Map<*, *>)?.entries?.associate { (k, v) -> k.toString() to v } ?: emptyMap()
        return SocialSignInResult.SignedIn(provider, map)
    }

    /** [mergeSocialSignIn] for the [merge] a [completeNativeSocialSignIn] answered: its provider, ticket, verifier and env (unless [env] is given). */
    fun mergeSocialSignIn(merge: SocialSignInResult.MergeRequired, password: String, env: String? = null): SocialSignInResult.SignedIn =
        mergeSocialSignIn(merge.provider, merge.ticket, password, merge.codeVerifier, env?.ifBlank { null } ?: merge.env)

    /**
     * Native pair, second half: reads the app's [callback] (the whole URI or
     * only its query) and
     * - `?error=merge_required&ticket=…&provider=…` → [SocialSignInResult.MergeRequired]
     *   with the [codeVerifier] and [env] handed back, no call (ask for the
     *   existing account's password, then [mergeSocialSignIn]);
     * - `?error=…` → [SocialSignInResult.Failed], no call;
     * - `?intent=link&code=…` → [SocialSignInResult.LinkCode], no call
     *   (finish with [linkIdentity] and the same verifier);
     * - `?code=…&provider=…` → the exchange ([exchangeSocialSignInCode] with
     *   [codeVerifier]) → [SocialSignInResult.SignedIn];
     * - neither code nor error → `Failed("no_code")`, no call.
     *
     * [provider]: used when the callback names none. [env]: the environment
     * the start was built for (sent as `norbix-env`; default: the client's).
     * The client does not store the token: call `setBearerToken`. A
     * provider that is not a slug (letters, digits, `-`, `_`) is refused
     * before the call (`IllegalArgumentException`). A refused
     * exchange throws [ai.norbix.sdk.core.NorbixError] (`CM-ERRORS-MEMBERSHIP-051`
     * code used or older than 2 minutes, `-058` PKCE verifier wrong or missing).
     */
    fun completeNativeSocialSignIn(
        callback: String,
        codeVerifier: String,
        provider: String? = null,
        env: String? = null,
    ): SocialSignInResult {
        val back = SocialSignInReturn.parse(callback)
        val slug = back.provider ?: provider?.ifBlank { null }
        if (back.isMergeRequired && slug != null) {
            // The callback is outside input and the slug goes into the merge's path: letters, digits, - and _ only.
            NativeSocialSignIn.requireProvider(slug)
            return SocialSignInResult.MergeRequired(slug, back.ticket!!, back.email, codeVerifier.ifBlank { null }, env?.ifBlank { null })
        }
        back.error?.let { return SocialSignInResult.Failed(it) }
        val code = back.code ?: return SocialSignInResult.Failed("no_code")
        if (back.isLink) return SocialSignInResult.LinkCode(slug, code)
        require(slug != null) { "The callback names no provider; pass provider." }
        // The callback is outside input and the slug goes into the path: letters, digits, - and _ only.
        NativeSocialSignIn.requireProvider(slug)
        val answer = transport.send(
            path = "/{version}/membership/auth/social/{Provider}/exchange",
            method = "POST",
            request = mapOf("provider" to slug, "code" to code, "codeVerifier" to codeVerifier),
            scope = Scope.UNAUTHENTICATED,
            env = env?.ifBlank { null },
        )
        val map = (answer as? Map<*, *>)?.entries?.associate { (k, v) -> k.toString() to v } ?: emptyMap()
        return SocialSignInResult.SignedIn(slug, map)
    }

    /** [completeNativeSocialSignIn] with the verifier, provider and env of [start]. */
    fun completeNativeSocialSignIn(callback: String, start: NativeSocialSignInStart): SocialSignInResult =
        completeNativeSocialSignIn(callback, start.codeVerifier, start.provider, start.env)

    /**
     * `POST /{version}/membership/userauth/email-verification/confirm` — confirms
     * a password sign-up's e-mail address with the token from the verification
     * link (Norbix adds `#token=…` to the project's verification callback).
     * Request: `token`, optional `databaseIntegrationId`. Answers `authId` and
     * `verifiedAtUtc`. Public: no token is demanded. Refusals:
     * `CM-ERRORS-MEMBERSHIP-051` (link invalid, expired, used or replaced by a
     * newer one), `-049` (the link belongs to another environment).
     */
    fun verifyEmailAddress(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/email-verification/confirm",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    /**
     * `POST /{version}/membership/userauth/email-verification/resend` — sends a
     * new verification link to a password sign-up's e-mail address. Request:
     * `email`, optional `databaseIntegrationId`. Always answers OK, so it does
     * not tell whether the address is known. Public: no token is demanded.
     */
    fun resendEmailAddressVerification(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/email-verification/resend",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    fun changePassword(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/password/change",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun requestPasswordReset(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/password/reset/request",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    fun confirmPasswordReset(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/userauth/password/reset/confirm",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )

    fun mapAuthToUser(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/users/{userId}/map-auth",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun setContactRoles(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/users/{userId}/roles",
        method = "PUT",
        request = request,
        scope = Scope.PROJECT,
    )

    /**
     * The AI plan one user has: `userId` (`ct_…`, path). Plans are given by
     * role in the project's AI plans; this reads which one applies to the
     * user. The answer's `item` is a `UserAiPlanDto`.
     */
    fun getUserAiPlan(userId: String): Any? = getUserAiPlan(mapOf("userId" to userId))

    /** [getUserAiPlan] with a request map: `userId` (path), `databaseIntegrationId?` (query). */
    fun getUserAiPlan(request: Map<String, Any?>): Any? = transport.send(
        path = "/{version}/membership/users/{userId}/ai-plan",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun grantContactConsent(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/users/{contactId}/marketing-state/{channel}/consent",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun unsubscribeContact(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/users/{contactId}/marketing-state/{channel}/unsubscribe",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun setContactTagSubscription(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/users/{contactId}/marketing-state/{commChannel}/{channel}/tags/{tag}",
        method = "PUT",
        request = request,
        scope = Scope.PROJECT,
    )

    private fun withMarketingOptIn(request: Map<String, Any?>, marketingOptIn: Boolean?): Map<String, Any?> =
        if (marketingOptIn == null) request else request + ("marketingOptIn" to marketingOptIn)
}
