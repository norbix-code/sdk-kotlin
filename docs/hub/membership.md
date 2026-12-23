# HUB · Membership

| Method | Verb | Path | Scope |
| --- | --- | --- | --- |
| `deleteMembershipTrigger` | `DELETE` | `/{version}/membership/triggers/{triggerId}` | `project` |
| `disableMembershipTrigger` | `PATCH` | `/{version}/membership/triggers/{triggerId}/disable` | `project` |
| `enableMembershipTrigger` | `PATCH` | `/{version}/membership/triggers/{triggerId}/enable` | `project` |
| `getMembershipTrigger` | `GET` | `/{version}/membership/triggers/{id}` | `project` |
| `getMembershipTriggers` | `GET` | `/{version}/membership/triggers` | `project` |
| `getMembershipTriggerEventValues` | `GET` | `/{version}/membership/triggers/event-values` | `project` |
| `getMembershipEmailBindings` | `GET` | `/{version}/membership/settings/email-bindings` | `project` |
| `saveMembershipTrigger` | `POST` | `/{version}/membership/triggers` | `project` |
| `createRole` | `POST` | `/{version}/membership/roles` | `project` |
| `deleteRole` | `DELETE` | `/{version}/membership/roles` | `project` |
| `getRole` | `GET` | `/{version}/membership/roles/{Id}` | `project` |
| `getRoles` | `GET` | `/{version}/membership/roles` | `project` |
| `updateRolePolicies` | `PATCH` | `/{version}/membership/roles` | `project` |
| `createPolicy` | `POST` | `/{version}/membership/policies` | `project` |
| `deletePolicy` | `DELETE` | `/{version}/membership/policies` | `project` |
| `getPolicy` | `GET` | `/{version}/membership/policies/{Id}` | `project` |
| `getPolicies` | `GET` | `/{version}/membership/policies` | `project` |
| `updatePolicy` | `PUT` | `/{version}/membership/policies` | `project` |
| `deleteMembershipIntegration` | `DELETE` | `/{version}/membership/integrations/{Id}` | `project` |
| `disableMembershipIntegration` | `PUT` | `/{version}/membership/integrations/{Id}/disable` | `project` |
| `enableMembershipIntegration` | `PUT` | `/{version}/membership/integrations/{Id}/enable` | `project` |
| `getMembershipIntegration` | `GET` | `/{version}/membership/integrations/{id}` | `project` |
| `getMembershipIntegrations` | `GET` | `/{version}/membership/integrations` | `project` |
| `saveMembershipIntegration` | `POST` | `/{version}/membership/integrations` | `project` |
| `getAuthorizationSettings` | `GET` | `/{version}/membership/authorization` | `project` |
| `updateAuthorizationSettings` | `PUT` | `/{version}/membership/authorization` | `project` |
| `getPasskeySettings` | `GET` | `/{version}/membership/passkey/settings` | `project` |
| `savePasskeySettings` | `POST` | `/{version}/membership/passkey/settings` | `project` |
| `getUserAiPlan` | `GET` | `/{version}/membership/users/{userId}/ai-plan` | `project` |

## The redirect URI of a social sign-in integration

`getMembershipIntegration` answers `item.callbackUrl` for a social provider:
the exact redirect URI to register at the provider (Google "Authorized redirect
URIs", Apple "Return URLs"),
`https://pr-<32 hex>.api.norbix.ai/v3/membership/auth/social/<provider>/callback/pr_…/<ENV>`
— on the project's own API host, one per environment that signs users in. It is
filled on read, never stored, and `null` for a provider with no sign-in or an
install with no public address. The app side is in
[API · Membership](../api/membership.md#social-sign-in-and-link-identity).
