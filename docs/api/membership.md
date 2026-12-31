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
| `beginNativeSocialSignIn` | — | start URL (`returnUrl` = your app link + PKCE `codeChallenge`) and its `codeVerifier`; no call | — |
| `signInWithIdToken` | `POST` | `/{version}/membership/auth/social/{Provider}/id-token` (native: a provider ID token or Facebook access token) | `unauthenticated` |
| `mergeSocialSignIn` | `POST` | `/{version}/membership/auth/social/{Provider}/merge` (the merge step after `merge_required`: the existing account's password once) | `unauthenticated` |
| `NativeSocialSignIn.begin` / `.exchangeRequest` / `.idTokenRequest` / `.mergeRequest` (core, no client — optional) | — | the same start URL, the exchange, the id-token sign-in and the merge as plain requests; nothing sent | — |
| `completeNativeSocialSignIn` | `POST` | reads the app callback, then `/{version}/membership/auth/social/{Provider}/exchange` (none for an error, a link code or `merge_required`) | `unauthenticated` |

## Sign-up and marketing

`saveEmailUser`, `saveUserNameUser` and `savePhoneUser` take `marketingOptIn`:
`true` when the person agreed to news and offers (the sign-up form's checkbox).
Leave it out and the person starts with marketing off. Transactional e-mails
always go. A person who is already a contact keeps their own choice.

```kotlin
api.membership.saveEmailUser(
    mapOf("email" to "ada@example.com", "password" to "secret1"),
    marketingOptIn = true,
)
```

The same key goes in `marketingOptIn` of a request map; the parameter wins when
both are given. From Java the one-argument form still works (`@JvmOverloads`).

## Social sign-in and link identity

Project users can sign in with Google, Apple, Microsoft, GitHub, Facebook, X or
Okta. The project's enabled providers are in the public config
(`publicProjects.getPublicProjectConfig` → `auth.socialSignIn[]`: `provider`,
`displayName`, `startPath`, `startUrl` — the absolute start link on the
project host — and `callbackUrl`, the redirect URI to register at the provider).

There are two ways:

- **Native (phones)** — the provider's own sign-in on the phone gives the app
  an ID token (or, for Facebook on Android, an access token). The app sends it
  to `api.membership.signInWithIdToken(…)`. No browser.
- **Browser** — the app opens the start link in the system browser; the user
  comes back to the app link you give as `returnUrl`; the app trades the
  one-time code for a token.

Both end with the same answer: `bearerToken`, `userId`, `displayName`,
`expiresAt`, `meta.credentialVersion`. The client does not store the token by
itself; call `api.setBearerToken(…)`. Either way can stop one step short with
`merge_required` — the e-mail belongs to a password account that never
verified it — and go on with one password step: see "The merge step" below.

### The browser flow, step by step

1. **Start** — a browser navigation (not a call) to
   `https://pr-<32 hex>.api.norbix.ai/v3/membership/auth/social/<provider>?projectId=pr_…[&env=TEST][&returnUrl=…][&codeChallenge=…]`.
   The gateway redirects to the provider.
2. The provider sends the browser back to the integration's **callback**
   (`callbackUrl`: the environment's Admin Portal address when one is saved,
   else the project host). It forwards to the gateway on the project host.
3. The gateway redirects to the **app page** — `returnUrl` — with
   `?code=<one-time>&provider=<p>` (`&intent=link` after a link), or
   `?error=<value>`. `returnUrl` is an `https` page on one of the project's
   allowed origins (http only on localhost), or exactly one of the project's
   **app return addresses** (Norbix Cloud → Membership → App return
   addresses, e.g. `com.example.app://auth/callback`). With no `returnUrl` the
   user lands on the environment's Admin Portal `/oauth/callback`.
4. **Exchange** — `POST /v3/membership/auth/social/<provider>/exchange` with
   `{ code, codeVerifier? }`. The code lasts 2 minutes and works once.

**The host.** `socialSignInUrl` (and `beginNativeSocialSignIn`) build the start
link on the project's own API host — the same host the API calls use
(`https://pr-<32 hex>.api.norbix.ai`, a filled `{projectHostLabel}` template, or
your `baseUrl` as given). It equals `startUrl` from the public config. The
shared host (`api.norbix.ai` / `nb-<region>.api.norbix.ai`) refuses a project
processed in another region (`400 CM-ERRORS-PROJECTS-040`).

OAuth modes are gone: there is no `mode` parameter any more. Where the user
lands is the `returnUrl`; the role a new user gets comes from the Membership
onboarding settings, like a password sign-up.

### Android

`NorbixApi` runs on Android since v1.58.0 (API 26 and up, HTTP through OkHttp;
see the README's Android section), so an Android app calls the API client directly.
Every call is a network call: run it off the main thread
(`withContext(Dispatchers.IO) { … }`).

> Not run on a device: the Android snippets below were written from the
> gateway's contract and the providers' documentation, and checked with JVM
> unit tests only. They have not been run on a device or emulator.

#### Native first: Google with Credential Manager

**1. Google Cloud.** In the Google Cloud project of the integration you need
two OAuth clients:

- the **Web application** client — its client id and secret are the ones saved
  on the Norbix Google integration. Credential Manager asks for an ID token
  *for this client* (`serverClientId`).
- an **Android** client (your package name + the SHA-1 of your signing key).
  Google refuses the sign-in on the phone when it does not exist. Put its
  client id in the integration's **native client ids**
  (`nativeClientIds`, Norbix Cloud → Membership → Google → Android client id).

**2. Dependencies** (app `build.gradle.kts`):

```kotlin
implementation("androidx.credentials:credentials:1.3.0")
implementation("androidx.credentials:credentials-play-services-auth:1.3.0")
implementation("com.google.android.libraries.identity.googleid:googleid:1.1.1")
```

**3. Sign in.**

```kotlin
import ai.norbix.sdk.api.NorbixApi
import ai.norbix.sdk.core.NorbixNonce
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

val api = NorbixApi(projectId = "pr_…") // env = "TEST" for the test environment
const val WEB_CLIENT_ID = "1234-abc.apps.googleusercontent.com" // the integration's web client id

suspend fun signInWithGoogle(activity: android.app.Activity) {
    val nonce = NorbixNonce.make()                       // fresh for every sign-in
    val option = GetGoogleIdOption.Builder()
        .setServerClientId(WEB_CLIENT_ID)
        .setFilterByAuthorizedAccounts(false)
        .setNonce(nonce.raw)                             // Google takes the raw nonce
        .build()
    val request = GetCredentialRequest.Builder().addCredentialOption(option).build()
    val credential = CredentialManager.create(activity).getCredential(activity, request).credential
    if (credential is CustomCredential && credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
        val google = GoogleIdTokenCredential.createFrom(credential.data)
        val signedIn = withContext(Dispatchers.IO) {
            api.membership.signInWithIdToken("google", idToken = google.idToken, rawNonce = nonce.raw)
        }
        api.setBearerToken(signedIn.bearerToken)         // also save it (EncryptedSharedPreferences)
    }
}
```

#### Native: Facebook Login for Android

The Facebook Android SDK gives an **access token**, not an ID token, on
Android. Send it as `accessToken`; Norbix checks it with Facebook and that it
belongs to the app id saved on the integration.

```kotlin
import com.facebook.CallbackManager
import com.facebook.FacebookCallback
import com.facebook.FacebookException
import com.facebook.login.LoginManager
import com.facebook.login.LoginResult

val callbackManager = CallbackManager.Factory.create()
LoginManager.getInstance().registerCallback(callbackManager, object : FacebookCallback<LoginResult> {
    override fun onSuccess(result: LoginResult) {
        scope.launch {
            val signedIn = withContext(Dispatchers.IO) {
                api.membership.signInWithIdToken("facebook", accessToken = result.accessToken.token)
            }
            api.setBearerToken(signedIn.bearerToken)
        }
    }
    override fun onCancel() {}
    override fun onError(error: FacebookException) = showError(error.message)
})
LoginManager.getInstance().logInWithReadPermissions(activity, callbackManager, listOf("public_profile", "email"))
```

Microsoft (MSAL) and Okta: if your app already uses their SDK, send its ID
token the same way (`signInWithIdToken("microsoft", idToken = …)`); its
audience must be the integration's client id. Apple, GitHub and X on Android:
use the browser way below.

#### `signInWithIdToken` and `NorbixNonce`

- `api.membership.signInWithIdToken(provider, idToken = null, accessToken = null, rawNonce = null, givenName = null, familyName = null, env = null)`
  → `POST /v3/membership/auth/social/{provider}/id-token` →
  `SocialSignInResult.SignedIn(provider, answer)` (`bearerToken`, `userId`,
  `answer["displayName"]`, `answer["expiresAt"]`). Providers: `google`,
  `apple`, `microsoft`, `facebook`, `okta`. Sends no credentials. `idToken`
  or `accessToken` is required; blank values are left out.
- `givenName` / `familyName`: Apple only — Apple gives the name to the app on
  the first sign-in and never puts it in the token.
- `NorbixNonce.make()` → `NorbixNonce(raw, sha256)`: `raw` is 43 random
  characters, `sha256` its SHA-256 as lower-case hex. Give the provider what
  it asks for (Google: `raw`; Apple and Facebook Limited Login: `sha256`) and
  always send `raw` as `rawNonce`. A token with a nonce works once.
- Without a client: `NativeSocialSignIn.idTokenRequest(projectId, provider, idToken = …, rawNonce = …, env = …)`
  gives the same call as a plain request (`url`, `headers`, `jsonBody()`) to
  send with your own HTTP client.

#### The browser way: Custom Tabs and an app link

For providers with no native SDK on Android (Apple, GitHub, X, Microsoft,
Okta) or if you prefer one flow for all of them.

**1. Save your app link** in Norbix Cloud → Membership → **App return
addresses** — your app's scheme URL (`com.example.app://auth/callback`) or an
App Link (`https://app.example.com/auth/callback`). An app scheme must match
exactly. Then pass it as `returnUrl`.

**2. Register the redirect URI at the provider** (Google: "Authorized
redirect URIs"; Apple: the Services ID's "Return URLs"). Use the
integration's `callbackUrl` — Cloud shows it ready to copy, and the public
config has it in `auth.socialSignIn[].callbackUrl`. It is the environment's
Admin Portal address (`https://<portal>/auth/social/<provider>/callback`) when
one is saved, else the project host. It is not your app link: the provider
never sees the app link.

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
const val APP_LINK = "com.example.app://auth/callback" // saved under Membership → App return addresses

// Sign-in button: keep `start` in memory (a ViewModel), never in a URL or on disk in plain text.
var start: NativeSocialSignInStart? = null
fun signIn(context: android.content.Context) {
    start = api.membership.beginNativeSocialSignIn(provider = "apple", returnUrl = APP_LINK) // builds a link, sends nothing
    CustomTabsIntent.Builder().build().launchUrl(context, android.net.Uri.parse(start!!.url))
}

// AuthCallbackActivity.onCreate / onNewIntent, from a coroutine (lifecycleScope.launch { … }).
suspend fun onCallback(intent: android.content.Intent) {
    val begun = start ?: return                  // no start in memory: ignore the callback
    start = null
    val callback = intent.data?.toString() ?: return
    when (val result = withContext(Dispatchers.IO) { api.membership.completeNativeSocialSignIn(callback, begun) }) {
        is SocialSignInResult.SignedIn -> api.setBearerToken(result.bearerToken)
        is SocialSignInResult.LinkCode -> { /* finish with api.membership.linkIdentity(…) as that user */ }
        is SocialSignInResult.MergeRequired -> askForPassword(result) // see "The merge step" below
        is SocialSignInResult.Failed -> showError(result.error) // see "Errors" below
    }
}
```

- `api.membership.beginNativeSocialSignIn(provider, returnUrl, env = null)` →
  `NativeSocialSignInStart(url, codeVerifier, provider, env)`. The URL is on the
  project's own host and carries `projectId`, a non-PROD `env`, `returnUrl` and
  `codeChallenge`. Nothing is sent.
- `api.membership.completeNativeSocialSignIn(callback, start)` reads the
  callback, makes the exchange and returns `SocialSignInResult.SignedIn(provider, answer)`,
  `LinkCode(provider, code)` for `intent=link` (no call),
  `MergeRequired(provider, ticket, email, codeVerifier, env)` for
  `?error=merge_required&ticket=…` (no call; the start's verifier and env are
  handed back for the merge), or `Failed(error)` for any other `?error=…` (no call) —
  `Failed("no_code")` when the callback has neither. A refused exchange throws
  `NorbixError` (see "Errors").
- Always open the start in a Custom Tab (the system browser), never a
  `WebView`: Google refuses embedded web views, and the gateway's short
  `nb_social` cookie must stay in one browser (`error=state_mismatch` otherwise).

#### Without a client (optional)

`ai.norbix.sdk.core` has the same steps as pure code (nothing is sent), for an
app that sends the calls with its own HTTP client:
`NativeSocialSignIn.begin(projectId, provider, returnUrl, env = null, baseUrl = "https://api.norbix.ai")`,
`SocialSignInReturn.parse(callback)`,
`NativeSocialSignIn.exchangeRequest(projectId, back, start)`,
`NativeSocialSignIn.idTokenRequest(…)` and
`NativeSocialSignIn.mergeRequest(projectId, provider, ticket, password, codeVerifier)`. Each request is
`SocialSignInExchangeRequest(url, headers, body)`: `POST` on the project host,
`norbix-project-id`, `norbix-env` for a non-PROD environment, no credentials.

```kotlin
val req = NativeSocialSignIn.exchangeRequest(PROJECT_ID, SocialSignInReturn.parse(callback), begun)
val http = okhttp3.Request.Builder().url(req.url)
    .apply { req.headers.forEach { (k, v) -> header(k, v) } }
    .post(req.jsonBody().toRequestBody("application/json".toMediaType()))
    .build()
// 200: {"bearerToken": "…", "userId": "…", "displayName": "…", "expiresAt": "…", "meta": {"credentialVersion": …}}
// 4xx: {"responseStatus": {"errorCode": "CM-ERRORS-MEMBERSHIP-051", …}}
```

### JVM server (web flow)

A server-rendered web app uses the same start and exchange, with `returnUrl`
pointing at a page on your server:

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
    is SocialSignInResult.MergeRequired -> /* keep r in the session, show the password page (see "The merge step") */
    is SocialSignInResult.Failed -> /* show r.error */
}
```

`returnUrl` must be absolute `https` (http only on localhost) and its origin
in the project's allowed origins (or the project's hosted Admin Portal). The
gateway binds the sign-in to the browser with its `nb_social` cookie, so the
browser that starts must be the one that comes back. A `NorbixApi` instance
shared between users must not keep one user's token: pass the token per call
or use one client per user.

### The merge step (`merge_required`)

A person signs up with e-mail and password in a project that does not verify
e-mails, then presses "Continue with Google" with the same e-mail. The
provider proved the e-mail, the password account never did — so the sign-in
does not end in `email_in_use`: the gateway answers `merge_required` with a
short-lived ticket (5 minutes, 5 password tries). The app asks for the
existing account's password once and calls `mergeSocialSignIn`; the gateway
checks it, marks the e-mail verified, links the provider and signs the person
in — the same answer as the exchange. Trusted providers only: Google, Apple,
Facebook, GitHub.

How the answer arrives:

- **Browser way** — the app page gets
  `?error=merge_required&provider=google&ticket=…&email=o%2A%2A%2A%40example.com`
  (no code). `completeNativeSocialSignIn` returns
  `SocialSignInResult.MergeRequired(provider, ticket, email, codeVerifier, env)`
  without a call; `codeVerifier` and `env` are the start's, handed back because
  the ticket is bound to the start's PKCE challenge and environment. `SocialSignInReturn.parse`
  reads `ticket` / `email` and says `isMergeRequired`.
- **Native way** — `signInWithIdToken` (and a bare `exchangeSocialSignInCode`)
  throws a `NorbixError`, HTTP 409 `CM-ERRORS-MEMBERSHIP-068`;
  `readSocialMergeRequired(error)` (`ai.norbix.sdk.core`) reads it as
  `SocialMergeRequired(provider, ticket, email, message, nextStep)`, or `null`
  for any other error.

```kotlin
// Browser way: the callback said merge_required.
when (val result = api.membership.completeNativeSocialSignIn(callback, begun)) {
    is SocialSignInResult.MergeRequired -> {
        // Show one password field for result.email (masked, "o***@example.com"), then:
        val signedIn = api.membership.mergeSocialSignIn(result, password) // provider, ticket, verifier and env from result
        api.setBearerToken(signedIn.bearerToken)
    }
    else -> { /* SignedIn / LinkCode / Failed as above */ }
}

// Native way: the id-token sign-in said merge_required.
try {
    api.membership.signInWithIdToken("google", idToken = google.idToken, rawNonce = nonce.raw)
} catch (e: NorbixError) {
    val merge = readSocialMergeRequired(e) ?: throw e
    // Ask for the password of merge.email, then (no codeVerifier: the start had no challenge):
    val signedIn = api.membership.mergeSocialSignIn(merge.provider, merge.ticket, password)
    api.setBearerToken(signedIn.bearerToken)
}

// A wrong password: show the tries left and ask again.
try {
    api.membership.mergeSocialSignIn(merge.provider, merge.ticket, password, codeVerifier)
} catch (e: NorbixError) {
    when (e.code) {
        SOCIAL_MERGE_WRONG_PASSWORD_ERROR_CODE -> showTriesLeft(socialMergeAttemptsLeft(e)) // 4, 3, 2, 1, 0
        SOCIAL_MERGE_TICKET_INVALID_ERROR_CODE -> startAgain() // spent, expired, or the verifier was wrong
        else -> throw e
    }
}
```

- `api.membership.mergeSocialSignIn(provider, ticket, password, codeVerifier = null, env = null)`
  → `SocialSignInResult.SignedIn`. `POST /v3/membership/auth/social/{provider}/merge`,
  no credentials, body `{ ticket, password, codeVerifier? }`. `codeVerifier` is
  required when the start had a `codeChallenge` (always after
  `beginNativeSocialSignIn`); leave it out after an id-token sign-in. `env`:
  the environment the start was built for (default: the client's).
  `mergeSocialSignIn(merge: MergeRequired, password)` fills provider, ticket,
  verifier and env from the completion.
- Without a client: `NativeSocialSignIn.mergeRequest(projectId, provider, ticket, password, codeVerifier, env)`
  builds the same `SocialSignInExchangeRequest`.
- Constants in `ai.norbix.sdk.core`: `SOCIAL_MERGE_REQUIRED_ERROR_CODE` (068),
  `SOCIAL_MERGE_WRONG_PASSWORD_ERROR_CODE` (069),
  `SOCIAL_MERGE_TICKET_INVALID_ERROR_CODE` (070), `SOCIAL_MERGE_REQUIRED_REASON`
  (`merge_required`).
- Each wrong try also counts toward the account's own lockout. A gateway older
  than the merge route answers 404 and keeps refusing the sign-in with
  `email_in_use`.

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
        "userId" to "usr_…", "provider" to "github", "returnUrl" to "com.example.app://auth/callback",
        "codeChallenge" to linkPkce.codeChallenge,
    ),
) as Map<*, *>
// open link["authorizeUrl"]; it comes back with ?intent=link&code=… (completeNativeSocialSignIn → LinkCode)
api.membership.linkIdentity(mapOf("userId" to "usr_…", "code" to linkCode, "codeVerifier" to linkPkce.codeVerifier))
```

- `socialSignInUrl(provider, returnUrl, codeChallenge, env)` puts the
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
`merge_required` without a ticket (with one it is `SocialSignInResult.MergeRequired`),
`state_mismatch` (the callback came back in another browser, or the cookie was
lost — for example a WebView), `return_url_not_allowed`,
`provider_not_available`, `integration_not_configured`, `provider_error`,
`account_not_ready`, `no_users_database`, `sign_in_refused`, `no_code`.

JSON errors at the start (shown in the browser, not to the app):
`CM-ERRORS-MEMBERSHIP-052` (no `returnUrl` and the environment has no Admin
Portal, or `returnUrl` refused with no portal to send the error to), 400 for a
PKCE challenge that is not valid, and
`CM-ERRORS-PROJECTS-040` from an SDK older than this one (the start on the
shared host for a project in another region).

From the exchange (`NorbixError` on the client, the `responseStatus.errorCode`
of a 4xx otherwise): `CM-ERRORS-MEMBERSHIP-051` (code used, expired or
unknown), `-058` (PKCE: `context.Reason` `verifier_missing`, `verifier_wrong`
or `challenge_missing`; the code is used up — start again).

From `signInWithIdToken` (`NorbixError`): `CM-ERRORS-MEMBERSHIP-063` (the
token is not valid — `meta.Reason` says why: signature, issuer, audience,
expiry, nonce, already used; or the provider has no ID token, such as GitHub
and X), `-049` (the provider is not offered in this environment), `-054`
(refused: `email_in_use`, `invite_only`, `user_blocked`, …), `-068` (409, the
merge step — `readSocialMergeRequired(e)`; also from the exchange).

From `mergeSocialSignIn` (`NorbixError`, every one with `context.Reason` and
`context.NextStep`): `-069` (401, `wrong_password`, `context.AttemptsLeft`
`"4"`..`"0"` — `socialMergeAttemptsLeft(e)`; at 0 the ticket is spent), `-070`
(400, `ticket_invalid`: unknown, spent, expired, another provider, or a wrong
or missing `codeVerifier` — start the sign-in again), `-054`
(`account_locked` / `user_blocked`, after the password was checked), `-065`
(a bad `mode`; the ticket is not touched), 404 from a gateway older than the
route.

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
