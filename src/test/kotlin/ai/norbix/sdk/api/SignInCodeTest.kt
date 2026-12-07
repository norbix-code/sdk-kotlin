package ai.norbix.sdk.api

import ai.norbix.sdk.core.LoginCredentials
import ai.norbix.sdk.core.NorbixError
import ai.norbix.sdk.core.NorbixSignInCodeError
import ai.norbix.sdk.core.SIGN_IN_CODE_CANNOT_SEND_ERROR_CODE
import ai.norbix.sdk.core.SIGN_IN_CODE_LOCKED_ERROR_CODE
import ai.norbix.sdk.core.SIGN_IN_CODE_NEEDED_ERROR_CODE
import ai.norbix.sdk.core.SIGN_IN_CODE_TOO_MANY_ERROR_CODE
import ai.norbix.sdk.core.SIGN_IN_CODE_WRONG_ERROR_CODE
import ai.norbix.sdk.core.SignInCodeKind
import ai.norbix.sdk.core.isSignInCodeError
import ai.norbix.sdk.core.withSignInCode
import ai.norbix.sdk.hub.NorbixHub
import com.google.gson.Gson
import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress
import java.nio.charset.StandardCharsets
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue

/**
 * The sign-in code after the password (gateway 912e68b30, project setting
 * `RequireSignInEmailCode`): `api.login` and `api.auth.authenticate` send the
 * code as `meta.signInCode`, and the gateway's 401 answers 055-059 are raised
 * as [NorbixSignInCodeError]. Checked against a throw-away local server,
 * never a real gateway.
 */
class SignInCodeTest {

    private class Recorder {
        var calls = 0
        var path: String? = null
        var hasAuth = false
        var raw: String? = null
        var body: Map<*, *>? = null
    }

    private fun withServer(status: Int, answer: String, block: (String, Recorder) -> Unit) {
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        val rec = Recorder()
        server.createContext("/") { ex ->
            rec.calls++
            rec.path = ex.requestURI.rawPath
            rec.hasAuth = ex.requestHeaders.containsKey("Authorization")
            val raw = ex.requestBody.readBytes().toString(StandardCharsets.UTF_8)
            rec.raw = raw
            rec.body = if (raw.isBlank()) null else Gson().fromJson(raw, Map::class.java)
            val bytes = answer.toByteArray()
            ex.responseHeaders.add("Content-Type", "application/json")
            ex.sendResponseHeaders(status, bytes.size.toLong())
            ex.responseBody.use { it.write(bytes) }
        }
        server.start()
        try {
            block("http://127.0.0.1:${server.address.port}", rec)
        } finally {
            server.stop(0)
        }
    }

    private fun client(base: String): NorbixApi =
        NorbixApi(projectId = "proj", baseUrl = base).also {
            it.transport.config.apiKey = null
            it.transport.config.bearerToken = null
        }

    /** The gateway's own answer, byte for byte. */
    private val codeNeeded = """{"responseStatus":{"errorCode":"CM-ERRORS-MEMBERSHIP-USERS-055",""" +
        """"message":"A sign-in code was sent to to•••@bookclub.example. Enter it to finish signing in.",""" +
        """"stackTrace":"\n","meta":{"method":"EmailCode","sentTo":"to•••@bookclub.example"}}}"""

    private fun refusal(code: String, message: String = "No.") =
        """{"responseStatus":{"errorCode":"$code","message":"$message","stackTrace":"\n"}}"""

    private val tom = LoginCredentials("tom.baker@bookclub.example", "secret1")

    @Test
    fun aRightPasswordWithoutACodeIsCodeNeededWithTheMaskedAddress() = withServer(401, codeNeeded) { base, rec ->
        val api = client(base)
        val error = assertFailsWith<NorbixSignInCodeError> { api.login(tom) }

        assertEquals(SignInCodeKind.CODE_NEEDED, error.kind)
        assertEquals("EmailCode", error.method)
        assertEquals("to•••@bookclub.example", error.sentTo)
        assertEquals("CM-ERRORS-MEMBERSHIP-USERS-055", error.code)
        assertEquals(SIGN_IN_CODE_NEEDED_ERROR_CODE, error.errorCode)
        assertEquals(401, error.status)
        assertEquals(401, error.httpStatus)
        assertEquals(
            "A sign-in code was sent to to•••@bookclub.example. Enter it to finish signing in.",
            error.message,
        )
        assertTrue(isSignInCodeError(error))
        // Nobody is signed in, and the call went out once: a second request
        // would send a second code.
        assertNull(api.transport.config.bearerToken)
        assertEquals(1, rec.calls)
        assertEquals("/auth", rec.path)
        assertFalse(rec.hasAuth)
    }

    @Test
    fun itIsStillANorbixErrorSoOlderCatchBlocksKeepWorking() = withServer(401, codeNeeded) { base, _ ->
        val error = assertFailsWith<NorbixError> { client(base).login(tom) }
        assertIs<NorbixSignInCodeError>(error)
        @Suppress("UNCHECKED_CAST")
        val status = error.details["responseStatus"] as Map<String, Any?>
        assertEquals(mapOf("method" to "EmailCode", "sentTo" to "to•••@bookclub.example"), status["meta"])
    }

    @Test
    fun theOtherFourAnswersCarryTheirKind() {
        val kinds = mapOf(
            SIGN_IN_CODE_WRONG_ERROR_CODE to SignInCodeKind.WRONG_CODE,
            SIGN_IN_CODE_LOCKED_ERROR_CODE to SignInCodeKind.LOCKED,
            SIGN_IN_CODE_TOO_MANY_ERROR_CODE to SignInCodeKind.TOO_MANY_CODES,
            SIGN_IN_CODE_CANNOT_SEND_ERROR_CODE to SignInCodeKind.CANNOT_SEND,
        )
        for ((code, kind) in kinds) {
            withServer(401, refusal(code)) { base, rec ->
                val error = assertFailsWith<NorbixSignInCodeError> {
                    client(base).login(tom.copy(signInCode = "000000"))
                }
                assertEquals(kind, error.kind)
                assertEquals(code, error.code)
                assertEquals(401, error.status)
                assertNull(error.method)
                assertNull(error.sentTo)
                assertEquals(1, rec.calls)
            }
        }
    }

    @Test
    fun theFiveCodesAreTheGatewayCodes() {
        assertEquals("CM-ERRORS-MEMBERSHIP-USERS-055", SIGN_IN_CODE_NEEDED_ERROR_CODE)
        assertEquals("CM-ERRORS-MEMBERSHIP-USERS-056", SIGN_IN_CODE_WRONG_ERROR_CODE)
        assertEquals("CM-ERRORS-MEMBERSHIP-USERS-057", SIGN_IN_CODE_LOCKED_ERROR_CODE)
        assertEquals("CM-ERRORS-MEMBERSHIP-USERS-058", SIGN_IN_CODE_TOO_MANY_ERROR_CODE)
        assertEquals("CM-ERRORS-MEMBERSHIP-USERS-059", SIGN_IN_CODE_CANNOT_SEND_ERROR_CODE)
        assertEquals(SignInCodeKind.LOCKED, SignInCodeKind.of(SIGN_IN_CODE_LOCKED_ERROR_CODE))
        assertNull(SignInCodeKind.of("CM-ERRORS-MEMBERSHIP-USERS-052"))
        assertNull(SignInCodeKind.of(null))
    }

    @Test
    fun aWrongPasswordStaysThePlainError() =
        withServer(401, refusal("CM-ERRORS-MEMBERSHIP-USERS-011", "Invalid user name or password.")) { base, rec ->
            val error = assertFailsWith<NorbixError> { client(base).login(tom) }
            assertFalse(error is NorbixSignInCodeError)
            assertFalse(isSignInCodeError(error))
            assertEquals("CM-ERRORS-MEMBERSHIP-USERS-011", error.code)
            assertEquals(401, error.status)
            assertEquals(1, rec.calls)
        }

    @Test
    fun theCodeOnAnotherStatusIsNotTheSignInStep() {
        val error = NorbixError.fromBody(
            400,
            mapOf("responseStatus" to mapOf("errorCode" to SIGN_IN_CODE_NEEDED_ERROR_CODE, "message" to "x")),
        )
        assertFalse(isSignInCodeError(error))
        assertFalse(isSignInCodeError(null))
        assertFalse(isSignInCodeError(IllegalStateException(SIGN_IN_CODE_NEEDED_ERROR_CODE)))
    }

    @Test
    fun theCodeIsReadFromTheErrorListToo() {
        val error = NorbixError.fromBody(
            401,
            mapOf(
                "responseStatus" to mapOf(
                    "errorCode" to "Unauthorized",
                    "message" to "x",
                    "errors" to listOf(
                        mapOf(
                            "errorCode" to SIGN_IN_CODE_NEEDED_ERROR_CODE,
                            "message" to "A sign-in code was sent.",
                            "context" to mapOf("method" to "EmailCode", "sentTo" to "an•••@bookclub.example"),
                        ),
                    ),
                ),
            ),
        )
        assertIs<NorbixSignInCodeError>(error)
        assertEquals(SignInCodeKind.CODE_NEEDED, error.kind)
        assertEquals("EmailCode", error.method)
        assertEquals("an•••@bookclub.example", error.sentTo)
    }

    @Test
    fun loginWithTheCodeSendsItInMeta() =
        withServer(200, """{"bearerToken":"jwt-1","userId":"usr_1"}""") { base, rec ->
            val api = client(base)
            val answer = api.login(tom.copy(signInCode = "123456"))

            assertEquals("jwt-1", answer["bearerToken"])
            assertEquals("jwt-1", api.transport.config.bearerToken)
            assertEquals(1, rec.calls)
            assertEquals(
                mapOf(
                    "userName" to "tom.baker@bookclub.example",
                    "password" to "secret1",
                    "provider" to "credentials",
                    "rememberMe" to false,
                    "meta" to mapOf("signInCode" to "123456"),
                ),
                rec.body,
            )
        }

    @Test
    fun loginWithoutACodeSendsTheSameBodyAsBefore() = withServer(200, """{"bearerToken":"jwt-1"}""") { base, rec ->
        val expected = """{"userName":"tom.baker@bookclub.example","password":"secret1",""" +
            """"provider":"credentials","rememberMe":false}"""

        client(base).login(tom)
        assertEquals(expected, rec.raw)

        // A blank code is no code.
        client(base).login(tom.copy(signInCode = " "))
        assertEquals(expected, rec.raw)
        assertEquals(2, rec.calls)
    }

    @Test
    fun authenticateWithTheCodeKeepsTheCallersOwnMeta() = withServer(200, """{"bearerToken":"jwt-1"}""") { base, rec ->
        val request = mapOf(
            "provider" to "credentials",
            "userName" to "anna@bookclub.example",
            "password" to "secret1",
            "meta" to mapOf("device" to "pixel"),
        )
        client(base).auth.authenticate(request, signInCode = "123456")

        assertEquals("/auth", rec.path)
        assertEquals(mapOf("device" to "pixel", "signInCode" to "123456"), rec.body?.get("meta"))
        assertEquals("anna@bookclub.example", rec.body?.get("userName"))
        // The caller's own map is not changed.
        assertEquals(mapOf("device" to "pixel"), request["meta"])
    }

    @Test
    fun authenticateWithoutACodeSendsTheRequestAsItIs() = withServer(401, codeNeeded) { base, rec ->
        val request = mapOf("provider" to "credentials", "userName" to "anna@bookclub.example", "password" to "secret1")

        val error = assertFailsWith<NorbixSignInCodeError> { client(base).auth.authenticate(request, signInCode = null) }
        assertEquals(SignInCodeKind.CODE_NEEDED, error.kind)
        assertEquals(
            """{"provider":"credentials","userName":"anna@bookclub.example","password":"secret1"}""",
            rec.raw,
        )
        assertEquals(1, rec.calls)

        assertSame(request, withSignInCode(request, null))
        assertSame(request, withSignInCode(request, ""))
    }

    @Test
    fun theHubAccountLoginSendsNoCode() = withServer(200, """{"bearerToken":"jwt-1"}""") { base, rec ->
        val hub = NorbixHub(projectId = "proj", baseUrl = base)
        hub.login(tom.copy(signInCode = "123456"))
        assertEquals(
            """{"userName":"tom.baker@bookclub.example","password":"secret1","provider":"credentials"}""",
            rec.raw,
        )
    }
}
