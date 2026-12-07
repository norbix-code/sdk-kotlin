package ai.norbix.sdk.core

/**
 * Credentials passed to `NorbixApi.login(...)` / `NorbixHub.login(...)`.
 *
 * [rememberMe] is "Remember me": `true` keeps the session for a sliding
 * 30 days, `false` (the default) for a sliding 12 hours. Never more than
 * 90 days from sign-in. Sent by `NorbixApi.login` (project users) only.
 *
 * [signInCode] is the 6-digit code of the second sign-in step, for a project
 * that asks for an e-mailed code after the password. The first call (no code)
 * fails with [NorbixSignInCodeError] ([SignInCodeKind.CODE_NEEDED]); send the
 * same user name and password again with the code. Sent as `meta.signInCode`
 * by `NorbixApi.login` (project users) only.
 */
data class LoginCredentials(
    val userName: String,
    val password: String,
    val provider: String = "credentials",
    val rememberMe: Boolean = false,
    val signInCode: String? = null,
)

/**
 * A sign-in request with the code of the second sign-in step in
 * `meta.signInCode`, beside whatever `meta` the request already has. No code
 * (`null` or blank): [request] itself, untouched.
 */
fun withSignInCode(request: Map<String, Any?>, signInCode: String?): Map<String, Any?> {
    if (signInCode.isNullOrBlank()) return request
    val meta = linkedMapOf<String, Any?>()
    (request["meta"] as? Map<*, *>)?.forEach { (k, v) -> meta[k.toString()] = v }
    meta["signInCode"] = signInCode
    return request + ("meta" to meta)
}
