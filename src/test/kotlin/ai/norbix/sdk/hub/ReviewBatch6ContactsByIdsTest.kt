package ai.norbix.sdk.hub

import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Review batch 6: the contacts list looks contacts up by exact ids — contact
 * ids (`ct_…`) or login ids (`usr_…`), at most 200 — so a screen can name the
 * `usr_…` ids it shows in one call. Each id is its own query entry. Checked
 * against a throw-away local server, never a real gateway.
 */
class ReviewBatch6ContactsByIdsTest {

    @Test
    fun getAllContactsSendsEachIdAsItsOwnQueryEntry() {
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        var method: String? = null
        var path: String? = null
        var query: String? = null
        server.createContext("/") { ex ->
            method = ex.requestMethod
            path = ex.requestURI.path
            query = ex.requestURI.rawQuery
            val bytes = """{"items":[]}""".toByteArray()
            ex.responseHeaders.add("Content-Type", "application/json")
            ex.sendResponseHeaders(200, bytes.size.toLong())
            ex.responseBody.use { it.write(bytes) }
        }
        server.start()
        try {
            NorbixHub(projectId = "proj", bearerToken = "token", baseUrl = "http://127.0.0.1:${server.address.port}")
                .membership
                .getAllContacts(
                    mapOf(
                        "ids" to listOf("ct_3dmq99Q8Qqk93jitChgNGW", "usr_2R5So1Lbfc7MNr5lkY522S"),
                        "pageSize" to 2,
                    ),
                )
        } finally {
            server.stop(0)
        }
        assertEquals("GET", method)
        assertEquals("/v3/membership/users", path)
        assertEquals(
            setOf("ids=ct_3dmq99Q8Qqk93jitChgNGW", "ids=usr_2R5So1Lbfc7MNr5lkY522S", "pageSize=2"),
            query!!.split("&").toSet(),
        )
    }
}
