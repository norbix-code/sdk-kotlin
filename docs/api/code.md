# API · Code

A marketplace function called directly by a signed-in project user, and the end-user side of workflows. Workflows
are in beta; bugs may occur.

| Method | Verb | Path | Scope |
| --- | --- | --- | --- |
| `invokeMarketplaceFunction` | `POST` | `/{version}/code/marketplace/functions/{FunctionViewId}/invoke` | `project` |
| `getCodeWorkflowWaitingRuns` | `GET` | `/{version}/code/workflows/runs` | `project` |
| `resumeCodeWorkflowRun` | `POST` | `/{version}/code/workflows/runs/{RunId}/resume` | `project` |
| `openCodeWorkflowResumeLink` | `GET` | `/{version}/code/workflows/resume/{Token}` | `optional` |
| `useCodeWorkflowResumeLink` | `POST` | `/{version}/code/workflows/resume/{Token}` | `optional` |

## A marketplace function, called directly

`invokeMarketplaceFunction` calls an installed marketplace function by its `func_…` id and answers in the same
request: `isSuccess`, `output` (the function's own answer), `vendorRequestId`. The signed-in user needs
`marketplace:execute` on the function or its connection (for example the connection's "Functions only" package,
given to the role users register with).

```kotlin
try {
    val answer = api.code.invokeMarketplaceFunction(
        mapOf("functionViewId" to "func_…", "payload" to mapOf("text" to "house", "target" to "lt")),
    ) as Map<*, *>
    val output = answer["output"] as Map<*, *>   // translatedText = "namas", detectedSourceLanguage = "en"
} catch (e: NorbixError) {
    if (e.code == "CM-ERRORS-MARKETPLACE-055") {
        // this user's limit (HTTP 429): e.retryAfterSeconds says when to try again
    }
}
```

Other answers an app tells apart by `e.code`: no session → HTTP 401; the user's roles do not allow the function →
403 `CM-ERRORS-MEMBERSHIP-039`; Google Translate failed → 502 `CM-ERRORS-MARKETPLACE-056` (the reason word is in
`e.errors.first().context["Reason"]`: `keyRefused`, `quota`, `unavailable`, `error`); a bad input → 400
`CM-ERRORS-MARKETPLACE-057`.

## Workflows (beta)

A project user lists the runs that wait for them and answers a waiting step.
`getCodeWorkflowWaitingRuns` takes `status?` (`waiting` by default),
`waitingKind?` (`approval` | `event` | `delay`), `assignee?` (`me` or `usr_…`),
`workflowId?`, `key?` and `pageSize` / `startingAfter` / `endingBefore`.
`resumeCodeWorkflowRun` takes `runId` (path), `stepId?`, `decision?`
(`approved` | `rejected`) and `payload?`.

The two `resume/{Token}` routes are the one-click links of a waiting step: the
signed `token` is the key, so no sign-in is needed (scope `optional`). GET shows
what the link will do; POST answers the step.

```kotlin
val waiting = api.code.getCodeWorkflowWaitingRuns(mapOf("assignee" to "me"))
api.code.resumeCodeWorkflowRun(mapOf("runId" to "wfr_…", "decision" to "approved"))
val link = api.code.openCodeWorkflowResumeLink(mapOf("token" to token))
api.code.useCodeWorkflowResumeLink(mapOf("token" to token))
```
