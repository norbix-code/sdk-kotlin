# Social sign-in: provider ID token, no OAuth modes
This file: /Users/djovaisas/Projects/norbix/worktrees/norbix-kotlin/feat/social-id-token/docs/tasks/social-id-token.md (branch feat/social-id-token)

## Goal
Follow the gateway's new social sign-in contract (gateway branch feat/social-portal-native, unreleased): no `mode`, `returnUrl` = the app link, and a native sign-in with a provider ID token.
Not in scope: regenerated DTOs (the Kotlin SDK sends maps), Maven Central publishing, running on a device.

## Plan
1. [done] feat(sdk-kotlin:membership:social): `mode` removed from `socialSignInUrl`, `beginNativeSocialSignIn`, `NativeSocialSignIn.begin/startUrl`; the begin pair takes a required `returnUrl`
2. [done] feat(sdk-kotlin:membership:social): `signInWithIdToken` → POST /v3/membership/auth/social/{provider}/id-token; `NativeSocialSignIn.idTokenRequest`; `NorbixNonce.make()` (raw + sha256 hex)
3. [done] test(sdk-kotlin:membership:social): local test server tests for the id-token call, client-free request, nonce; mode tests changed to returnUrl
4. [done] docs(sdk-kotlin:membership:social): Android native first (Credential Manager, Facebook), then Custom Tabs + returnUrl; README section
5. [done] release(sdk-kotlin): pull request open, not merged (waits for the gateway release) — https://github.com/norbix-code/sdk-kotlin/pull/97

## Changes
| file (absolute, branch) | what changed | step |
|------|--------------|------|
| /Users/djovaisas/Projects/norbix/worktrees/norbix-kotlin/feat/social-id-token/src/main/kotlin/ai/norbix/sdk/api/MembershipModule.kt (feat/social-id-token) | no mode; begin takes returnUrl; signInWithIdToken | 1, 2 |
| /Users/djovaisas/Projects/norbix/worktrees/norbix-kotlin/feat/social-id-token/src/main/kotlin/ai/norbix/sdk/core/SocialSignIn.kt (feat/social-id-token) | no mode; begin takes returnUrl; idTokenRequest, idTokenBody, NorbixNonce | 1, 2 |
| /Users/djovaisas/Projects/norbix/worktrees/norbix-kotlin/feat/social-id-token/src/test/kotlin/ai/norbix/sdk/api/SignInWithIdTokenTest.kt (feat/social-id-token) | new: 7 tests | 3 |
| /Users/djovaisas/Projects/norbix/worktrees/norbix-kotlin/feat/social-id-token/src/test/kotlin/ai/norbix/sdk/api/NativeSocialSignInTest.kt, MembershipSocialTest.kt (feat/social-id-token) | mode → returnUrl | 3 |
| /Users/djovaisas/Projects/norbix/worktrees/norbix-kotlin/feat/social-id-token/docs/api/membership.md, README.md (feat/social-id-token) | Android native first, browser way with returnUrl, new errors | 4 |

## Findings
- decision(sdk-kotlin:membership:social): `signInWithIdToken` returns `SocialSignInResult.SignedIn` (the same type `completeNativeSocialSignIn` gives), not a raw map — done
- decision(sdk-kotlin:membership:social): the begin pair makes `returnUrl` required: without it the gateway lands on the Admin Portal, never in the app — done
- Breaking: `mode` parameters removed (released as a minor version until launch).

## Rejected / moved out
- none

## Needs you
- [ ] blocked(sdk-kotlin:release): merge only after the gateway branch feat/social-portal-native is released — needs you · action: say "merge" when the gateway is live

## Open questions
- none
