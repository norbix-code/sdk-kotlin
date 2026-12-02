package ai.norbix.sdk.api

import ai.norbix.sdk.core.NativeSocialSignIn
import ai.norbix.sdk.core.NorbixError
import ai.norbix.sdk.core.NorbixNonce
import com.google.gson.Gson
import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress
import java.nio.charset.StandardCharsets
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertNull

/**
 * The native sign-in with a provider ID token
 * (`POST /v3/membership/auth/social/{provider}/id-token`) and the nonce
 * helper. Calls go to a throw-away local server.
 */
class SignInWithIdTokenTest {

    private class Recorder {
        var calls = 0
        var path: String? = null
        var method: String? = null
        var auth: String? = null
        var project: String? = null
        var env: String? = null
        var body: Map<*, *>? = null
    }

    private fun withServer(status: Int = 200, answer: String, block: (String, Recorder) -> Unit) {
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        val rec = Recorder()
        server.createContext("/") { ex ->
            rec.calls++
            rec.path = ex.requestURI.rawPath
            rec.method = ex.requestMethod
            rec.auth = ex.requestHeaders.getFirst("Authorization")
            rec.project = ex.requestHeaders.getFirst("norbix-project-id")
            rec.env = ex.requestHeaders.getFirst("norbix-env")
            val raw = ex.requestBody.readBytes().toString(StandardCharsets.UTF_8)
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

    private val germany = "pr_3vlTD52e9VK8lXzdv0SmWG"
    private val germanyHost = "https://pr-184336d00e2141c3be5138e8dcf52e81.api.norbix.ai"

    @Test
    fun postsTheIdTokenAndNonceWithNoCredentials() {
        withServer(answer = """{"bearerToken":"a.b.c","userId":"usr_1","displayName":"Ada"}""") { base, rec ->
            val api = NorbixApi(projectId = "pr_1", bearerToken = "old-jwt", baseUrl = base)
            val result = api.membership.signInWithIdToken("google", idToken = "eyJ.id.token", rawNonce = "raw-1")
            assertEquals("POST", rec.method)
            assertEquals("/v3/membership/auth/social/google/id-token", rec.path)
            assertEquals(mapOf("idToken" to "eyJ.id.token", "rawNonce" to "raw-1"), rec.body)
            assertEquals("pr_1", rec.project)
            assertNull(rec.auth, "the id-token sign-in sends no credentials")
            assertNull(rec.env)
            assertEquals("google", result.provider)
            assertEquals("a.b.c", result.bearerToken)
            assertEquals("usr_1", result.userId)
            assertEquals("Ada", result.answer["displayName"])
        }
    }

    @Test
    fun appleSendsTheNameAndAnEnv() {
        withServer(answer = """{"bearerToken":"t"}""") { base, rec ->
            NorbixApi(projectId = "pr_1", apiKey = "ak-1", baseUrl = base).membership.signInWithIdToken(
                "apple", idToken = "jwt", rawNonce = "n", givenName = " Ada ", familyName = "Lovelace", env = "TEST",
            )
            assertEquals("/v3/membership/auth/social/apple/id-token", rec.path)
            assertEquals(
                mapOf("idToken" to "jwt", "rawNonce" to "n", "givenName" to "Ada", "familyName" to "Lovelace"),
                rec.body,
            )
            assertEquals("TEST", rec.env)
            assertNull(rec.auth, "an API key is not sent either")
        }
    }

    @Test
    fun facebookOnAndroidSendsTheAccessToken() {
        withServer(answer = """{"bearerToken":"t"}""") { base, rec ->
            NorbixApi(projectId = "pr_1", baseUrl = base).membership.signInWithIdToken("facebook", accessToken = "EAAB")
            assertEquals("/v3/membership/auth/social/facebook/id-token", rec.path)
            assertEquals(mapOf("accessToken" to "EAAB"), rec.body)
        }
    }

    @Test
    fun noTokenOrABadProviderIsRefusedBeforeACall() {
        withServer(answer = "{}") { base, rec ->
            val m = NorbixApi(projectId = "pr_1", baseUrl = base).membership
            assertFailsWith<IllegalArgumentException> { m.signInWithIdToken("google") }
            assertFailsWith<IllegalArgumentException> { m.signInWithIdToken("google", idToken = " ") }
            assertFailsWith<IllegalArgumentException> { m.signInWithIdToken("../admin", idToken = "jwt") }
            assertEquals(0, rec.calls)
        }
    }

    @Test
    fun aRefusedTokenThrowsTheGatewayError() {
        val refusal = """{"responseStatus":{"errorCode":"CM-ERRORS-MEMBERSHIP-063","message":"The ID token is not valid.","meta":{"Reason":"audience"}}}"""
        withServer(status = 400, answer = refusal) { base, _ ->
            val error = assertFailsWith<NorbixError> {
                NorbixApi(projectId = "pr_1", baseUrl = base).membership.signInWithIdToken("google", idToken = "jwt")
            }
            assertEquals(400, error.status)
        }
    }

    @Test
    fun theClientFreeRequestMatchesWhatTheClientSends() {
        val req = NativeSocialSignIn.idTokenRequest(
            projectId = germany, provider = "apple", idToken = "jwt", rawNonce = "n", givenName = "Ada", env = "TEST",
        )
        assertEquals("$germanyHost/v3/membership/auth/social/apple/id-token", req.url)
        assertEquals(
            mapOf("Content-Type" to "application/json", "norbix-project-id" to germany, "norbix-env" to "TEST"),
            req.headers,
        )
        assertEquals("""{"idToken":"jwt","rawNonce":"n","givenName":"Ada"}""", req.jsonBody())
        assertFalse(req.toString().contains("jwt"))

        val prod = NativeSocialSignIn.idTokenRequest(germany, "facebook", accessToken = "EAAB", env = "PROD")
        assertEquals(mapOf("Content-Type" to "application/json", "norbix-project-id" to germany), prod.headers)
        assertFailsWith<IllegalArgumentException> { NativeSocialSignIn.idTokenRequest(germany, "google") }
    }

    @Test
    fun theNonceIsFreshAndItsHashIsSha256Hex() {
        val a = NorbixNonce.make()
        val b = NorbixNonce.make()
        assertEquals(43, a.raw.length)
        assertNotEquals(a.raw, b.raw)
        assertEquals(NorbixNonce.sha256Hex(a.raw), a.sha256)
        assertEquals(64, a.sha256.length)
        // NIST test vector: SHA-256("abc").
        assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad", NorbixNonce.sha256Hex("abc"))
        assertFalse(a.toString().contains(a.raw), "toString hides the raw nonce")
    }
}
