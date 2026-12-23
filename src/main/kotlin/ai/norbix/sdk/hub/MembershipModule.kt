package ai.norbix.sdk.hub

import ai.norbix.sdk.core.Scope
import ai.norbix.sdk.core.Transport

class MembershipModule(private val transport: Transport) {
    fun deleteMembershipTrigger(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/triggers/{triggerId}",
        method = "DELETE",
        request = request,
        scope = Scope.PROJECT,
    )

    fun disableMembershipTrigger(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/triggers/{triggerId}/disable",
        method = "PATCH",
        request = request,
        scope = Scope.PROJECT,
    )

    fun enableMembershipTrigger(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/triggers/{triggerId}/enable",
        method = "PATCH",
        request = request,
        scope = Scope.PROJECT,
    )

    fun getMembershipTrigger(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/triggers/{id}",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun getMembershipTriggers(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/triggers",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    /**
     * GET /{version}/membership/triggers/event-values — every membership trigger event (`when`)
     * and the values it carries by name (`User.Email` = "Registered user → e-mail address"), with
     * the resolver (`New` / `Old`) a token binding to it is saved with. Never save such a binding
     * with resolver `Custom`: that sends the key as fixed text.
     */
    fun getMembershipTriggerEventValues(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/triggers/event-values",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    /**
     * GET /{version}/membership/settings/email-bindings — the tokens of one membership e-mail
     * template (`setting`: Welcome, Verification, PasswordReset, Invitation, Deactivation,
     * LoginAlert; optional `templateId`), each Auto / NeedsValue / NotAvailable, with the stored
     * binding. Bindings are saved with the authorization settings save (`bindings`); the save is
     * refused with CM-ERRORS-MEMBERSHIP-060 while a token has no value.
     */
    fun getMembershipEmailBindings(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/settings/email-bindings",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun saveMembershipTrigger(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/triggers",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun createRole(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/roles",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun deleteRole(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/roles",
        method = "DELETE",
        request = request,
        scope = Scope.PROJECT,
    )

    fun getRole(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/roles/{Id}",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun getRoles(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/roles",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun updateRolePolicies(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/roles",
        method = "PATCH",
        request = request,
        scope = Scope.PROJECT,
    )

    fun createPolicy(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/policies",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun deletePolicy(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/policies",
        method = "DELETE",
        request = request,
        scope = Scope.PROJECT,
    )

    fun getPolicy(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/policies/{Id}",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun getPolicies(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/policies",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun updatePolicy(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/policies",
        method = "PUT",
        request = request,
        scope = Scope.PROJECT,
    )

    fun deleteMembershipIntegration(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/integrations/{Id}",
        method = "DELETE",
        request = request,
        scope = Scope.PROJECT,
    )

    fun disableMembershipIntegration(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/integrations/{Id}/disable",
        method = "PUT",
        request = request,
        scope = Scope.PROJECT,
    )

    fun enableMembershipIntegration(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/integrations/{Id}/enable",
        method = "PUT",
        request = request,
        scope = Scope.PROJECT,
    )

    fun getMembershipIntegration(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/integrations/{id}",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun getMembershipIntegrations(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/integrations",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun saveMembershipIntegration(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/integrations",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun getPasskeySettings(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/passkey/settings",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun savePasskeySettings(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/passkey/settings",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun createContact(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/users",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun getAllContacts(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/users",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun getContact(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/users/{contactId}",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    fun deleteContact(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/users/{contactId}",
        method = "DELETE",
        request = request,
        scope = Scope.PROJECT,
    )

    fun mergeContacts(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/users/merge",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun addContactIdentity(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/users/{contactId}/identities",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun removeContactIdentity(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/users/{contactId}/identities/{authId}",
        method = "DELETE",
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

    fun promoteContactIdentity(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/users/{contactId}/identities/{authId}/promote",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    fun updateAuthenticationSettings(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/authentication",
        method = "PUT",
        request = request,
        scope = Scope.PROJECT,
    )

    /**
     * GET /{version}/membership/authorization: the project's membership authorization settings
     * (default roles, the roles a person may pick at sign-up, guests, verification, invitations,
     * password reset). The answer's `result` is a `MembershipAuthorizationViewDto`.
     */
    fun getAuthorizationSettings(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/authorization",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    /**
     * PUT /{version}/membership/authorization: changes the project's membership authorization
     * settings. Two ways: one setting at a time (`setting` names it, e.g.
     * `"DefaultRegisterRole"` with `userRegistersAsRole`; an unknown name is refused), or, with
     * `setting` left out, `defaultRoles` / `allowedRegistrationRoles` (role names; left out =
     * kept, an empty list = none) and the guest fields. Field names are those of
     * `UpdateAuthorizationSettings` in `references/hub.dtos.kt`.
     */
    fun updateAuthorizationSettings(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/authorization",
        method = "PUT",
        request = request,
        scope = Scope.PROJECT,
    )

    fun updatePasswordComplexity(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/authorization/password-complexity",
        method = "PUT",
        request = request,
        scope = Scope.PROJECT,
    )

    /** The service users a trigger, task or workflow can run as, the default first. */
    fun getExecutionIdentities(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/execution-identities",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    /** Creates a service user (`name`) with roles (`roleIds`) in one call. */
    fun createExecutionIdentity(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/membership/execution-identities",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )
}
