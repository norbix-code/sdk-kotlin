# The API client runs on Android — Kotlin SDK
This file: docs/tasks/android-transport.md in norbix-code/sdk-kotlin (worked on branch feat/android-transport, merged to `main`)

## Goal
Make `NorbixApi` and `NorbixHub` run on Android as well as on the JVM, by replacing the `java.net.http` transport
with one Android has, keeping every call, header, timeout, error and session behaviour.
Not in scope: an Android-only artifact (AAR) or any Android dependency; coroutines / async API; an SSE client;
running on a device or emulator; publishing to Maven Central (manual `release.yml` run with publish=true).

## Plan
1. [done] chore(build): animal-sniffer checks the main code against the Android API 26 signature on every `check` — red first: 66 violations in `Transport.kt` and `SocialSignIn.kt`
2. [done] feat(core): the transport sends with OkHttp 4.12 instead of `java.net.http.HttpClient` — decision below
3. [done] fix(core): URL encode / decode use the `"UTF-8"` overloads (the `Charset` overloads need Android API 33)
4. [done] test(core): 20 transport tests against a local `com.sun.net.httpserver` server — GET / POST JSON, PATCH / PUT / DELETE, empty POST body, 401 / 502 / 429 / 200-refusal mapping, connection refused, redirect not followed, per-call and client timeouts (no second send), bytes untouched, raw answer headers, SSE stream with a gap longer than the timeout, renewed session token, a GET on a connection the server closed is sent again. All 20 also pass on the old `java.net.http` transport (`origin/main`, checked in a scratch worktree), so they pin the old behaviour
5. [done] docs(readme): Android can use the full client; minimum Android API 26; client-free helpers stay as an option
6. [done] `./gradlew build` green (compile, animal-sniffer 0 violations — 66 before, 478 tests, 0 failures, 0 skipped — 458 on `main` before, +20 in `TransportTest`); `publishToMavenLocal` POM lists okhttp 4.12.0 (runtime); shipped with `nbx-ship --cleanup` (pull request, rebase merge; the release tag comes from semantic-release; Maven Central only after the manual publish run)

decision(core:transport): OkHttp 4.12.0, not `HttpURLConnection` — `HttpURLConnection` on the JVM refuses PATCH
(`java.net.ProtocolException: Invalid HTTP method: PATCH`, probed on JDK 21) and the SDK has 29 PATCH calls; the
reflection workaround is blocked since JDK 17 and `X-Http-Method-Override` would change the wire for 29 routes.
OkHttp is what Android's own `HttpURLConnection` is built on, supports every verb on both platforms, minimum
Android API 21. Cost: okhttp (~790 KB) + okio.

## Changes
| file | what changed | step |
|---|---|---|
| build.gradle.kts | animal-sniffer plugin + Android API 26 signature; okhttp 4.12.0; pom description names Android | 1, 2, 5 |
| src/main/kotlin/ai/norbix/sdk/core/Transport.kt | OkHttp engine (shared client, no redirects, no retry, timeouts), `PreparedRequest` instead of `HttpRequest.Builder`, `Answer`, main-thread message, `"UTF-8"` encode | 2, 3 |
| src/main/kotlin/ai/norbix/sdk/core/SocialSignIn.kt | `"UTF-8"` encode / decode; KDoc: the client-free pair is optional | 3, 5 |
| src/test/kotlin/ai/norbix/sdk/core/ProjectHostTest.kt | reads `PreparedRequest` (url, headers) instead of `java.net.http.HttpRequest` | 2 |
| src/test/kotlin/ai/norbix/sdk/core/TransportTest.kt | new: 19 wire tests | 4 |
| src/test/kotlin/ai/norbix/sdk/api/NativeSocialSignInTest.kt | section comment | 5 |
| README.md | new "Android" install section (API 26, AGP 8, INTERNET, background thread, OkHttp); social sign-in Android bullet uses the client | 5 |
| docs/api/membership.md | Android section uses `api.membership` begin / complete; client-free pair kept as "Without a client (optional)" | 5 |
| docs/tasks/sup-5mqe-social-sign-in.md | its open "run on Android?" item points here | 5 |

## Findings
- fix(core:social): the "client-free helpers for Android" (`NativeSocialSignIn`, `SocialSignInReturn`) themselves used `URLEncoder.encode(String, Charset)` / `URLDecoder.decode(String, Charset)`, which Android has only from API 33 — so on Android 8–12 they would crash with `NoSuchMethodError` — fixed here (step 3)
    where: src/main/kotlin/ai/norbix/sdk/core/SocialSignIn.kt:80 and :240
```kotlin
// before — src/main/kotlin/ai/norbix/sdk/core/SocialSignIn.kt:79-80 (main)
        private fun decode(text: String): String =
            runCatching { URLDecoder.decode(text, StandardCharsets.UTF_8) }.getOrDefault(text)   // <-- here: Java 10 overload, Android API 33+
// before — same file:240
    private fun enc(value: String): String = java.net.URLEncoder.encode(value, StandardCharsets.UTF_8)   // <-- here: same
```
```kotlin
// after — same file:79-81 and :240-241 (feat/android-transport)
        private fun decode(text: String): String =
            // The "UTF-8" overload: the Charset one needs Android API 33.
            runCatching { URLDecoder.decode(text, "UTF-8") }.getOrDefault(text)
    // The "UTF-8" overload: the Charset one needs Android API 33.
    private fun enc(value: String): String = java.net.URLEncoder.encode(value, "UTF-8")
```
- decision(core:transport): behaviour kept from `java.net.http`, now pinned by tests — redirects not followed; OkHttp's own retry off (`retryOnConnectionFailure(false)`, it could send a POST twice) and a GET sent once more after a dropped keep-alive connection, as the old client did (found red first: `aGetOnAConnectionTheServerClosedIsSentAgain`); a timed-out call is never sent again; no cookies; `Content-Type: application/json` exactly; connect timeout = `timeoutMs`, or the per-call limit when shorter — done
- decision(core:transport): small differences, on purpose — (a) the per-call timeout now bounds every wait for the server, the answer's headers *and* each pause inside the body (before: only the headers); an SSE-only `sendRaw` (`openMcpStream`) has no read limit, so the body may pause as long as the server likes (as before) but now the wait for its headers has no limit either; (b) OkHttp asks for gzip and unzips it for you, so `sendBytes` gives the file itself if a server ever compresses it; (c) the `User-Agent` is OkHttp's; (d) HTTP/1.1 or HTTP/2 as the server offers; (e) `RawResponse.headers` keys are always lower-case (`RawResponse.header(name)` was and is case-insensitive) — done
- decision(core:transport): `Transport(config, client: java.net.http.HttpClient, gson)` loses its `client` parameter (a `java.net.http` type cannot stay in a class that must load on Android); no module passes it, only `NorbixApi` / `NorbixHub` build a `Transport`. The engine type is not exposed. Released as a minor version (major frozen) with a plain "Breaking:" note — done
- docs(architecture): `ArchitectOverview.md` items 6, 7, 9, 18 and line 61 still talk about the old `HttpClient` (an older review list) — left open
    where: ArchitectOverview.md:15
- test(sdk-kotlin:android): unverified — the jar is Java 17 bytecode (class version 61); an Android app needs AGP 8.0+ to dex it. Nothing here builds an Android app, so that line in the README is from the AGP docs, not tried — left open (see Needs you)
- chore(build): no JDK 17 on the PATH of this Mac (default is JBR 21); builds ran with `JAVA_HOME=/opt/homebrew/opt/openjdk@17/...` and `-Porg.gradle.java.installations.paths=$JAVA_HOME` — left open (local setup only; CI uses Temurin 17)

## Rejected / moved out

## Needs you
- [ ] test(sdk-kotlin:android): run one call on a real Android device or emulator (API 26+) — needs you · action: in any Android app add the new version, call `api.echo.echo()` from `Dispatchers.IO`
- [ ] release(sdk-kotlin): publish the new version to Maven Central — needs you · action: run the `release.yml` workflow with publish=true

## Open questions
