# API · Membership

| Method | Verb | Path | Scope |
| --- | --- | --- | --- |
| `blockUser` | `PATCH` | `/{version}/membership/users/block` | `project` |
| `saveSystemUserWithPermissions` | `POST` | `/{version}/membership/users/register/service` | `project` |
| `saveGuestUser` | `POST` | `/{version}/membership/users/register/guest` | `project` |
| `saveUserNameUser` | `POST` | `/{version}/membership/users/register/user-name` | `project` |
| `saveEmailUser` | `POST` | `/{version}/membership/users/register/email` | `project` |
| `savePhoneUser` | `POST` | `/{version}/membership/users/register/phone` | `project` |
| `savePhoneUserNameWithPermissions` | `POST` | `/{version}/membership/users/register/phone-with-permissions` | `project` |
| `saveEmailUserNameWithPermissions` | `POST` | `/{version}/membership/users/register/email-with-permissions` | `project` |
| `saveUserNameWithPermissions` | `POST` | `/{version}/membership/users/register/user-name-with-permissions` | `project` |
| `deleteUser` | `DELETE` | `/{version}/membership/users` | `project` |
| `getUser` | `GET` | `/{version}/membership/users/{id}` | `project` |
| `getUserAiPlan` | `GET` | `/{version}/membership/users/{userId}/ai-plan` | `project` |
| `getUsers` | `GET` | `/{version}/membership/users` | `project` |
| `getUserPreferences` | `GET` | `/{version}/membership/users/{id}/preferences` | `project` |
| `inviteUser` | `POST` | `/{version}/membership/users/invite` | `project` |
| `assignRolePermissions` | `PUT` | `/{version}/membership/users/assign-roles` | `project` |
| `unblockUser` | `PATCH` | `/{version}/membership/users/unblock` | `project` |
| `updateUser` | `PUT` | `/{version}/membership/users` | `project` |
| `updateUserPreferences` | `PUT` | `/{version}/membership/users/{id}/preferences` | `project` |
| `confirmEmailVerification` | `POST` | `/{version}/membership/userauth/email/confirm-verification` | `project` |
| `startEmailVerification` | `POST` | `/{version}/membership/userauth/email/start-verification` | `project` |
| `hasPasskey` | `POST` | `/{version}/membership/userauth/has-passkey` | `project` |
| `passkeyLogout` | `POST` | `/{version}/membership/userauth/logout` | `project` |
| `passkeyAuthenticationOptions` | `POST` | `/{version}/membership/userauth/passkey/authentication-options` | `project` |
| `passkeyRegistrationOptions` | `POST` | `/{version}/membership/userauth/passkey/registration-options` | `project` |
| `verifyPasskeyAuthentication` | `POST` | `/{version}/membership/userauth/passkey/verify-authentication` | `project` |
| `verifyPasskeyRegistration` | `POST` | `/{version}/membership/userauth/passkey/verify-registration` | `project` |
| `listPasskeys` | `GET` | `/{version}/membership/userauth/passkeys` | `project` |
| `renamePasskey` | `POST` | `/{version}/membership/userauth/passkeys/{CredentialId}/rename` | `project` |
| `revokePasskey` | `POST` | `/{version}/membership/userauth/passkeys/{CredentialId}/revoke` | `project` |
| `consumeMagicLink` | `POST` | `/{version}/membership/userauth/recovery/magic-link/consume` | `project` |
| `requestMagicLink` | `POST` | `/{version}/membership/userauth/recovery/magic-link/request` | `project` |
| `useRecoveryCode` | `POST` | `/{version}/membership/userauth/recovery/use-code` | `project` |
| `refreshPasskeyToken` | `POST` | `/{version}/membership/userauth/token/refresh` | `project` |
| `startLinkIdentity` | `POST` | `/{version}/membership/auth/{UserId}/link-identity/start` | `project` |
| `linkIdentity` | `POST` | `/{version}/membership/auth/{UserId}/link-identity` | `project` |
| `verifyEmailAddress` | `POST` | `/{version}/membership/userauth/email-verification/confirm` | `optional` |
| `resendEmailAddressVerification` | `POST` | `/{version}/membership/userauth/email-verification/resend` | `optional` |
| `exchangeSocialSignInCode` | `POST` | `/{version}/membership/auth/social/{Provider}/exchange` | `unauthenticated` |
| `socialSignInUrl` | — | builds `GET /{version}/membership/auth/social/{provider}?projectId=…` on the project host (a URL, not a call) | — |
| `beginNativeSocialSignIn` | — | start URL (`mode` + PKCE `codeChallenge`) and its `codeVerifier`; no call | — |
| `NativeSocialSignIn.begin` / `.exchangeRequest` (core, no client — optional) | — | the same start URL and the exchange as a plain request; nothing sent | — |
| `completeNativeSocialSignIn` | `POST` | reads the app callback, then `/{version}/membership/auth/social/{Provider}/exchange` (none for an error or a link code) | `unauthenticated` |

## Social sign-in and link identity

Project users can sign in with Google, Apple, Microsoft, GitHub, Facebook, X or
Okta. The project's enabled providers are in the public config
(`publicProjects.getPublicProjectConfig` → `auth.socialSignIn[]`: `provider`,
`displayName`, `startPath`, `startUrl` — the absolute start link on the
project host — and `callbackUrl`, the redirect URI to register at the provider).

### The flow

1. **Start** — a browser navigation (not a call) to
   `https://pr-<32 hex>.api.norbix.ai/v3/membership/auth/social/<provider>?projectId=pr_…[&env=TEST][&mode=…][&returnUrl=…][&codeChallenge=…]`.
   The gateway redirects to the provider.
2. The provider sends the browser back to the gateway's **callback** on the
   same project host.
3. The gateway redirects to the **app page**: `?code=<one-time>&provider=<p>`
   (`&intent=link` after a link), or `?error=<value>`. The app page is
   `returnUrl` when given and allowed, else the mode's **Callback URL** (on
   failure: the mode's Failure redirect URL, else its Callback URL).
4. **Exchange** — `POST /v3/membership/auth/social/<provider>/exchange` with
   `{ code, codeVerifier? }` → `bearerToken`, `userId`, `displayName`,
   `expiresAt`, `meta.credentialVersion`. The code lasts 2 minutes and works
   once.

**The host.** `socialSignInUrl` (and `beginNativeSocialSignIn`) build the start
link on the project's own API host — the same host the API calls use
(`https://pr-<32 hex>.api.norbix.ai`, a filled `{projectHostLabel}` template, or
your `baseUrl` as given). It equals `startUrl` from the public config. Before
this version the link was on the shared host (`api.norbix.ai` /
`nb-<region>.api.norbix.ai`); the shared host refuses a project processed in
another region (`400 CM-ERRORS-PROJECTS-040`), so update the SDK if a
Frankfurt project's sign-in failed.

### Android (native app)

A native app needs the system browser and an app callback. A plain link is not
enough. `NorbixApi` runs on Android (API 26 and up; see the README's Android
section), so an Android app uses the same pair as a desktop app:
`api.membership.beginNativeSocialSignIn` and
`api.membership.completeNativeSocialSignIn`. The Custom Tabs code below is
yours to copy.

Optional: if you would rather send the exchange call with your own HTTP client
(or have no `NorbixApi` at that point), the client-free pair in
`ai.norbix.sdk.core` (`NativeSocialSignIn`, `SocialSignInReturn`) builds the
same start URL and the exchange as a plain request — pure code, nothing sent.
See "Without a client" below.

> Not run on a device: the Android flow below was written from the gateway's
> contract and checked with JVM unit tests only. It has not been run on a
> device or emulator.

**1. Set up the integration (Norbix Cloud → Membership → the provider).**
Add an OAuth mode for the app — for example `android` — whose **Callback URL**
is your app's scheme URL (`com.example.app://auth/callback`) or an App Link
(`https://app.example.com/auth/callback`). The gateway accepts any absolute
URI there. Do not use `returnUrl` from an app: it must be `https` on an origin
in the project's allowed origins, so an app scheme is refused
(`error=return_url_not_allowed`).

**2. Register the redirect URI at the provider** (Google: "Authorized redirect
URIs"; Apple: the Services ID's "Return URLs", plus the project host under
"Domains and Subdomains"). One per environment that signs users in:

```
https://pr-<32 hex>.api.norbix.ai/v3/membership/auth/social/<provider>/callback/pr_…/<ENV>
```

Cloud shows it ready to copy on each integration. From code:
`hub.membership.getMembershipIntegration(…)` → `item.callbackUrl`, or the
public config `auth.socialSignIn[].callbackUrl`. An environment with no
integration copy of its own uses the PROD copy, so the PROD OAuth client must
register that environment's URI too. This is the gateway's URI, not your app's
scheme: the provider never sees the app scheme.

**3. Catch the callback.** Add `androidx.browser:browser` to the app and an
intent filter for the scheme (or an App Link with `android:autoVerify="true"`):

```xml
<activity android:name=".AuthCallbackActivity" android:exported="true" android:launchMode="singleTask">
    <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="com.example.app" android:host="auth" android:path="/callback" />
    </intent-filter>
</activity>
```

**4. Begin, open a Custom Tab, complete.** PKCE is required in practice for a
native app: another app that registered the same scheme cannot use an
intercepted code without the verifier, which never leaves your process.

```kotlin
import ai.norbix.sdk.api.NorbixApi
import ai.norbix.sdk.core.NativeSocialSignInStart
import ai.norbix.sdk.core.SocialSignInResult
import androidx.browser.customtabs.CustomTabsIntent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

val api = NorbixApi(projectId = "pr_…") // env = "TEST" for the test environment

// Sign-in button: keep `start` in memory (a ViewModel), never in a URL or on disk in plain text.
var start: NativeSocialSignInStart? = null
fun signIn(context: android.content.Context) {
    start = api.membership.beginNativeSocialSignIn(provider = "google", mode = "android") // builds a link, sends nothing
    CustomTabsIntent.Builder().build().launchUrl(context, android.net.Uri.parse(start!!.url))
}

// AuthCallbackActivity.onCreate / onNewIntent, from a coroutine (lifecycleScope.launch { … }).
suspend fun onCallback(intent: android.content.Intent) {
    val begun = start ?: return                  // no start in memory: ignore the callback
    start = null
    val callback = intent.data?.toString() ?: return
    // The exchange is a network call: never on the main thread.
    when (val result = withContext(Dispatchers.IO) { api.membership.completeNativeSocialSignIn(callback, begun) }) {
        is SocialSignInResult.SignedIn -> {
            api.setBearerToken(result.bearerToken)  // also save it (EncryptedSharedPreferences)
        }
        is SocialSignInResult.LinkCode -> { /* finish with api.membership.linkIdentity(…) as that user */ }
        is SocialSignInResult.Failed -> showError(result.error) // see "Errors" below
    }
}
```

- `api.membership.beginNativeSocialSignIn(provider, mode, env = null)` →
  `NativeSocialSignInStart(url, codeVerifier, provider, env)`. The URL is on the
  project's own host and carries `projectId`, a non-PROD `env`, `mode` and
  `codeChallenge`. Nothing is sent.
- `api.membership.completeNativeSocialSignIn(callback, start)` reads the
  callback, makes the exchange and returns `SocialSignInResult.SignedIn(provider, answer)`,
  `LinkCode(provider, code)` for `intent=link` (no call), or `Failed(error)` for
  `?error=…` (no call) — `Failed("no_code")` when the callback has neither. A
  refused exchange throws `NorbixError` (see "Errors"). The client does not
  store the token by itself; call `setBearerToken`.

#### Without a client (optional)

The same flow with the client-free pair; you send the one exchange call with
your own HTTP client:

```kotlin
import ai.norbix.sdk.core.NativeSocialSignIn
import ai.norbix.sdk.core.NativeSocialSignInStart
import ai.norbix.sdk.core.SocialSignInReturn
import androidx.browser.customtabs.CustomTabsIntent
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

const val PROJECT_ID = "pr_…"

// Sign-in button: keep `start` in memory (a ViewModel), never in a URL or on disk in plain text.
var start: NativeSocialSignInStart? = null
fun signIn(context: android.content.Context) {
    start = NativeSocialSignIn.begin(PROJECT_ID, provider = "google", mode = "android") // env = "TEST" for the test environment
    CustomTabsIntent.Builder().build().launchUrl(context, android.net.Uri.parse(start!!.url))
}

// AuthCallbackActivity.onCreate / onNewIntent. The exchange is a network call: run it off the main thread.
fun onCallback(intent: android.content.Intent) {
    val begun = start ?: return                  // no start in memory: ignore the callback
    start = null
    val back = SocialSignInReturn.parse(intent.data?.toString() ?: return)
    when {
        back.error != null -> showError(back.error)   // see "Errors" below
        back.isLink -> { /* a link code: POST …/membership/auth/{userId}/link-identity { code, codeVerifier } */ }
        back.code == null -> showError("no_code")
        else -> {
            val req = NativeSocialSignIn.exchangeRequest(PROJECT_ID, back, begun)
            val http = Request.Builder().url(req.url)
                .apply { req.headers.forEach { (k, v) -> header(k, v) } }
                .post(req.jsonBody().toRequestBody("application/json".toMediaType()))
                .build()
            OkHttpClient().newCall(http).execute().use { res ->
                // 200: {"bearerToken": "…", "userId": "…", "displayName": "…", "expiresAt": "…", "meta": {"credentialVersion": …}}
                // 4xx: {"responseStatus": {"errorCode": "CM-ERRORS-MEMBERSHIP-051", …}}
            }
        }
    }
}
```

- `NativeSocialSignIn.begin(projectId, provider, mode, env = null, baseUrl = "https://api.norbix.ai")`
  → `NativeSocialSignInStart(url, codeVerifier, provider, env)`. The URL is on
  the project's own host and carries `projectId`, a non-PROD `env`, `mode` and
  `codeChallenge`. Nothing is sent.
- `SocialSignInReturn.parse(callback)` reads the whole callback URI or only its
  query: `code`, `provider`, `intent` (`isLink`), `error`. A `#fragment` is
  ignored; it needs no `android.net.Uri`.
- `NativeSocialSignIn.exchangeRequest(projectId, back, start)` →
  `SocialSignInExchangeRequest(url, headers, body)`: `POST` on the project host,
  `norbix-project-id`, `norbix-env` for a non-PROD start, body
  `{ code, codeVerifier }`, no credentials. Send it with any HTTP client.
- On a JVM desktop app or a server the client pair above works the same way.
- Always open the start in a Custom Tab (the system browser), never a
  `WebView`: Google refuses embedded web views, and the gateway's short
  `nb_social` cookie must stay in one browser (`error=state_mismatch` otherwise).

**Not supported:** native Google sign-in with Credential Manager / the Google
Sign-In SDK, or any flow that produces an **id_token** in the app. The gateway
has no id-token exchange endpoint, so use the browser flow above.

### JVM server (web flow)

A server-rendered web app uses the same start and exchange, with `returnUrl`
(or the mode's Callback URL) pointing at a page on your server:

```kotlin
// GET /login/google — keep the verifier in the server-side session, never in the URL.
val pkce = Pkce.create()
session["pkce"] = pkce.codeVerifier
redirect(api.membership.socialSignInUrl(
    "google", returnUrl = "https://app.example.com/auth/return", codeChallenge = pkce.codeChallenge,
))

// GET /auth/return?code=…&provider=…  (or ?error=…)
when (val r = api.membership.completeNativeSocialSignIn(request.fullUrl, session.remove("pkce") as String)) {
    is SocialSignInResult.SignedIn -> /* store r.bearerToken in the session */
    is SocialSignInResult.LinkCode -> /* finish with linkIdentity */
    is SocialSignInResult.Failed -> /* show r.error */
}
```

`returnUrl` must be absolute `https` (http only on localhost) and its origin
in the project's allowed origins (or the project's hosted Admin Portal). The
gateway binds the sign-in to the browser with its `nb_social` cookie, so the
browser that starts must be the one that comes back. A `NorbixApi` instance
shared between users must not keep one user's token: pass the token per call
or use one client per user.

### The calls one by one

```kotlin
// 1. PKCE: keep the verifier in memory; only the challenge travels.
val pkce = Pkce.create()
val start = api.membership.socialSignInUrl(
    "google", returnUrl = "https://app.example.com/oauth/callback", codeChallenge = pkce.codeChallenge,
)

// 2. The return page gets ?code=…&provider=google (or ?error=…). Trade the code within 2 minutes:
val token = api.membership.exchangeSocialSignInCode(
    mapOf("provider" to "google", "code" to code, "codeVerifier" to pkce.codeVerifier),
) as Map<*, *>
// token["bearerToken"]: the project JWT (a sliding 30 days, never past 90 days,
// renewed through onSessionToken; no refresh token)

// Link another provider to the signed-in user (yourself only):
val linkPkce = Pkce.create()
val link = api.membership.startLinkIdentity(
    mapOf(
        "userId" to "usr_…", "provider" to "github", "mode" to "android",
        "codeChallenge" to linkPkce.codeChallenge,
    ),
) as Map<*, *>
// open link["authorizeUrl"]; it comes back with ?intent=link&code=… (completeNativeSocialSignIn → LinkCode)
api.membership.linkIdentity(mapOf("userId" to "usr_…", "code" to linkCode, "codeVerifier" to linkPkce.codeVerifier))
```

- `socialSignInUrl(provider, mode, returnUrl, codeChallenge, env)` puts the
  project id and a non-PROD env in the query, because a navigation sends no
  headers. The start and the provider callback have no call method.
- `exchangeSocialSignInCode` sends no credentials, even when the client has a
  key or a JWT: the gateway refuses an old token on any route, and the
  exchange is how a user signs in again. For a non-PROD start, the exchange
  must go to the same env (the client's `env`, or `completeNativeSocialSignIn`
  with the start).
- `linkIdentity` now takes `userId` and `code` (the link code); `provider` /
  `providerToken` are gone.
- PKCE (S256): `Pkce.create()` (`ai.norbix.sdk.core`) gives `codeVerifier`
  and `codeChallenge` (32 random bytes, base64url). Optional on the web,
  required in practice for native apps. A code started with a challenge needs
  its verifier; a verifier for a code started without one is refused too.

### Errors

On the app page (`?error=…`, `SocialSignInResult.Failed`): `access_denied` (or
another provider error), `email_in_use`, `invite_only`, `user_blocked`,
`state_mismatch` (the callback came back in another browser, or the cookie was
lost — for example a WebView), `return_url_not_allowed`,
`provider_not_available`, `integration_not_configured`, `provider_error`,
`account_not_ready`, `no_users_database`, `sign_in_refused`, `no_code`.

JSON errors at the start (shown in the browser, not to the app):
`CM-ERRORS-MEMBERSHIP-050` (mode not found), `-052` (`returnUrl` refused and
the mode has no failure page), 400 for a PKCE challenge that is not valid, and
`CM-ERRORS-PROJECTS-040` from an SDK older than this one (the start on the
shared host for a project in another region).

From the exchange (`NorbixError` on the client, the `responseStatus.errorCode`
of a 4xx otherwise): `CM-ERRORS-MEMBERSHIP-051` (code used, expired or
unknown), `-058` (PKCE: `context.Reason` `verifier_missing`, `verifier_wrong`
or `challenge_missing`; the code is used up — start again).

From the link calls (`startLinkIdentity` / `linkIdentity`): `-055` (409, the
provider account belongs to another user), `-056` (403, not yourself), `-058`
as above, `-059` (the challenge is not a 43-character S256).

## Password change answers the credential version

`changePassword` (`POST /{version}/membership/userauth/password/change`) and
`confirmPasswordReset` (`POST /{version}/membership/userauth/password/reset/confirm`)
answer `{ authId, credentialVersion }` since gateway release 2.3.9 (before:
an empty OK). `credentialVersion` changes every time the member's credential
changes; the same value is on the member's auth record (`AuthDto.credentialVersion`)
so a session issued before the change can be told apart. The Kotlin SDK hands
the answer back as a map, so existing callers keep working.

## E-mail address verification for password sign-up

When the project asks for it (Hub membership authorization settings
`AllowUserVerification`, `UserVerificationCallback` and
`RequireEmailVerification`), a password sign-up gets an e-mail with a link to
the project's verification callback; Norbix adds `#token=…` to it. Both calls
are public: no token is demanded, one is sent when the client has it.

```kotlin
// The callback page reads the token from the URL fragment:
val verified = api.membership.verifyEmailAddress(mapOf("token" to token)) as Map<*, *>
// verified["authId"], verified["verifiedAtUtc"]

// Password sign-in while the e-mail is not verified yet:
try {
    api.auth.authenticate(mapOf("provider" to "credentials", "userName" to email, "password" to password))
} catch (e: NorbixError) {
    if (isEmailNotVerifiedError(e)) {
        // "Check your inbox", and offer a new link:
        api.membership.resendEmailAddressVerification(mapOf("email" to email))
    } else {
        throw e
    }
}
```

- `verifyEmailAddress` takes `token` and an optional `databaseIntegrationId`;
  it answers `authId` and `verifiedAtUtc`. Refusals:
  `CM-ERRORS-MEMBERSHIP-051` (the link is invalid, expired, used or replaced
  by a newer one) and `-049` (the link belongs to another environment).
- `resendEmailAddressVerification` takes `email` and an optional
  `databaseIntegrationId`, and always answers OK.
- `EMAIL_NOT_VERIFIED_ERROR_CODE` (`CM-ERRORS-MEMBERSHIP-USERS-052`) and
  `isEmailNotVerifiedError(error)` live in `ai.norbix.sdk.core`. The refusal is
  HTTP 401 and only happens while `RequireEmailVerification` is on.
- These are not the passkey sign-up code calls (`startEmailVerification`,
  `confirmEmailVerification`).
