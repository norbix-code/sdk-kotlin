# Social sign-in on Android and JVM servers — Kotlin SDK (support case sup_5mQE)
This file: /Users/djovaisas/Projects/norbix/worktrees/norbix-kotlin/sup-5mqe-social/docs/tasks/sup-5mqe-social-sign-in.md (branch fix/sup-5mqe-social, repo norbix-code/sdk-kotlin)

Spec (source of the facts): sup-5mQE-social-sign-in-platform-spec.md (side-session notes, 2026-12-02), gateway
`refactoringV2` at `dc515d1ba`.

## Goal
Make the Kotlin SDK ready for Google / Apple / … social sign-in on Android and JVM servers: the start link on the
project's own API host, a platform-free native pair (begin → url + verifier, complete → token / link code / error),
the new DTO fields, and docs for Android (Custom Tabs) and JVM servers.
Not in scope: any Android dependency in this package (it is a plain JVM library: `kotlin("jvm")`, Java 17, only Gson);
native id-token sign-in (Credential Manager / Google Sign-In SDK) — the gateway has no id-token exchange (spec §4);
running the flow on a device or emulator; publishing to Maven Central (manual, maintainer).

## Plan
1. [done] fix(membership): the social start link is built on the project host (`Transport.navigationUrl` → `requestBaseUrl()`), not the shared host; optional `env` per link; `ProjectHostTest` expectations moved to the project host
2. [done] feat(membership): native pair `beginNativeSocialSignIn(provider, mode, env)` → `NativeSocialSignInStart(url, codeVerifier, provider, env)`; `completeNativeSocialSignIn(callback, codeVerifier, env)` → `SocialSignInResult` (`SignedIn` / `LinkCode` / `Failed`); `SocialSignInReturn.parse(callback)` — reuses `Pkce` and `exchangeSocialSignInCode`; unit tests
3. [done] chore(types): `PublicSocialSignInDto.startUrl` / `callbackUrl` (Api + Hub references) and `MembershipIntegrationDto.callbackUrl` (Hub reference), added by hand in the generator's style — see Findings
4. [done] docs(readme): Android (Custom Tabs, intent filter / App Link, `mode=android`, PKCE, redirect URI per env, errors), not supported (native id token), JVM server web flow, host rule; "not run on a device"
5. [doing] `./gradlew build test` BUILD SUCCESSFUL, 454 tests, 0 failures, 0 skipped (442 before: +12 in `NativeSocialSignInTest`); ship with `nbx-ship --wait-release --cleanup` (pull request, rebase merge; the release tag comes from semantic-release — Maven Central only when a maintainer publishes it)

## Changes
| file | what changed | step |
|---|---|---|
| src/main/kotlin/ai/norbix/sdk/core/Transport.kt | `navigationUrl` builds on `requestBaseUrl()` (project host), new optional `env`; KDoc of `useProjectHost` / `sharedBaseUrl` | 1 |
| src/main/kotlin/ai/norbix/sdk/core/ProjectHost.kt | KDoc of `ProjectApiBaseUrl` (the link is on `project`) | 1 |
| src/test/kotlin/ai/norbix/sdk/core/ProjectHostTest.kt | 5 expectations: the link is on the project host (plain, region, written-out regional, template, pasted host) | 1 |
| src/main/kotlin/ai/norbix/sdk/api/MembershipModule.kt | `socialSignInUrl(env = …)`, `beginNativeSocialSignIn`, `completeNativeSocialSignIn` | 2 |
| src/main/kotlin/ai/norbix/sdk/core/SocialSignIn.kt | new: `NativeSocialSignInStart`, `SocialSignInReturn`, `SocialSignInResult` | 2 |
| src/test/kotlin/ai/norbix/sdk/api/NativeSocialSignInTest.kt | new: begin / parse / complete tests | 2 |
| references/api.dtos.kt · references/hub.dtos.kt | `startUrl`, `callbackUrl` on `PublicSocialSignInDto`; `callbackUrl` on `MembershipIntegrationDto` (hub) | 3 |
| docs/api/membership.md · docs/hub/membership.md · README.md | native pair, Android, JVM server, host rule, errors; `callbackUrl` on the integration | 4 |
| docs/tasks/sup-5mqe-social-sign-in.md | this file | 1–5 |

## Findings
- `references/*.dtos.kt` are made by `x kotlin` against a running Hub / Api. No host at gateway `dc515d1ba` or later was running for this task, so the three fields were added by hand in the generator's style. The next regeneration produces the same lines (the gateway members are `string?` with no `[Description]`) — left as is.
- `Transport.sharedBaseUrl()` and `ProjectApiBaseUrl.shared` are no longer used by any SDK link; kept because they are public API — left open (remove at the next cleanup if nobody reads them).
- The old docs example opened the start URL with `returnUrl` from a Custom Tab. An app scheme is refused as `returnUrl` (https on an allowed origin only), so native apps must use `mode` — fixed in the docs here.

- `docs/api/_index.md` says `membership` has 34 methods; the table in `docs/api/membership.md` had 40 rows before this change (42 now) and `MembershipModule.kt` has more `fun`s — the count was already off; left open.

## Rejected / moved out
- An Android helper (Custom Tabs launcher, `android.net.Uri` parsing) inside the SDK: the package is JVM-only, so the Custom Tabs code is a copy-ready snippet in the docs (spec §7).

## Needs you
- [ ] Run the Android flow once on a device or emulator (Custom Tab → app scheme → `completeNativeSocialSignIn`). It was NOT run on a device here; only JVM unit tests ran.
- [ ] Publish the release tag to Maven Central when you next publish (Actions → Release → Run workflow, tick `publish`).

## Open questions
- none
