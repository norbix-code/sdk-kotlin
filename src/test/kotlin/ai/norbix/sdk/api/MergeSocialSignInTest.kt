package ai.norbix.sdk.api

import ai.norbix.sdk.core.NativeSocialSignIn
import ai.norbix.sdk.core.NorbixError
import ai.norbix.sdk.core.SOCIAL_MERGE_REQUIRED_ERROR_CODE
import ai.norbix.sdk.core.SOCIAL_MERGE_WRONG_PASSWORD_ERROR_CODE
import ai.norbix.sdk.core.SocialMergeRequired
import ai.norbix.sdk.core.SocialSignInResult
import ai.norbix.sdk.core.SocialSignInReturn
import ai.norbix.sdk.core.readSocialMergeRequired
import ai.norbix.sdk.core.socialMergeAttemptsLeft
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
import kotlin.test.assertTrue

/**
 * The merge step of a social sign-in (gateway feat/social-merge-step): a
 * trusted provider proves the e-mail of a password account that never
 * verified it → `merge_required` with a ticket → one password step →
 * `POST /v3/membership/auth/social/{provider}/merge`. Calls go to a
 * throw-away local server.
 */
class MergeSocialSignInTest {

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
    private val ticket = "T".repeat(43)
    private val verifier = "v".repeat(43)
    private val signedIn = """{"bearerToken":"a.b.c","userId":"usr_social_1","displayName":"Owner Person","expiresAt":"2026-12-31T10:00:00Z","meta":{"credentialVersion":"v1"}}"""

    /** The 409 answer of a native sign-in whose e-mail belongs to an unproven password account — the gateway's shape. */
    private val mergeRequired = """{"responseStatus":{"isSuccess":false,"errors":[{"message":"This e-mail already has an account that signed up with a password and has not verified the e-mail. Enter that account's password to connect google to it.","errorCode":"CM-ERRORS-MEMBERSHIP-068","context":{"Reason":"merge_required","NextStep":"Ask the person for the password of the existing account (o***@example.com), then call POST …/merge.","Provider":"google","Email":"o***@example.com","Ticket":"$ticket"}}]}}"""

    /** The merge route's 401 for a wrong password. */
    private val wrongPassword = """{"responseStatus":{"isSuccess":false,"errors":[{"message":"The password is wrong. 4 tries left.","errorCode":"CM-ERRORS-MEMBERSHIP-069","context":{"Reason":"wrong_password","NextStep":"Ask for the password again.","AttemptsLeft":"4"}}]}}"""

    // ── the call ────────────────────────────────────────────────────────────

    @Test
    fun postsTheTicketPasswordAndVerifierWithNoCredentials() {
        withServer(answer = signedIn) { base, rec ->
            val api = NorbixApi(projectId = "pr_1", bearerToken = "old-jwt", baseUrl = base)
            val result = api.membership.mergeSocialSignIn("google", ticket, "pw-1", codeVerifier = verifier)
            assertEquals("POST", rec.method)
            assertEquals("/v3/membership/auth/social/google/merge", rec.path)
            assertEquals(mapOf("ticket" to ticket, "password" to "pw-1", "codeVerifier" to verifier), rec.body)
            assertEquals("pr_1", rec.project)
            assertNull(rec.auth, "the merge sends no credentials")
            assertNull(rec.env)
            assertEquals("google", result.provider)
            assertEquals("a.b.c", result.bearerToken)
            assertEquals("usr_social_1", result.userId)
            assertEquals("Owner Person", result.answer["displayName"])
            assertFalse(result.toString().contains("a.b.c"))
        }
    }

    @Test
    fun afterAnIdTokenSignInTheVerifierIsLeftOutAndTheEnvTravels() {
        withServer(answer = """{"bearerToken":"t"}""") { base, rec ->
            NorbixApi(projectId = "pr_1", apiKey = "ak-1", baseUrl = base).membership
                .mergeSocialSignIn("apple", ticket, "pw", env = "TEST")
            assertEquals("/v3/membership/auth/social/apple/merge", rec.path)
            assertEquals(mapOf("ticket" to ticket, "password" to "pw"), rec.body)
            assertEquals("TEST", rec.env)
            assertNull(rec.auth, "an API key is not sent either")
        }
    }

    @Test
    fun blankValuesOrABadProviderAreRefusedBeforeACall() {
        withServer(answer = "{}") { base, rec ->
            val m = NorbixApi(projectId = "pr_1", baseUrl = base).membership
            assertFailsWith<IllegalArgumentException> { m.mergeSocialSignIn("google", " ", "pw") }
            assertFailsWith<IllegalArgumentException> { m.mergeSocialSignIn("google", ticket, "") }
            assertFailsWith<IllegalArgumentException> { m.mergeSocialSignIn("../admin", ticket, "pw") }
            assertEquals(0, rec.calls)
        }
    }

    @Test
    fun aWrongPasswordThrowsTheGatewayErrorWithTheTriesLeft() {
        withServer(status = 401, answer = wrongPassword) { base, rec ->
            val error = assertFailsWith<NorbixError> {
                NorbixApi(projectId = "pr_1", baseUrl = base).membership.mergeSocialSignIn("google", ticket, "wrong", verifier)
            }
            assertEquals(1, rec.calls, "one try, no retry")
            assertEquals(401, error.status)
            assertEquals(SOCIAL_MERGE_WRONG_PASSWORD_ERROR_CODE, error.code)
            assertEquals("wrong_password", error.errors[0].context["Reason"])
            assertEquals(4, socialMergeAttemptsLeft(error))
            assertNull(readSocialMergeRequired(error), "a wrong password is not a merge_required answer")
        }
    }

    @Test
    fun aSpentTicketThrowsTheGatewayError() {
        val refusal = """{"responseStatus":{"errors":[{"errorCode":"CM-ERRORS-MEMBERSHIP-070","message":"The ticket is not valid.","context":{"Reason":"ticket_invalid","NextStep":"Start the sign-in again."}}]}}"""
        withServer(status = 400, answer = refusal) { base, _ ->
            val error = assertFailsWith<NorbixError> {
                NorbixApi(projectId = "pr_1", baseUrl = base).membership.mergeSocialSignIn("google", ticket, "pw", verifier)
            }
            assertEquals(400, error.status)
            assertEquals("CM-ERRORS-MEMBERSHIP-070", error.code)
            assertNull(socialMergeAttemptsLeft(error))
        }
    }

    // ── the merge_required answer of the id-token sign-in / the exchange ───

    @Test
    fun theIdTokenSignInAnswersMergeRequiredAsAReadableError() {
        withServer(status = 409, answer = mergeRequired) { base, _ ->
            val error = assertFailsWith<NorbixError> {
                NorbixApi(projectId = "pr_1", baseUrl = base).membership.signInWithIdToken("google", idToken = "jwt")
            }
            assertEquals(409, error.status)
            assertEquals(SOCIAL_MERGE_REQUIRED_ERROR_CODE, error.code)
            val merge = readSocialMergeRequired(error)
            assertEquals(
                SocialMergeRequired(
                    provider = "google",
                    ticket = ticket,
                    email = "o***@example.com",
                    message = "This e-mail already has an account that signed up with a password and has not verified the e-mail. Enter that account's password to connect google to it.",
                    nextStep = "Ask the person for the password of the existing account (o***@example.com), then call POST …/merge.",
                ),
                merge,
            )
            assertFalse(merge.toString().contains(ticket), "toString hides the ticket")
        }
    }

    @Test
    fun readSocialMergeRequiredIsNullForAnythingElse() {
        assertNull(readSocialMergeRequired(null))
        assertNull(readSocialMergeRequired(IllegalStateException("x")))
        assertNull(readSocialMergeRequired(NorbixError(code = "CM-ERRORS-MEMBERSHIP-054", status = 400, message = "email_in_use")))
        // The code alone, with no ticket, is not enough to go on.
        val noTicket = NorbixError.fromBody(
            409,
            mapOf("responseStatus" to mapOf("errors" to listOf(mapOf("errorCode" to SOCIAL_MERGE_REQUIRED_ERROR_CODE, "message" to "m")))),
        )
        assertNull(readSocialMergeRequired(noTicket))
        assertNull(socialMergeAttemptsLeft(noTicket))
    }

    @Test
    fun readSocialMergeRequiredFindsTheErrorAmongOthersAndIgnoresTheKeyCasing() {
        val body = mapOf(
            "responseStatus" to mapOf(
                "errors" to listOf(
                    mapOf("errorCode" to "CM-ERRORS-OTHER-001", "message" to "first"),
                    mapOf(
                        "errorCode" to SOCIAL_MERGE_REQUIRED_ERROR_CODE,
                        "message" to "merge",
                        "context" to mapOf("reason" to "merge_required", "provider" to "github", "ticket" to "tk", "email" to "a***@b.c"),
                    ),
                ),
            ),
        )
        val merge = readSocialMergeRequired(NorbixError.fromBody(409, body))
        assertEquals(SocialMergeRequired("github", "tk", "a***@b.c", "merge", null), merge)
        val attempts = NorbixError.fromBody(
            401,
            mapOf("responseStatus" to mapOf("errors" to listOf(mapOf("errorCode" to SOCIAL_MERGE_WRONG_PASSWORD_ERROR_CODE, "context" to mapOf("AttemptsLeft" to 0.0))))),
        )
        assertEquals(0, socialMergeAttemptsLeft(attempts), "a number read by Gson as a double is still a count")
    }

    // ── the return ──────────────────────────────────────────────────────────

    @Test
    fun parseReadsTheMergeRequiredReturn() {
        val back = SocialSignInReturn.parse("com.example.app://auth/callback?error=merge_required&provider=google&ticket=$ticket&email=o%2A%2A%2A%40example.com")
        assertEquals(
            SocialSignInReturn(error = "merge_required", provider = "google", ticket = ticket, email = "o***@example.com"),
            back,
        )
        assertTrue(back.isMergeRequired)
        assertNull(back.code)
        assertFalse(SocialSignInReturn.parse("myapp://cb?error=merge_required&provider=google").isMergeRequired, "no ticket: a plain error")
        assertFalse(SocialSignInReturn.parse("myapp://cb?error=email_in_use&ticket=x").isMergeRequired)
        assertFalse(SocialSignInReturn.parse("myapp://cb?code=c&provider=google").isMergeRequired)
    }

    @Test
    fun completeHandsTheMergeBackWithTheVerifierAndNoCall() {
        withServer(answer = "{}") { base, rec ->
            val m = NorbixApi(projectId = "pr_1", baseUrl = base).membership
            val start = m.beginNativeSocialSignIn("google", "com.example.app://auth/callback", env = "TEST")
            val result = m.completeNativeSocialSignIn(
                "com.example.app://auth/callback?error=merge_required&provider=google&ticket=$ticket&email=o%2A%2A%2A%40example.com",
                start,
            )
            assertEquals(SocialSignInResult.MergeRequired("google", ticket, "o***@example.com", start.codeVerifier, env = "TEST"), result)
            assertEquals(0, rec.calls)
            assertFalse(result.toString().contains(ticket), "toString hides the ticket")
            assertFalse(result.toString().contains(start.codeVerifier), "toString hides the verifier")

            // The return names no provider: the one given is used; none anywhere → a plain Failed.
            assertEquals(
                SocialSignInResult.MergeRequired("apple", ticket, null, verifier),
                m.completeNativeSocialSignIn("myapp://cb?error=merge_required&ticket=$ticket", verifier, provider = "apple"),
            )
            assertEquals(
                SocialSignInResult.Failed("merge_required"),
                m.completeNativeSocialSignIn("myapp://cb?error=merge_required&ticket=$ticket", verifier),
            )
            assertEquals(
                SocialSignInResult.Failed("merge_required"),
                m.completeNativeSocialSignIn("myapp://cb?error=merge_required&provider=google", verifier),
            )
            assertFailsWith<IllegalArgumentException> {
                m.completeNativeSocialSignIn("myapp://cb?error=merge_required&provider=..%2Fadmin&ticket=$ticket", verifier)
            }
            assertEquals(0, rec.calls)
        }
    }

    @Test
    fun theMergeOfACompleteAnswerSendsItsProviderTicketAndVerifier() {
        withServer(answer = signedIn) { base, rec ->
            val m = NorbixApi(projectId = "pr_1", baseUrl = base).membership
            val start = m.beginNativeSocialSignIn("github", "com.example.app://auth/callback", env = "TEST")
            val merge = m.completeNativeSocialSignIn("myapp://cb?error=merge_required&provider=github&ticket=$ticket", start)
            assertIs<SocialSignInResult.MergeRequired>(merge)
            assertEquals("TEST", merge.env)
            val result = m.mergeSocialSignIn(merge, "pw-2")
            assertEquals("/v3/membership/auth/social/github/merge", rec.path)
            assertEquals(mapOf("ticket" to ticket, "password" to "pw-2", "codeVerifier" to start.codeVerifier), rec.body)
            assertEquals("TEST", rec.env, "the ticket is bound to the start's env: the merge goes there too")
            assertNull(rec.auth)
            assertEquals("github", result.provider)
            assertEquals("usr_social_1", result.userId)

            m.mergeSocialSignIn(merge, "pw-2", env = "PROD")
            assertNull(rec.env, "an env given to the overload wins")
        }
    }

    // ── no client (optional: the app sends the merge itself) ───────────────

    @Test
    fun theClientFreeRequestMatchesWhatTheClientSends() {
        val req = NativeSocialSignIn.mergeRequest(
            projectId = germany, provider = "google", ticket = ticket, password = "pw", codeVerifier = verifier, env = "TEST",
        )
        assertEquals("$germanyHost/v3/membership/auth/social/google/merge", req.url)
        assertEquals(
            mapOf("Content-Type" to "application/json", "norbix-project-id" to germany, "norbix-env" to "TEST"),
            req.headers,
        )
        assertEquals("""{"ticket":"$ticket","password":"pw","codeVerifier":"$verifier"}""", req.jsonBody())
        assertFalse(req.toString().contains("pw"), "toString hides the body")
        assertFalse(req.toString().contains(ticket))

        val native = NativeSocialSignIn.mergeRequest(germany, "facebook", ticket, "pw", env = "PROD")
        assertEquals(mapOf("Content-Type" to "application/json", "norbix-project-id" to germany), native.headers)
        assertEquals("""{"ticket":"$ticket","password":"pw"}""", native.jsonBody())
        assertFailsWith<IllegalArgumentException> { NativeSocialSignIn.mergeRequest(germany, "google", "", "pw") }
        assertFailsWith<IllegalArgumentException> { NativeSocialSignIn.mergeRequest(germany, "google", ticket, "") }
        assertFailsWith<IllegalArgumentException> { NativeSocialSignIn.mergeRequest(germany, "a/b", ticket, "pw") }
    }
}
