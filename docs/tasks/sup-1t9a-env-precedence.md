# Explicit baseUrl / version lose to NORBIX_* env vars
This file: /Users/djovaisas/Projects/norbix/worktrees/norbix-kotlin/blissful-thompson-ba60b9/docs/tasks/sup-1t9a-env-precedence.md (branch fix/env-precedence; after merge: /Users/djovaisas/Projects/norbix/sdks/norbix-kotlin/docs/tasks/sup-1t9a-env-precedence.md on main)

## Goal
Make every constructor option of NorbixApi and NorbixHub follow the documented order: explicit argument → NORBIX_* environment variable → built-in default.
Not in scope: other SDKs (same pattern may exist there — not checked here).

## Plan
1. [done] test(sdk-kotlin:config): table test over every option, both clients — red on v1.61.0 for baseUrl and version only
2. [done] fix(sdk-kotlin:config): baseUrl / version are nullable and resolve argument → env → default; blank env counts as unset
3. [done] docs(sdk-kotlin:readme): Configuration section states the order for baseUrl / version and the change
4. [doing] release(sdk-kotlin): PR with nbx-ship (rebase), semantic-release tags the patch, publish to Maven Central by hand

## Changes
| file (repo-relative, branch fix/env-precedence) | what changed | step |
|------|--------------|------|
| src/test/kotlin/ai/norbix/sdk/core/EnvPrecedenceTest.kt | new: 8 tests, explicit / env / default per option | 1 |
| src/main/kotlin/ai/norbix/sdk/core/ClientEnvironment.kt | new: internal seam for reading the environment | 1 |
| src/main/kotlin/ai/norbix/sdk/api/NorbixApi.kt | baseUrl / version nullable, argument first | 2 |
| src/main/kotlin/ai/norbix/sdk/hub/NorbixHub.kt | same | 2 |
| README.md | Configuration + Custom domain note | 3 |

## Findings
fix(sdk-kotlin:config): environment variable won over an explicit baseUrl / version — done   ref: sup_1T9a17q6lHDQnc9LstyBHY
```kotlin
// before — src/main/kotlin/ai/norbix/sdk/api/NorbixApi.kt:74,90 (main @ v1.61.0)
        val resolvedBaseUrl = sysEnv["NORBIX_API_URL"] ?: baseUrl          // <-- here: env first
                version = sysEnv["NORBIX_API_VERSION"] ?: version,         // <-- here: env first
// after
        val resolvedBaseUrl = baseUrl ?: sysEnv["NORBIX_API_URL"]?.takeIf { it.isNotBlank() } ?: DEFAULT_BASE_URL
                version = version ?: sysEnv["NORBIX_API_VERSION"]?.takeIf { it.isNotBlank() } ?: DEFAULT_VERSION,
```
NorbixHub.kt had the same two lines with NORBIX_HUB_URL / NORBIX_HUB_VERSION.
Red run before the fix (8 tests, 4 failed):
```
expected: <http://arg-hub.example> but was: <http://env-hub.example>
expected: <http://arg-api.example> but was: <http://env-api.example>
expected: <https://env-region.api.norbix.ai> but was: <http://env-api.example>
expected: <https://api.norbix.ai> but was: < >
```
Other options checked (projectId, apiKey, bearerToken, accountId, env, region, language): already argument first — covered by the same test.

## Rejected / moved out
- decision(sdk-kotlin:config): keep `String` with a default and compare to it — rejected — cannot tell an explicit `baseUrl = DEFAULT_BASE_URL` from an omitted one

## Needs you
- (none)

## Open questions
- (none)
