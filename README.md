# norbix-kotlin

[![CI](https://github.com/norbix-code/sdk-kotlin/actions/workflows/ci.yml/badge.svg)](https://github.com/norbix-code/sdk-kotlin/actions/workflows/ci.yml)
[![Kotlin](https://img.shields.io/badge/kotlin-2.0-purple.svg)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](./LICENSE)

Official Kotlin SDK for [Norbix](https://norbix.ai). The SDK ships **two top-level clients**, one per plane:

- `NorbixApi` (package `ai.norbix.sdk.api`) — project-scoped data. Default base URL: `https://api.norbix.ai`.
- `NorbixHub` (package `ai.norbix.sdk.hub`) — project / account configuration. Default base URL: `https://hub.norbix.ai`.

Modules are exposed as flat fields on each client, so call sites read like `api.database.find(...)` or `hub.files.getFilesIntegrations(...)`.

| Client | Modules |
| --- | --- |
| `NorbixApi` | `accessToken`, `ai`, `apikeys`, `auth`, `code`, `database`, `echo`, `files`, `logs`, `membership`, `payments`, `publicProjects` |
| `NorbixHub` | `accessToken`, `account`, `ai`, `apikeys`, `auth`, `code`, `database`, `echo`, `email`, `environments`, `files`, `integrations`, `logs`, `membership`, `notifications`, `payments`, `regions`, `scheduler`, `webhooks` |

## Install

Published to Maven Central as `ai.norbix:norbix-kotlin`. Gradle:

```kotlin
repositories {
  mavenCentral()
}

dependencies {
  implementation("ai.norbix:norbix-kotlin:1.10.0") // latest: https://central.sonatype.com/artifact/ai.norbix/norbix-kotlin
}
```

Requires Java 17+; compiled for Kotlin 2.0+ consumers.

### Android

The whole SDK — `NorbixApi` and `NorbixHub` — runs on Android too.

- **Minimum Android version: API 26 (Android 8.0).** The SDK uses `java.time` and
  `java.util.Base64`, which Android has from API 26.
- Use Android Gradle Plugin 8.0 or newer (the library is built for Java 17).
- Your app needs the internet permission:
  `<uses-permission android:name="android.permission.INTERNET" />`.
- Every call is blocking. Call the SDK from a background thread, for example
  `withContext(Dispatchers.IO) { api.database.find(…) }`. A call on the main thread fails with
  `NORBIX_NETWORK_ERROR` and a message that says so.
- HTTP goes through OkHttp 4.12 (the same engine Android itself uses), which the SDK brings
  along. If your app already uses OkHttp, Gradle picks one version for both.
- Not run on a device yet: checked on the JVM with tests against a local server, and the
  build checks that the SDK calls no Java class or method that Android 8.0 lacks.

```kotlin
class NotesRepository(private val api: NorbixApi) {
    suspend fun latest() = withContext(Dispatchers.IO) {
        api.database.find(mapOf("collectionName" to "notes", "take" to 20))
    }
}
```

## Quickstart — API

```kotlin
import ai.norbix.sdk.api.NorbixApi

val api = NorbixApi(apiKey = "sk_live_xxx", projectId = "proj_123")
val response = api.database.find(mapOf("collectionName" to "orders", "take" to 20))
println(response)
```

Login flow (no API key, just user credentials):

```kotlin
import ai.norbix.sdk.api.NorbixApi
import ai.norbix.sdk.core.LoginCredentials

val api = NorbixApi(projectId = "proj_123")
val auth = api.login(LoginCredentials("alice@team.io", "secret"))
println(auth["bearerToken"])
```

## Quickstart — Hub

```kotlin
import ai.norbix.sdk.hub.NorbixHub

val hub = NorbixHub(
    apiKey = "sk_live_xxx",
    projectId = "proj_123",
)
val schemas = hub.database.getDatabaseSchemas()
val profile = hub.account.getAccountProfile()
println(profile)
```

### Sign-up: the person's marketing choice

`saveEmailUser`, `saveUserNameUser` and `savePhoneUser` take `marketingOptIn`:
`true` when the person agreed to news and offers. Leave it out and the person
starts with marketing off. Transactional e-mails always go.

```kotlin
api.membership.saveEmailUser(mapOf("email" to "ada@example.com", "password" to "secret1"), marketingOptIn = true)
```

### Preview a notification with its signed link (no sign-in)

The push, email and SMS preview routes open with the signed link (`hash`)
alone — no API key or bearer token needed. When the client does have a
token it is still sent (scope `OPTIONAL`).

```kotlin
val hub = NorbixHub(projectId = "proj_123") // no apiKey, no bearerToken
val preview = hub.notifications.previewEmailNotification(mapOf("hash" to signedLink))
// also: previewPushNotification(...), previewSmsNotification(...)
```

A signed-in member can pass `projectId` + `notificationId` instead of `hash`.
A bad or expired link comes back as a `NorbixError` with status 401.

### SMS campaigns to account users

An SMS campaign can go to the account's own people — the owner and team
members (`deliveryType = "AccountUsers"`). A member without a phone number is
skipped; each member saves their own number with `updateMyAccountUserPhone`.
The SMS template content has a `body` only (no `subject` — the sender is the
integration), and `getSmsCampaigns` takes an optional `campaignId` filter.

```kotlin
val hub = NorbixHub(bearerToken = token, projectId = "proj_123") // no accountId needed
hub.notifications.createSmsCampaign(mapOf(
    "templateId" to "tmpl_1",
    "integrationId" to "nbin_1",
    "deliveryType" to "AccountUsers",
    "accountUsers" to mapOf(
        "recipientsSourceType" to "AccountUsers",
        "recipients" to listOf("usr_owner", "usr_member"),
        "campaignTime" to 1767225600, // unix seconds, UTC
    ),
))

// Your own team-member record (not the organisation profile) and your own phone.
val me = hub.account.getMyAccountUserProfile()                          // GET /{version}/account/me
hub.account.updateMyAccountUserPhone(mapOf("phone" to "+37060000000"))  // PUT /{version}/account/me/phone; "" clears it

// Your own optional e-mails; a field left out keeps its value.
val prefs = hub.account.getMyEmailPreferences()                          // GET /{version}/account/me/email-preferences
hub.account.updateMyEmailPreferences(mapOf("newsAndOffers" to false))    // PUT /{version}/account/me/email-preferences

// The account's costs so far this month (plan, extra usage, clusters, add-ons, other regions).
val costs = hub.account.getAccountCurrentMonthCosts()                    // GET /{version}/account/costs/current-month
```

The one-message calls `getSmsCampaignMessage`, `getEmailCampaignMessage` and
`getPushCampaignMessage` (`GET …/campaigns/{campaignId}/messages/{id}`) are
gone: the gateway no longer serves that route. Use the list calls
(`get*CampaignMessages`) or the batch notification calls.

### Triggers: order and break on failure

When several triggers fire for the same event they run as a queue. Two
optional fields on `trigger` (every save: schema, membership, files and
payments triggers) shape it: `order` — a whole number, 0 or more; lower runs
earlier, a trigger without an order runs after the numbered ones, equal places
run by name — and `breakOnError` — `true` stops the later triggers of the same
event when this trigger's action fails (default `false`). Both come back on the
get and list calls; a negative `order` fails with `CM-ERRORS-TRIGGERS-008`.

```kotlin
hub.membership.saveMembershipTrigger(mapOf(
    "trigger" to mapOf(
        "type" to "Membership",
        "name" to "welcome first",
        "when" to "OnRegistered",
        "isEnabled" to true,
        "order" to 1,
        "breakOnError" to true,
        "action" to mapOf("type" to "WebhookCall"),
    ),
))
```

### Code — cloud functions

Norbix does not host code: a trigger's `Code` action, a scheduler task or a
manual call runs a function in **your** cloud (AWS Lambda, Azure Functions,
Google Cloud Functions) through a Code integration. `hub.code` lists the
functions an integration may call, their aliases and versions, invokes one by
hand, gives a sample envelope for a local run and the last runs of a trigger
or task — `getCodeFunctions`, `getCodeFunctionQualifiers`,
`invokeCodeFunction`, `getCodeFunctionEventSample`, `getCodeFunctionRuns`.

```kotlin
val functions = hub.code.getCodeFunctions(mapOf("integrationId" to "int_1", "prefix" to "orders-"))
val result = hub.code.invokeCodeFunction(
    mapOf(
        "functionRef" to mapOf("integrationId" to "int_1", "functionId" to "orders-on-update", "qualifier" to "prod"),
        "payload" to mapOf("orderId" to "6ac54a59212c29912eaddd81", "dryRun" to true),
        "invocationType" to "Sync",
    ),
)
```

Details and the envelope the function receives: [docs/hub/code.md](./docs/hub/code.md).

### Logs — write your own lines, read them on the Hub

```kotlin
api.logs.writeLogs(mapOf("entries" to listOf(mapOf(
    "level" to "error",                  // information (default) | warning | error
    "title" to "Payment failed",         // 1–200 characters
    "eventCode" to "order:payment_failed", // stored as app:order:payment_failed
    "correlationId" to "checkout-42",
    "meta" to mapOf("orderId" to "ord_1"),
))))                                     // { accepted } — queued, returns at once

val page = hub.logs.getLogs(mapOf("level" to "Error", "pageSize" to 20))
```

A 429 `CM-ERRORS-LOGGING-003` means the project's per-minute log quota is used
up; wait `NorbixError.retryAfterSeconds` (from the gateway's `Retry-After`
header) before sending again. After saving a logging integration, call
`hub.logs.testLoggingIntegration` — nothing is delivered to it until its last
test passed. Details: [`docs/api/logs.md`](docs/api/logs.md),
[`docs/hub/logs.md`](docs/hub/logs.md).

## Workflow start event (beta)

`hub.code.setCodeWorkflowStartEvent(mapOf("id" to "wf_…", "start" to mapOf("source" to "database",
"event" to "database.record.inserted", "schema" to "moto_listings", "condition" to
"return New.status == \"review\";")))` sets the event that starts a workflow and saves it as a draft;
`publishCodeWorkflow` then writes the trigger, linked to the workflow (`managedByWorkflowId`).
The condition reads `Old`, `New` and `Event`, like a trigger's activation code. A different
start answers `CM-ERRORS-WORKFLOWS-054`. `hub.code.testCodeWorkflow` starts a real run with a
test record, user or manual payload; `hub.code.saveCodeWorkflowCanvas` saves the visual builder
layout.

## Workflow step inputs and outputs (beta)

A step reads what the step before gives as `@Model.Input` (in a condition or a transform: `Input`)
and names the earlier steps it also reads in `uses`. `hub.code.validateCodeWorkflow` answers
`ports`: what the start hands over, and for each step what comes in, what it gives and which
formats its input-taking fields can take; a connection that carries another format is refused
(`CM-ERRORS-WORKFLOWS-055`). An `ai.invoke` step takes one value as data beside the prompt:
`config.context` (for example `"@Model.Input"`, the record that started the run — its file fields
go as files), `config.contextExclude` (fields that are not sent) and `config.reask` (0–3: ask
again on a wrong JSON answer).

## Composio listings and discovery

`hub.code.getMarketplaceCategories()` lists the Code Marketplace categories with
counts; `hub.code.discoverMarketplace(mapOf("category" to "email"))` (or `"vendor"`,
plus `pageSize`, `startingAfter`) answers what is `ready`, `onConnection` and
`notConnected` across Norbix, MCP and Composio listings. Browse by source with
`getMarketplaceListings(mapOf("sources" to listOf("Composio")))`; page a Composio
connection's tools with `getMarketplaceFunctionCatalog` (`pageSize`, `startingAfter`,
`prefix`) — or, before connecting, a listing's tools with `getMarketplaceListingTools`
(same paging; answers `tools`, `total`, `hasMore`); enable a Composio listing with `composioApiKey` (write-only, read it from
the environment) and `composioIntegrationName`. Details: [docs/hub/code.md](docs/hub/code.md#composio-listings-and-discovery).

## Saved secrets of an integration

`hub.integrations.getIntegrationSecrets("int_…", env = "TEST")` lists which secrets of an
integration of any module are saved (`isSet`) and which may be removed (`isOptional`) — never a
value. Remove optional ones with
`hub.integrations.removeIntegrationSecrets("int_…", listOf("webhookSigningSecret"))`; a needed key
answers `CM-ERRORS-SECRETS-012` and nothing changes.

## Keyless cloud connections

The AWS (S3, SES, Lambda) and Azure (Blob, Communication Services, Functions)
save requests take `authMode`: `Keyless` (the gateway default when left out) or
`AccessKey`. Keyless stores no secret: ask for the setup, run the script it
returns in the cloud account, then save with the same integration id and the
role ARN (AWS) or tenant + client id (Azure). A key mode needs
`acceptKeyRisk = true`, or the save is refused (`CM-ERRORS-INTEGRATIONS-034`).

```kotlin
val setup = hub.integrations.getKeylessIntegrationSetup(
    mapOf("module" to "files", "cloud" to "aws"),
) as Map<*, *>
// setup["available"], setup["unavailableReason"], setup["subject"],
// setup["audience"], setup["script"], setup["integrationId"],
// setup["templates"] — templates: ready CloudFormation / Bicep / Terraform files for this integration
```

## Sessions

A project user who signs in with a password gets a bearer token that lives a
sliding **12 hours**. With "Remember me" it lives a sliding **30 days**. It
never lives past **90 days** from sign-in; after that the user signs in again.

```kotlin
val api = NorbixApi(
    projectId = "proj_123",
    // Called when the server renews the token; save it for the next start.
    onSessionToken = { token -> tokenStore.save(token) },
)
api.login(LoginCredentials("alice@team.io", "secret", rememberMe = true))
```

- `LoginCredentials.rememberMe` is `false` by default and is sent on every
  `api.login` (project users).
- While the token is in use, an answer may carry a new one in the
  `norbix-session-token` header. When the request carried the client's own
  stored bearer token (`bearerToken`, `login` or `setBearerToken`), the client
  stores the new token, uses it for every later call and calls
  `onSessionToken(token)`. The old token still works until it expires.
- Nothing is swapped for an API key, a per-call `bearerToken`, an empty header,
  or when the stored token was changed while the request was on its way.
- When the token has expired the call fails with 401 (`NorbixError`) and the
  app shows its sign-in again.

### Sign-out and the API key

A client can have both a person's bearer token and an API key (the `apiKey`
argument or `NORBIX_API_KEY`). While it has a token, it sends the token.

- `logout()`, or `setBearerToken(null)` / `setBearerToken("")`, on a client
  that holds a token is a sign-out. After it the client does **not** use the
  API key: a call that needs credentials fails with `NorbixError`
  (`code == "NORBIX_NOT_AUTHENTICATED"`) and no request is sent,
  `isAuthenticated()` is `false`, and `realtime()` does not connect. Open
  calls still go out, with no `Authorization` header.
- `login(...)` or `setBearerToken(token)` signs a person in again.
  `setApiKey(key)` makes the client use a key again.
- A client that never held a token is not changed: `logout()` on a key-only
  client keeps the key working.

```kotlin
val api = NorbixApi(projectId = "proj_123", bearerToken = personToken) // NORBIX_API_KEY is set on the server
api.logout()
api.isAuthenticated() // false
api.database.find(mapOf("collectionName" to "orders")) // throws NORBIX_NOT_AUTHENTICATED, nothing is sent
```

### Sign-in code

A project can ask every password sign-in for a 6-digit code sent to the
login's e-mail address (project setting `RequireSignInEmailCode`). There are no
extra routes:

1. The first `api.login` (right password, no code) fails with
   `NorbixSignInCodeError`, `kind == SignInCodeKind.CODE_NEEDED`. Nobody is
   signed in, a code is in the mailbox, and `sentTo` is the masked address to
   show.
2. Send the same user name and password again with `signInCode`.

The same call without a code sends a new one (nothing new is sent within 30
seconds). A login with no e-mail address is not asked. The SDK never keeps the
password: hold it in memory only while the code screen is open.

```kotlin
import ai.norbix.sdk.core.LoginCredentials
import ai.norbix.sdk.core.NorbixSignInCodeError
import ai.norbix.sdk.core.SignInCodeKind

val tom = LoginCredentials("tom.baker@bookclub.example", password)
try {
    api.login(tom)
} catch (error: NorbixSignInCodeError) {
    // error.kind: CODE_NEEDED, WRONG_CODE, LOCKED, TOO_MANY_CODES, CANNOT_SEND
    if (error.kind == SignInCodeKind.CODE_NEEDED) showCodeScreen(error.sentTo) // "to•••@bookclub.example"
}
// later, with the code the user typed:
api.login(tom.copy(signInCode = "123456"))
```

`NorbixSignInCodeError` is still a `NorbixError` (HTTP 401), so an older
`catch (e: NorbixError)` keeps working. From Java, `isSignInCodeError(error)`
does the same check. `api.auth.authenticate(request, signInCode)` sends the
code the same way (`meta.signInCode`, beside any `meta` of the request).

| `kind` | gateway code (HTTP 401) | what to do |
| --- | --- | --- |
| `CODE_NEEDED` | `CM-ERRORS-MEMBERSHIP-USERS-055` | ask for the code; `method` is `EmailCode`, `sentTo` the masked address |
| `WRONG_CODE` | `…-056` | wrong, used or older than 10 minutes: let the user type again or ask for a new code |
| `LOCKED` | `…-057` | five wrong codes: code sign-in is locked for 30 minutes |
| `TOO_MANY_CODES` | `…-058` | five codes sent within 30 minutes: wait before asking for another |
| `CANNOT_SEND` | `…-059` | the project cannot send the e-mail right now |

The five codes are also constants: `SIGN_IN_CODE_NEEDED_ERROR_CODE`,
`SIGN_IN_CODE_WRONG_ERROR_CODE`, `SIGN_IN_CODE_LOCKED_ERROR_CODE`,
`SIGN_IN_CODE_TOO_MANY_ERROR_CODE`, `SIGN_IN_CODE_CANNOT_SEND_ERROR_CODE`.

## Configuration

Every constructor argument is optional and resolved in this order:

1. Explicit constructor argument.
2. Matching `NORBIX_*` environment variable.
3. Built-in default.

| Constructor arg  | Env variable           | Default                   |
|------------------|------------------------|---------------------------|
| `projectId`      | `NORBIX_PROJECT_ID`    | — (required for `NorbixApi`; optional for `NorbixHub`: log in and list projects first, then `hub.setProjectId(...)`). Sent as the `norbix-project-id` header |
| `apiKey`         | `NORBIX_API_KEY`       | `null`                    |
| `bearerToken`    | `NORBIX_BEARER_TOKEN`  | `null`                    |
| `onSessionToken` | —                      | `null` (called with a renewed bearer token — see [Sessions](#sessions)) |
| `accountId`      | `NORBIX_ACCOUNT_ID`    | `null` (no call needs it: account calls take the account from the token; `hub.account.verifyAccount` takes `accountId` in its request). Sent as the `norbix-account-id` header when set |
| `region`         | `NORBIX_REGION`        | `null` (no region — see [Regions](#regions)) |
| `language`       | `NORBIX_LANGUAGE`      | `null` (no `Accept-Language` — see [Language](#language)) |
| `baseUrl` (API)  | `NORBIX_API_URL`       | `https://api.norbix.ai` (calls go to the project's own host under it — see [Project host](#project-host)) |
| `baseUrl` (Hub)  | `NORBIX_HUB_URL`       | `https://hub.norbix.ai`   |
| `version` (API)  | `NORBIX_API_VERSION`   | `v3`                      |
| `version` (Hub)  | `NORBIX_HUB_VERSION`   | `v3`                      |

This means a script that exports `NORBIX_PROJECT_ID` and `NORBIX_API_KEY` can call `NorbixApi()` with no arguments.

`baseUrl` and `version` follow the same order: an address or version you pass wins over `NORBIX_API_URL` / `NORBIX_HUB_URL` / `NORBIX_API_VERSION` / `NORBIX_HUB_VERSION`, and a variable set to an empty value counts as unset. (Up to v1.61.0 these four variables won over the argument.)

### Custom domain

If Norbix answers on a custom domain, or you run it locally, point the SDK at it through `baseUrl` or the matching env var (for an install that serves project hosts, give its `{projectHostLabel}` template — see [Project host](#project-host)):

```kotlin
val api = NorbixApi(
    projectId = "proj_123",
    apiKey = "sk_live_xxx",
    baseUrl = "https://api.norbix.isidos.lt",
)

val hubLocal = NorbixHub(
    projectId = "proj_123",
    apiKey = "sk_live_xxx",
    baseUrl = "http://localhost:5001",
)
```

Or, without code changes (used when the code passes no `baseUrl`):

```bash
export NORBIX_API_URL=https://api.norbix.isidos.lt
export NORBIX_HUB_URL=https://hub.norbix.isidos.lt
```

## Regions

Norbix can serve a project from multiple regions. The SDK targets a region by sending the `nb-region` header on every request. Unlike other options there is **no default region**: when no region is configured, no header is sent and the backend picks its own default.

The region resolves in the usual configuration order: explicit constructor argument → `NORBIX_REGION` environment variable → unset.

```kotlin
val hub = NorbixHub(projectId = "proj_123", apiKey = "sk_live_xxx", region = "nb-eu-germany")
val api = NorbixApi(projectId = "proj_123", apiKey = "sk_live_xxx", region = "nb-eu-germany")
```

Or, without code changes (used when the code passes no `baseUrl`):

```bash
export NORBIX_REGION=nb-eu-germany
```

### Switching regions at runtime

Both clients expose `setRegion` / `getRegion`:

```kotlin
hub.setRegion("nb-us-east")  // subsequent requests send nb-region: nb-us-east
hub.getRegion()              // "nb-us-east"
hub.setRegion(null)          // unset: header no longer sent, default base URL restored
```

`getRegion()` returns `null` when no region is set.

### Per-call override

Methods on `hub.regions` (and `Transport.send` itself) accept an optional `region` argument that wins over the client's region for that single request. The override only changes the `nb-region` header — the base URL is not touched:

```kotlin
hub.regions.list(region = "nb-us-east")
```

### Regional base URLs

When the client points at the SDK **default** base URL, configuring a region (constructor, `NORBIX_REGION`, or `setRegion`) also composes a regional variant of that URL:

| Plane | Default                 | With `region = "nb-eu-germany"`          |
|-------|-------------------------|------------------------------------------|
| Hub   | `https://hub.norbix.ai` | `https://nb-eu-germany.hub.norbix.ai`    |
| API   | the project's own host (see [Project host](#project-host)) | the same project host — **no region label** |

API calls of a project do not get the region label: they go to the project's own host, whose DNS record already points at the project's region. Only the `nb-region` header is added. The one exception is a project id the SDK cannot decode (a test id such as `p1`): such a client keeps `https://api.norbix.ai`, or `https://nb-eu-germany.api.norbix.ai` with a region, as before.

`setRegion(null)` restores the plain default Hub URL.

A base URL you give — passed to the constructor or set via `NORBIX_HUB_URL` / `NORBIX_API_URL` — gets **no region label**: the client only sends the `nb-region` header. For the API URL, where its calls then go is in [Project host](#project-host).

## Project host

Norbix serves every project on its own API host, `https://pr-<32 hex>.api.norbix.ai`, where the label is the project id written as hex. With the default address (`https://api.norbix.ai`) every `NorbixApi` call goes to that host. The SDK builds the name from the project id with no extra call:

```kotlin
import ai.norbix.sdk.core.projectApiBaseUrl
import ai.norbix.sdk.core.projectHostLabel

val api = NorbixApi(projectId = "pr_5XvmrTA6JVggZdmEE5bGdm", apiKey = "sk_live_xxx")
api.getBaseUrl()                               // https://pr-022c4aca9f9e4df787ab0a20c83c44b6.api.norbix.ai
projectHostLabel("pr_5XvmrTA6JVggZdmEE5bGdm")  // pr-022c4aca9f9e4df787ab0a20c83c44b6
projectApiBaseUrl("https://{projectHostLabel}.api.example.com", "pr_5XvmrTA6JVggZdmEE5bGdm")
// ProjectApiBaseUrl(project=https://pr-022c….api.example.com, shared=https://api.example.com)
```

Which address a project's API calls use, from the API base URL the client has (`baseUrl` or `NORBIX_API_URL`):

| base URL | calls go to |
|---|---|
| none (the default), `https://api.norbix.ai`, `https://nb-eu-germany.api.norbix.ai` | `https://pr-<hex>.api.norbix.ai` |
| a template, `https://{projectHostLabel}.api.example.com` | `https://pr-<hex>.api.example.com` |
| a project's host already, `https://pr-<hex>.api.example.com` | the same, with the current project's label |
| anything else (`https://api.example.com`, staging, localhost, `http://`) | as given |

An install on its own domain gives its template in `GET /v3/echo` → `apiUrlTemplate` when it serves project hosts; put that as `baseUrl` (or `NORBIX_API_URL`). Without it the install's plain address is used as given. The placeholder is `PROJECT_HOST_LABEL_PLACEHOLDER` (`{projectHostLabel}`); scheme, port and path are kept as given.

What changes:

- All `NorbixApi` calls — data, files, membership, login (`/auth`), payments, code, logs, AI, echo — go to the project host. The host is worked out from the current project id on every call, so host and header always name the same project.
- With a region, the host is still the project host, with no region label (see [Regional base URLs](#regional-base-urls)).
- The social sign-in link (`api.membership.socialSignInUrl`, `beginNativeSocialSignIn`) is on the project host too, like the calls: the sign-in callback comes back there, and the shared host refuses a project processed in another region (`CM-ERRORS-PROJECTS-040`).

What does not change:

- The `norbix-project-id` header is still sent, and `nb-region` too when a region is set.
- `NorbixHub` stays on its address: `https://hub.norbix.ai` (or `https://<region>.hub.norbix.ai`), or the one you give.
- A project id that is not a Norbix id (`p1`, `proj_123`) keeps the shared address (a template without its label); `projectHostLabel` returns `null` and nothing throws.

**Firewalls:** if you allow outgoing traffic by host name, allow `*.api.norbix.ai`, not only `api.norbix.ai`.

### Managing regions — `hub.regions`

`hub.regions.list()` (`GET /{version}/account/regions`, token only) lists the regions available to the account. Each item carries `id` (the region code), `continent`, and `name`:

```json
{ "items": [ { "id": "nb-eu-germany", "continent": "Europe", "name": "Germany" } ] }
```

`hub.regions.updateProjectRegions(...)` (`PATCH /{version}/account/projects/{projectId}/settings/regions`, token only) updates the project's regions. `primaryRegion` and `additionalRegions` are region code strings; pass `null` to leave one unchanged. Empty response on success:

```kotlin
hub.regions.updateProjectRegions(
    projectId = "proj_123",
    primaryRegion = "nb-eu-germany",
    additionalRegions = listOf("nb-us-east"),
)
```

### Regions at project creation

The SDK is untyped on the wire, so `hub.account.createProject` takes a `Map` and passes the region keys straight through to the gateway:

```kotlin
hub.account.createProject(mapOf(
    "name" to "My project",
    "primaryRegion" to "nb-eu-germany",
    "additionalRegions" to listOf("nb-us-east"),
))
```

### Trigger runs and execution identities

A trigger save and a scheduler task save take `executionIdentityId`: an id from
`hub.membership.getExecutionIdentities()`, or nothing for the environment's default
identity. `hub.membership.createExecutionIdentity(mapOf("name" to ..., "roleIds" to ...))`
makes one, and `hub.triggers.checkTriggerExecutionIdentity(...)` answers what an identity
lacks for an action without saving. A Code or Marketplace action no longer takes
`runAsUserId`. `hub.triggers.getTriggerRuns(mapOf("triggerType" to ..., "triggerId" to ...))`
lists one trigger's runs for 30 days; `getTriggerRun(mapOf("id" to ..., "triggerType" to ...))`
reads one, and the type is required. Template updates answer `id` and `warnings`.

## Language

The gateway picks the answer's language from the standard `Accept-Language` header only (q-values are honoured; when nothing matches, the project's default language is used). The answer names the language it used in `Content-Language`. The old `cultureCode` request field and the `CultureCode` / `norbix-language` headers are gone; the SDK does not send them.

Set `language` on the client to send `Accept-Language` on every request. Like `region` there is **no default**: when unset, no header is sent. It resolves in the usual order: constructor argument → `NORBIX_LANGUAGE` → unset.

```kotlin
val api = NorbixApi(projectId = "proj_123", apiKey = "sk_live_xxx", language = "lt")
val hub = NorbixHub(projectId = "proj_123", apiKey = "sk_live_xxx", language = "lt-LT, en;q=0.8")

hub.setLanguage("en")            // subsequent requests send Accept-Language: en
hub.getLanguage()                // "en"
hub.setLanguage(null)            // unset: header no longer sent

hub.regions.list(language = "de") // per-call override, same places as `region`
hub.transport.send(path = "/{version}/echo", method = "GET", language = "de")
```

The language never changes the base URL. A client `language` replaces an `Accept-Language` entry in `defaultHeaders`.

## Errors

```kotlin
try {
    api.files.getFileInfo(mapOf("filesIntegrationId" to id, "path" to "a/b.txt"))
} catch (e: NorbixError) {
    // httpStatus / errorCode are the names every Norbix SDK uses.
    // status / code are the same values, kept for older code.
    println("${e.httpStatus} ${e.errorCode}: ${e.message}")
    e.errors.forEach { println("${it.errorCode} ${it.fieldName}: ${it.message}") }
    println(e.body) // the answer exactly as it arrived
}
```

`message` and `errorCode` are the gateway's own. The gateway puts them inside
`responseStatus.errors[]`, so the SDK reads that list first, takes the first
entry for the message and the code, and keeps every entry in `errors`. Only
when the body has no `responseStatus` are the top-level `message` and
`errorCode` read. `Request failed (HTTP N)` with the code `HTTP_<status>` is
the last fallback, used when the body says nothing — a 500 page that is not
JSON, say.

`retryAfterSeconds` (`Int?`) is the answer's `Retry-After` header in whole
seconds — the number itself, or the seconds until the HTTP date it names (never
below 0); `null` when the header is absent or unreadable. A 429 carries it, for
example `CM-ERRORS-LOGGING-003` from `api.logs.writeLogs` when the project's
per-minute log quota is used up:

```kotlin
try {
    api.logs.writeLogs(mapOf("entries" to entries))
} catch (e: NorbixError) {
    if (e.httpStatus != 429) throw e
    Thread.sleep((e.retryAfterSeconds ?: 60) * 1000L) // then send the entries again
}
```

### Breaking change — a refused call now throws

The gateway answers a business refusal (an unknown id, a rule that says no)
with **HTTP 200** and `responseStatus.isSuccess = false`. The SDK used to hand
that answer back as a normal value, so code carried on as if the call had
worked. It now throws a `NorbixError` with `httpStatus` 200 and the gateway's
message and error code.

If your code checked the `responseStatus` of the answer itself, move that check
into a `try / catch`. Endpoints that answer with raw bytes rather than a
document (`sendBytes` — file download, the public file link) are not JSON and
are unchanged.

## Realtime events

`api.realtime()` receives, live, the events a workflow `sse.publish` step or a
trigger's SSE action sends to the signed-in user — no polling. It opens
`/event-stream` on the project's API host with the user's token (read again at
every connect, so a renewed token is used), keeps the subscription alive with
heartbeats, and reconnects with backoff when the connection drops.

```kotlin
api.login(LoginCredentials("olivia@example.com", "…"))   // on a background thread

val realtime = api.realtime()                              // this user's own events
realtime.on("picture.progress") { event ->
    // event.data: the step's mapped tokens + workflowId, runId, stepId
    println(event.string("percent"))
}
realtime.connect()                                         // suspends until the stream is open
// …
realtime.close()
```

In Compose, collect the `Flow`:

```kotlin
val realtime = remember { api.realtime() }
LaunchedEffect(Unit) { realtime.connect() }
DisposableEffect(Unit) { onDispose { realtime.close() } }
val progress by realtime.events
    .filter { it.name == "picture.progress" }
    .map { it.string("percent")?.toIntOrNull() ?: 0 }
    .collectAsState(initial = 0)
```

- `event.name` is the step's `eventName` (default `workflow.step.{stepId}`),
  `event.data` the payload's `data`; `event.decode<MyClass>()` decodes it
  with Gson. `event.notificationId` is set when the step had `persist: true`.
- `realtime.status` is a `StateFlow` (`CONNECTING`, `OPEN`, `RECONNECTING`,
  `REFUSED`, `CLOSED`); `onStatus { }` / `onError { }` take callbacks.
  From Java or code without a coroutine, `realtime.start()` starts it.
- Events sent to one user (`ToCurrentUser`, `ToSpecifiedUsers`) need no
  channel. To also receive `ToAll` events:
  `api.realtime(channels = listOf(NorbixRealtimeChannels.inApp(projectId)))`.
- A 401 / 403 / 404 on connect is final: `connect()` throws a `NorbixError`
  (the gateway's `code`), the status is `REFUSED`, there is no retry.
- There is no replay: an event sent while the app was offline or in the
  background is not sent again. When the status becomes `OPEN`, read the
  current state once.
- Handlers run on an IO thread; switch to the main thread for UI work (or
  collect `events` in a UI scope). Call `close()` when the screen goes away:
  the client runs until then.
- Needs `kotlinx-coroutines-core` (a dependency of the SDK since this release).

## Resource cleanup

Both clients implement `AutoCloseable`, so they work with `use { }`:

```kotlin
NorbixApi(projectId = "proj_123", apiKey = "sk_live_xxx").use { api ->
    api.echo.echo()
}
```

## SDK maintenance

API/Hub modules, tests, and per-module docs are generated by the SDK maintenance workflow.

## Versioning

The major version is frozen at **v1** until the public launch.

- A breaking change is released as a **minor** (for example v1.2.0 → v1.3.0), never as a new major.
- Write it as `feat(<scope>): <what>` and add a line `Breaking: <what changed and what callers must do>` in plain words, in the pull-request body and in the commit message.
- Never mark it the conventional-commits way: no `!` in the title (`feat!:`), no BREAKING CHANGE footer. The `PR title` check fails a pull request that does.
- As a safety net, the release config (`.releaserc.json` → `releaseRules`) maps breaking commits to a minor, so one that slips through still does not bump the major.

### Releases and Maven Central

Every merge to `main` creates a version tag and a GitHub Release. Maven Central
gets a version only when a maintainer publishes the latest tag by hand
(Actions → Release → Run workflow, tick `publish`), a few times a month at most —
Maven Central limits how many releases the `norbix` organization may publish
each month. So not every tag is on Maven Central: use the newest version listed
at https://central.sonatype.com/artifact/ai.norbix/norbix-kotlin.

## Development

```bash
./gradlew test
./gradlew build
```

## End-user AI chat and project AI settings

`api.ai` is the end-user AI chat for a signed-in project user: availability,
sessions, entries, feedback, attachments, memory and `startEndUserChatTurn`,
which answers at once with a `turnId`. The answer streams over the gateway's
SSE endpoint on the user's own channel `ai-chat:{projectId}:{authId}`
(events `ai.chat.turn.*`, `ai.chat.session.*`); a subscription to another
user's channel is refused with 403 and
`responseStatus.errorCode = "AiChatChannelRefused"` before the stream starts —
do not retry it. This SDK has no SSE client. Path tokens are read from the
request map.

```kotlin
val turn = api.ai.startEndUserChatTurn(mapOf("sessionId" to sessionId, "message" to "What can you do?"))
val entries = api.ai.getEndUserChatEntries(mapOf("SessionId" to sessionId))
```

**Held actions.** A tool that changes something (sends, pays, creates,
deletes) is not run by the assistant: it lands in the chat as an
`action.pending` entry with the tool and its exact arguments, and runs only on
the signed-in user's own decision — never on the model's word.
`decideEndUserChatAction` with `"decision" to "apply"` runs it once, as the
user; `"dismiss"` runs nothing. The answer's `status` is `applied`, `failed` or
`skipped`; a second decision is refused with 409.

```kotlin
api.ai.decideEndUserChatAction(mapOf("SessionId" to sessionId, "EntryId" to entryId, "decision" to "apply"))
```

Project owners configure the assistant on the Hub: `hub.account`
(`getProjectAiSettings`, `updateProjectAiSettings`, `createProjectAiAssistant`,
`updateProjectAiAssistant`, `deleteProjectAiAssistant`, `getProjectAiUsage`)
and `hub.ai` (`getEmbeddingIntegrations`,
`saveEmbeddingIntegration`, `getEmbeddingIntegration`,
`deleteEmbeddingIntegration`, `testEmbeddingIntegration`,
`setLlmIntegrationAsDefault`). Tables: `docs/api/ai.md`, `docs/hub/ai.md`,
`docs/hub/account.md`.

## Social sign-in and link identity

Google, Apple, Microsoft, GitHub, Facebook, X and Okta for project users.
The start link is built on the project's own host (`https://pr-<32 hex>.api.norbix.ai`),
the same host the API calls use.

- **Android, native first:** the API client runs on Android (v1.58.0, OkHttp), so the app calls it
  directly. Google with Credential Manager (`GetGoogleIdOption`, `serverClientId` = the integration's
  web client id, `setNonce(NorbixNonce.make().raw)`) gives an ID token →
  `api.membership.signInWithIdToken("google", idToken = …, rawNonce = …)`. The Android OAuth client
  must exist in Google Cloud and its id goes into the integration's native client ids
  (`nativeClientIds`). Facebook Login for Android gives an access token →
  `signInWithIdToken("facebook", accessToken = …)`. `NorbixNonce.make()` gives `raw` and its
  `sha256` hex.
- **Android, the browser way** (Apple, GitHub, X, …): save your app link
  (`com.example.app://auth/callback` or an App Link) in Membership → App return addresses, then
  `api.membership.beginNativeSocialSignIn(provider, returnUrl = APP_LINK)` gives the start URL (with
  a PKCE `codeChallenge`) and the `codeVerifier`; open the URL in a Custom Tab (`androidx.browser`,
  never a WebView); catch the app link with an intent filter;
  `api.membership.completeNativeSocialSignIn(callback, start)` finishes it (off the main thread).
  Register the integration's `callbackUrl` at the provider. OAuth modes are gone (no `mode`).
  Optional: the client-free helpers in `ai.norbix.sdk.core` (`NativeSocialSignIn.begin`,
  `SocialSignInReturn.parse`, `.exchangeRequest`, `.idTokenRequest`) build the same calls for your
  own HTTP client.
  Not run on a device yet: written from the gateway contract and checked with unit tests only.
- **JVM desktop apps:** the same pair on the client: `api.membership.beginNativeSocialSignIn` and
  `completeNativeSocialSignIn(callback, start)` → `SignedIn` / `LinkCode` / `Failed`.
- **JVM server (web):** `socialSignInUrl(provider, returnUrl = …, codeChallenge = …)`, then
  `completeNativeSocialSignIn` (or `exchangeSocialSignInCode`) on the return page.
- Links: `startLinkIdentity` and `linkIdentity`.

Full guide (setup, snippets, errors): [docs/api/membership.md](docs/api/membership.md#social-sign-in-and-link-identity).

## Project settings, public config, MCP endpoint and AI service users

- `hub.account`: `updateProjectAdminUrl`, `updateProjectLegalDocuments`,
  `getAdminPortalStructure`, `assignAdminPortalServiceUser`. Saved legal
  documents, the brand and the sign-in settings are always public.
- `api.publicProjects`: `getPublicProjectConfig`, `getPublicProjectLegal` — no
  sign-in; sent with no `Authorization` header.
- `hub.account`, AI service users: `createAiServiceUser`, `listAiServiceUsers`,
  `rotateAiServiceUserKey`, `revokeAiServiceUserKey`, `deleteAiServiceUser`.
- `hub.account`, developer MCP endpoint: `sendMcpMessage`, `openMcpStream`,
  `endMcpSession`. They return an `McpResponse` that carries the session id
  from the `Mcp-Session-Id` answer header.

```kotlin
hub.account.updateProjectLegalDocuments(mapOf("projectId" to projectId, "termsMarkdown" to "# Terms"))
val terms = api.publicProjects.getPublicProjectLegal(projectId = projectId, kind = "terms")
```

Tables and the MCP example: `docs/hub/account.md`, `docs/api/public_projects.md`.

