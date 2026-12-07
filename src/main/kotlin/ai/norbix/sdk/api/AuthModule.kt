package ai.norbix.sdk.api

import ai.norbix.sdk.core.Scope
import ai.norbix.sdk.core.Transport
import ai.norbix.sdk.core.withSignInCode

class AuthModule(private val transport: Transport) {
    fun authenticate(request: Map<String, Any?> = emptyMap()): Any? = transport.send(
        path = "/auth",
        method = "POST",
        request = request,
        scope = Scope.UNAUTHENTICATED,
    )

    /**
     * [authenticate] with the code of the second sign-in step: [signInCode]
     * is sent as `meta.signInCode`, beside any `meta` of [request]. For a
     * project that asks for an e-mailed code after the password: the first
     * call (no code) fails with [ai.norbix.sdk.core.NorbixSignInCodeError]
     * (`kind = CODE_NEEDED`); send the same user name and password again with
     * the code. A `null` or blank code sends [request] as it is.
     */
    fun authenticate(request: Map<String, Any?>, signInCode: String?): Any? =
        authenticate(withSignInCode(request, signInCode))
}
