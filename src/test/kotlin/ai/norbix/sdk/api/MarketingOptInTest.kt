package ai.norbix.sdk.api

import com.google.gson.Gson
import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

/**
 * Sign-up with e-mail, user name and phone takes `marketingOptIn`. true or
 * false goes out as given; left out, the key is not sent and the person
 * starts with marketing off.
 */
class MarketingOptInTest {

    private class Recorder {
        var method: String? = null
        var path: String? = null
        var body: String? = null
    }

    private fun withServer(block: (NorbixApi, Recorder) -> Unit) {
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        val rec = Recorder()
        server.createContext("/") { ex ->
            rec.method = ex.requestMethod
            rec.path = ex.requestURI.path
            rec.body = ex.requestBody.readBytes().toString(Charsets.UTF_8)
            val body = """{"result":"ok"}""".toByteArray()
            ex.responseHeaders.add("Content-Type", "application/json")
            ex.sendResponseHeaders(200, body.size.toLong())
            ex.responseBody.use { it.write(body) }
        }
        server.start()
        try {
            val client = NorbixApi(projectId = "proj", apiKey = "sk_test", baseUrl = "http://127.0.0.1:${server.address.port}")
            client.transport.config.bearerToken = null
            block(client, rec)
        } finally {
            server.stop(0)
        }
    }

    @Suppress("UNCHECKED_CAST")
    private fun body(rec: Recorder): Map<String, Any?> = Gson().fromJson(rec.body, Map::class.java) as Map<String, Any?>

    private fun check(path: String, call: (NorbixApi, Map<String, Any?>, Boolean?) -> Unit, request: Map<String, Any?>) {
        for (choice in listOf(true, false)) {
            withServer { client, rec ->
                call(client, request, choice)
                assertEquals("POST", rec.method)
                assertEquals(path, rec.path)
                assertEquals(request + ("marketingOptIn" to choice), body(rec))
            }
        }
        withServer { client, rec ->
            call(client, request, null)
            assertEquals("POST", rec.method)
            assertEquals(path, rec.path)
            assertFalse(body(rec).containsKey("marketingOptIn"), "left out, marketingOptIn must not be sent")
            assertEquals(request, body(rec))
        }
    }

    @Test
    fun emailSignUpSendsMarketingOptInOnlyWhenGiven() = check(
        "/v3/membership/auth/register/email",
        { c, r, m -> c.membership.saveEmailUser(r, marketingOptIn = m) },
        mapOf("email" to "ada@example.com", "password" to "secret1"),
    )

    @Test
    fun userNameSignUpSendsMarketingOptInOnlyWhenGiven() = check(
        "/v3/membership/auth/register/user-name",
        { c, r, m -> c.membership.saveUserNameUser(r, marketingOptIn = m) },
        mapOf("userName" to "ada", "password" to "secret1"),
    )

    @Test
    fun phoneSignUpSendsMarketingOptInOnlyWhenGiven() = check(
        "/v3/membership/auth/register/phone",
        { c, r, m -> c.membership.savePhoneUser(r, marketingOptIn = m) },
        mapOf("phone" to "+14155550100", "password" to "secret1"),
    )

    @Test
    fun theParameterWinsOverTheMapAndLeftOutKeepsTheMap() {
        withServer { client, rec ->
            client.membership.saveEmailUser(mapOf("email" to "ada@example.com", "marketingOptIn" to true), marketingOptIn = false)
            assertEquals(false, body(rec)["marketingOptIn"])
        }
        withServer { client, rec ->
            client.membership.saveEmailUser(mapOf("email" to "ada@example.com", "marketingOptIn" to true))
            assertEquals(true, body(rec)["marketingOptIn"])
        }
    }
}
