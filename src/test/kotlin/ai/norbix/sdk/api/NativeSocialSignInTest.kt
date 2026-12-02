package ai.norbix.sdk.api

import ai.norbix.sdk.core.NativeSocialSignIn
import ai.norbix.sdk.core.NativeSocialSignInStart
import ai.norbix.sdk.core.NorbixError
import ai.norbix.sdk.core.Pkce
import ai.norbix.sdk.core.SocialSignInResult
import ai.norbix.sdk.core.SocialSignInReturn
import com.google.gson.Gson
import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress
import java.net.URI
import java.net.URLDecoder
import java.nio.charset.StandardCharsets
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * The native social sign-in pair (support case sup_5mQE, spec §7): begin →
 * start URL on the project host + verifier, complete → exchange / link code /
 * error. Calls go to a throw-away local server; the start is never opened.
 */
class NativeSocialSignInTest {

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
    private val app = "com.example.app://auth/callback"

    private fun queryOf(url: String): Map<String, String> = URI(url).rawQuery.split("&").associate {
        val (k, v) = it.split("=", limit = 2)
        k to URLDecoder.decode(v, StandardCharsets.UTF_8)
    }

    // ── begin ───────────────────────────────────────────────────────────────

    @Test
    fun beginBuildsTheStartOnTheProjectHostWithReturnUrlAndChallenge() {
        val api = NorbixApi(projectId = germany, region = "nb-eu-germany")
        val start = api.membership.beginNativeSocialSignIn("google", returnUrl = app)

        assertTrue(start.url.startsWith("$germanyHost/v3/membership/auth/social/google?"), start.url)
        val q = queryOf(start.url)
        assertEquals(setOf("projectId", "returnUrl", "codeChallenge"), q.keys)
        assertEquals(germany, q["projectId"])
        assertEquals(app, q["returnUrl"])
        assertFalse(start.url.contains("mode="), "OAuth modes are gone")
        assertEquals(Pkce.challengeOf(start.codeVerifier), q["codeChallenge"])
        assertEquals(43, start.codeVerifier.length)
        assertEquals("google", start.provider)
        assertNull(start.env)
        assertFalse(start.url.contains(start.codeVerifier), "the verifier never travels in the URL")
        assertFalse(start.toString().contains(start.codeVerifier), "toString hides the verifier")
    }

    @Test
    fun beginPutsANonProdEnvInTheQueryAndKeepsItForTheExchange() {
        val api = NorbixApi(projectId = germany)
        val start = api.membership.beginNativeSocialSignIn("apple", returnUrl = app, env = "TEST")
        assertEquals("TEST", queryOf(start.url)["env"])
        assertEquals("TEST", start.env)

        val prod = NorbixApi(projectId = germany, env = "TEST").membership
            .beginNativeSocialSignIn("apple", returnUrl = app, env = "PROD")
        assertNull(queryOf(prod.url)["env"], "PROD is the default and is left out")
    }

    @Test
    fun beginMakesAFreshVerifierEachTime() {
        val m = NorbixApi(projectId = germany).membership
        val a = m.beginNativeSocialSignIn("google", app)
        val b = m.beginNativeSocialSignIn("google", app)
        kotlin.test.assertNotEquals(a.codeVerifier, b.codeVerifier)
    }

    @Test
    fun beginRefusesABlankProviderOrReturnUrl() {
        val m = NorbixApi(projectId = germany).membership
        assertFailsWith<IllegalArgumentException> { m.beginNativeSocialSignIn("", app) }
        assertFailsWith<IllegalArgumentException> { m.beginNativeSocialSignIn("google", " ") }
    }

    @Test
    fun socialSignInUrlTakesAnEnvForOneLink() {
        assertEquals(
            "$germanyHost/v3/membership/auth/social/okta?projectId=$germany&env=TEST",
            NorbixApi(projectId = germany).membership.socialSignInUrl("okta", env = "TEST"),
        )
    }

    // ── the return ──────────────────────────────────────────────────────────

    @Test
    fun parseReadsAnAppSchemeUriABareQueryAndAnAppLink() {
        val expected = SocialSignInReturn(code = "c 1/+", provider = "google")
        assertEquals(expected, SocialSignInReturn.parse("com.example.app://auth/callback?code=c+1%2F%2B&provider=google"))
        assertEquals(expected, SocialSignInReturn.parse("?code=c%201%2F%2B&provider=google"))
        assertEquals(expected, SocialSignInReturn.parse("code=c+1%2F%2B&provider=google"))
        assertEquals(expected, SocialSignInReturn.parse("https://app.example.com/auth?code=c+1%2F%2B&provider=google#x=1"))
    }

    @Test
    fun parseReadsLinkAndErrorAndIgnoresTheRest() {
        val link = SocialSignInReturn.parse("myapp:/cb?intent=link&code=l1&provider=github&state=zz")
        assertEquals(SocialSignInReturn(code = "l1", provider = "github", intent = "link"), link)
        assertTrue(link.isLink)
        assertEquals(SocialSignInReturn(error = "email_in_use"), SocialSignInReturn.parse("myapp://cb?error=email_in_use"))
        assertEquals(SocialSignInReturn(), SocialSignInReturn.parse("myapp://cb"))
        assertEquals(SocialSignInReturn(), SocialSignInReturn.parse("myapp://cb#code=in-fragment"))
        assertEquals(SocialSignInReturn(code = "a"), SocialSignInReturn.parse("x://y?code=a&code=b&provider="))
    }

    // ── complete ────────────────────────────────────────────────────────────

    @Test
    fun completeExchangesTheCodeWithTheVerifier() {
        withServer(answer = """{"bearerToken":"a.b.c","userId":"usr_1","displayName":"Ada"}""") { base, rec ->
            val api = NorbixApi(projectId = "pr_1", bearerToken = "old-jwt", baseUrl = base)
            val result = api.membership.completeNativeSocialSignIn(
                "com.example.app://auth/callback?code=one-time&provider=google",
                codeVerifier = "v".repeat(43),
            )
            assertEquals("POST", rec.method)
            assertEquals("/v3/membership/auth/social/google/exchange", rec.path)
            assertEquals(mapOf("code" to "one-time", "codeVerifier" to "v".repeat(43)), rec.body)
            assertEquals("pr_1", rec.project)
            assertNull(rec.auth, "the exchange sends no credentials")
            assertNull(rec.env)
            result as SocialSignInResult.SignedIn
            assertEquals("google", result.provider)
            assertEquals("a.b.c", result.bearerToken)
            assertEquals("usr_1", result.userId)
            assertEquals("Ada", result.answer["displayName"])
            assertFalse(result.toString().contains("a.b.c"))
        }
    }

    @Test
    fun completeWithTheStartSendsItsEnvAndFallsBackToItsProvider() {
        withServer(answer = """{"bearerToken":"t"}""") { base, rec ->
            val m = NorbixApi(projectId = "pr_1", baseUrl = base).membership
            val start = m.beginNativeSocialSignIn("microsoft", app, env = "TEST")
            val result = m.completeNativeSocialSignIn("myapp://cb?code=c", start)
            assertEquals("/v3/membership/auth/social/microsoft/exchange", rec.path)
            assertEquals("TEST", rec.env)
            assertEquals(mapOf("code" to "c", "codeVerifier" to start.codeVerifier), rec.body)
            assertEquals("microsoft", (result as SocialSignInResult.SignedIn).provider)
        }
    }

    @Test
    fun completeReturnsTheErrorAndTheLinkCodeWithoutACall() {
        withServer(answer = "{}") { base, rec ->
            val m = NorbixApi(projectId = "pr_1", baseUrl = base).membership
            assertEquals(
                SocialSignInResult.Failed("state_mismatch"),
                m.completeNativeSocialSignIn("myapp://cb?error=state_mismatch", "v".repeat(43)),
            )
            assertEquals(
                SocialSignInResult.LinkCode("github", "l1"),
                m.completeNativeSocialSignIn("myapp://cb?code=l1&provider=github&intent=link", "v".repeat(43)),
            )
            assertEquals(
                SocialSignInResult.Failed("no_code"),
                m.completeNativeSocialSignIn("myapp://cb", "v".repeat(43)),
            )
            assertEquals(0, rec.calls)
        }
    }

    @Test
    fun completeWithNoProviderAnywhereIsRefusedBeforeACall() {
        withServer(answer = "{}") { base, rec ->
            val m = NorbixApi(projectId = "pr_1", baseUrl = base).membership
            assertFailsWith<IllegalArgumentException> { m.completeNativeSocialSignIn("myapp://cb?code=c", "v".repeat(43)) }
            assertEquals(0, rec.calls)
        }
    }

    @Test
    fun aRefusedExchangeThrowsTheGatewayError() {
        val refusal = """{"responseStatus":{"errorCode":"CM-ERRORS-MEMBERSHIP-051","message":"The code is not valid."}}"""
        withServer(status = 400, answer = refusal) { base, _ ->
            val m = NorbixApi(projectId = "pr_1", baseUrl = base).membership
            val error = assertFailsWith<NorbixError> {
                m.completeNativeSocialSignIn("myapp://cb?code=c&provider=google", "v".repeat(43))
            }
            assertEquals(400, error.status)
        }
    }

    @Test
    fun completeRefusesAProviderThatIsNotASlugBeforeACall() {
        withServer(answer = "{}") { base, rec ->
            val m = NorbixApi(projectId = "pr_1", baseUrl = base).membership
            assertFailsWith<IllegalArgumentException> {
                m.completeNativeSocialSignIn("myapp://cb?code=c&provider=..%2Fadmin", "v".repeat(43))
            }
            assertEquals(0, rec.calls)
        }
    }

    // ── no client (optional: the app sends the exchange itself) ────────────

    @Test
    fun theClientFreeStartUrlIsTheSameStringTheClientBuilds() {
        val cases = listOf(
            Triple("https://api.norbix.ai", germany, null),
            Triple("https://api.norbix.ai", germany, "TEST"),
            Triple("https://{projectHostLabel}.api.customer.com", germany, null),
            Triple("http://localhost:5002", "pr_1", "TEST"),
        )
        cases.forEach { (base, project, env) ->
            val client = NorbixApi(projectId = project, baseUrl = base).membership
                .socialSignInUrl("google", returnUrl = app, codeChallenge = "ch", env = env)
            val pure = NativeSocialSignIn.startUrl(
                project, "google", returnUrl = app, codeChallenge = "ch", env = env, baseUrl = base,
            )
            assertEquals(client, pure, base)
        }
    }

    @Test
    fun theClientFreeBeginIsOnTheProjectHost() {
        val start = NativeSocialSignIn.begin(projectId = germany, provider = "apple", returnUrl = app, env = "TEST")
        assertTrue(start.url.startsWith("$germanyHost/v3/membership/auth/social/apple?"), start.url)
        val q = queryOf(start.url)
        assertEquals("TEST", q["env"])
        assertEquals(app, q["returnUrl"])
        assertEquals(Pkce.challengeOf(start.codeVerifier), q["codeChallenge"])
        assertFailsWith<IllegalArgumentException> { NativeSocialSignIn.begin(germany, "a/b", app) }
        assertFailsWith<IllegalArgumentException> { NativeSocialSignIn.begin(germany, "apple", "") }
    }

    @Test
    fun theClientFreeExchangeRequestMatchesWhatTheClientSends() {
        val start = NativeSocialSignInStart(url = "x", codeVerifier = "v".repeat(43), provider = "google", env = "TEST")
        val req = NativeSocialSignIn.exchangeRequest(
            projectId = germany,
            back = SocialSignInReturn.parse("com.example.app://auth/callback?code=one-time&provider=google"),
            start = start,
        )
        assertEquals("$germanyHost/v3/membership/auth/social/google/exchange", req.url)
        assertEquals(
            mapOf("Content-Type" to "application/json", "norbix-project-id" to germany, "norbix-env" to "TEST"),
            req.headers,
        )
        assertEquals("""{"code":"one-time","codeVerifier":"${"v".repeat(43)}"}""", req.jsonBody())
        assertFalse(req.toString().contains("one-time"))

        assertFailsWith<IllegalArgumentException> {
            NativeSocialSignIn.exchangeRequest(germany, SocialSignInReturn(error = "access_denied"), start)
        }
        assertFailsWith<IllegalArgumentException> {
            NativeSocialSignIn.exchangeRequest(germany, SocialSignInReturn(code = "l", intent = "link"), start)
        }
    }
}
