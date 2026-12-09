package ai.norbix.sdk.api

import ai.norbix.sdk.core.Scope
import ai.norbix.sdk.core.Transport

/**
 * The Code module on the data plane: a project user calls a marketplace
 * function directly (gateway contract `Code.Marketplace.md` §8, §10.8) and —
 * Code workflows (`Code.Workflows.md` §7) — lists the runs that wait for them
 * and answers a waiting step, or opens / uses a one-click resume link.
 *
 * Beta: Workflows are in beta; bugs may occur.
 *
 * Request and response shapes: `InvokeMarketplaceFunction`,
 * `InvokeMarketplaceFunctionResponse`, `GetCodeWorkflowWaitingRuns`,
 * `ResumeCodeWorkflowRun`, `OpenCodeWorkflowResumeLink`,
 * `UseCodeWorkflowResumeLink`, `WorkflowRunsResponse`, `WorkflowRunResponse`,
 * `CodeWorkflowResumeLinkResponse` in `references/api.dtos.kt`.
 */
class CodeModule(private val transport: Transport) {
    /**
     * `POST /{version}/code/marketplace/functions/{FunctionViewId}/invoke` —
     * call an installed marketplace function by its id and get its answer in
     * the same request: `functionViewId` (path, `func_…`), `payload` (body —
     * the function's inputs, e.g. `mapOf("text" to "house", "target" to "lt")`
     * for Google Translate). Answer: `isSuccess`, `output`, `vendorRequestId`.
     * The signed-in user needs `marketplace:execute` on the function or its
     * connection (e.g. the connection's "Functions only" package). Over a
     * per-user limit it throws [ai.norbix.sdk.core.NorbixError] with `status`
     * 429, `code` `CM-ERRORS-MARKETPLACE-055` and `retryAfterSeconds`.
     */
    fun invokeMarketplaceFunction(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/code/marketplace/functions/{FunctionViewId}/invoke",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    /**
     * Beta: `GET /{version}/code/workflows/runs` — runs across workflows
     * (waiting by default): `status?`, `waitingKind?`, `assignee?` (`me` or
     * `usr_…`), `workflowId?`, `key?`, `pageSize?`, `startingAfter?`,
     * `endingBefore?` (query).
     */
    fun getCodeWorkflowWaitingRuns(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/code/workflows/runs",
        method = "GET",
        request = request,
        scope = Scope.PROJECT,
    )

    /**
     * Beta: `POST /{version}/code/workflows/runs/{RunId}/resume` — answer a
     * waiting step: `runId` (path), `stepId?`, `decision?` (`approved` |
     * `rejected`), `payload?` (body).
     */
    fun resumeCodeWorkflowRun(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/code/workflows/runs/{RunId}/resume",
        method = "POST",
        request = request,
        scope = Scope.PROJECT,
    )

    /**
     * Beta: `GET /{version}/code/workflows/resume/{Token}` — what a one-click
     * resume link will do; nothing changes: `token` (path). The signed token is
     * the key, so no sign-in is needed: auth is sent only when the client has
     * one ([Scope.OPTIONAL]).
     */
    fun openCodeWorkflowResumeLink(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/code/workflows/resume/{Token}",
        method = "GET",
        request = request,
        scope = Scope.OPTIONAL,
    )

    /**
     * Beta: `POST /{version}/code/workflows/resume/{Token}` — answer a waiting
     * step with a one-click resume link: `token` (path). No sign-in needed; the
     * run goes on as the workflow's execution identity. Auth is sent only when
     * the client has one ([Scope.OPTIONAL]).
     */
    fun useCodeWorkflowResumeLink(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/{version}/code/workflows/resume/{Token}",
        method = "POST",
        request = request,
        scope = Scope.OPTIONAL,
    )
}
