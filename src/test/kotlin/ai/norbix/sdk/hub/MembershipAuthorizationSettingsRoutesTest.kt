package ai.norbix.sdk.hub

import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * The two membership authorization settings routes against a throw-away local server (fake
 * transport, never a real gateway): verb, path, query string, body and headers.
 */
class MembershipAuthorizationSettingsRoutesTest {

    private fun <T> withServer(block: (String, HashMap<String, String?>) -> T): T {
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        val seen = HashMap<String, String?>()
        server.createContext("/") { ex ->
            seen["method"] = ex.requestMethod
            seen["path"] = ex.requestURI.path
            seen["query"] = ex.requestURI.query
            seen["body"] = ex.requestBody.readAllBytes().toString(Charsets.UTF_8)
            seen["auth"] = ex.requestHeaders.getFirst("Authorization")
            seen["project"] = ex.requestHeaders.getFirst("norbix-project-id")
            val body = """{"result":{"defaultRoles":["member"]}}""".toByteArray()
            ex.sendResponseHeaders(200, body.size.toLong())
            ex.responseBody.use { it.write(body) }
        }
        server.start()
        try {
            return block("http://127.0.0.1:${server.address.port}", seen)
        } finally {
            server.stop(0)
        }
    }

    @Test
    fun getAuthorizationSettingsIsAPlainGet() = withServer { base, seen ->
        val client = NorbixHub(projectId = "proj", bearerToken = "token", baseUrl = base)
        val answer = client.membership.getAuthorizationSettings()
        assertEquals("GET", seen["method"])
        assertEquals("/v3/membership/authorization", seen["path"])
        assertEquals(null, seen["query"])
        assertEquals("", seen["body"])
        assertEquals("Bearer token", seen["auth"])
        assertEquals("proj", seen["project"])
        assertEquals(mapOf("result" to mapOf("defaultRoles" to listOf("member"))), answer)
    }

    @Test
    fun updateAuthorizationSettingsPutsTheFieldsInTheBody() = withServer { base, seen ->
        val client = NorbixHub(projectId = "proj", bearerToken = "token", baseUrl = base)
        client.membership.updateAuthorizationSettings(
            mapOf("defaultRoles" to listOf("member"), "allowedRegistrationRoles" to emptyList<String>()),
        )
        assertEquals("PUT", seen["method"])
        assertEquals("/v3/membership/authorization", seen["path"])
        assertEquals(null, seen["query"])
        assertEquals("""{"defaultRoles":["member"],"allowedRegistrationRoles":[]}""", seen["body"])
        assertEquals("Bearer token", seen["auth"])
        assertEquals("proj", seen["project"])
    }

    @Test
    fun updateAuthorizationSettingsSendsASingleSetting() = withServer { base, seen ->
        val client = NorbixHub(projectId = "proj", bearerToken = "token", baseUrl = base)
        client.membership.updateAuthorizationSettings(
            mapOf("setting" to "DefaultRegisterRole", "userRegistersAsRole" to "member"),
        )
        assertEquals("PUT", seen["method"])
        assertEquals("/v3/membership/authorization", seen["path"])
        assertEquals("""{"setting":"DefaultRegisterRole","userRegistersAsRole":"member"}""", seen["body"])
    }
}
