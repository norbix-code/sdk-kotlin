package ai.norbix.sdk.core

import ai.norbix.sdk.api.NorbixApi
import ai.norbix.sdk.hub.NorbixHub
import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * A client that acts for a person must never fall back to the server's API
 * key. A server app has `NORBIX_API_KEY` in its environment (or passes a key);
 * when the person's token is gone (signed out) the next call has to fail as
 * not signed in, not run with the key and read everybody's records.
 *
 * Every case starts its own fake gateway on 127.0.0.1 and sets the
 * environment itself; nothing leaves this machine.
 */
class PersonClientTest {

    private val originalEnv = ClientEnvironment.read

    @AfterTest
    fun restore() {
        ClientEnvironment.read = originalEnv
    }

    private fun env(vararg pairs: Pair<String, String>) {
        val map = mapOf(*pairs)
        ClientEnvironment.read = { map }
    }

    /** One client, API or Hub, behind the calls the cases need. */
    private class Person(
        val transport: Transport,
        val needsSignIn: () -> Any?,
        val open: () -> Any?,
        val login: () -> Any?,
        val logout: () -> Unit,
        val setBearerToken: (String?) -> Unit,
        val setApiKey: (String?) -> Unit,
        val isAuthenticated: () -> Boolean,
    )

    private fun api(base: String, apiKey: String? = null, bearerToken: String? = null): Person {
        val c = NorbixApi(projectId = "proj", apiKey = apiKey, bearerToken = bearerToken, baseUrl = base)
        return Person(
            transport = c.transport,
            needsSignIn = { c.database.getDatabaseSchemas() },
            open = { c.echo.echo() },
            login = { c.login(LoginCredentials("alice@team.io", "secret")) },
            logout = { c.logout() },
            setBearerToken = { c.setBearerToken(it) },
            setApiKey = { c.setApiKey(it) },
            isAuthenticated = { c.isAuthenticated() },
        )
    }

    private fun hub(base: String, apiKey: String? = null, bearerToken: String? = null): Person {
        val c = NorbixHub(projectId = "proj", apiKey = apiKey, bearerToken = bearerToken, baseUrl = base)
        return Person(
            transport = c.transport,
            needsSignIn = { c.database.getDatabaseSchemas() },
            open = { c.echo.echo() },
            login = { c.login(LoginCredentials("owner@team.io", "secret")) },
            logout = { c.logout() },
            setBearerToken = { c.setBearerToken(it) },
            setApiKey = { c.setApiKey(it) },
            isAuthenticated = { c.isAuthenticated() },
        )
    }

    /** Runs [block] once for the API client and once for the Hub client, each with its own fake gateway. */
    private fun eachClient(block: (make: (String?, String?) -> Person, seen: MutableList<String?>) -> Unit) {
        val makers: List<(String, String?, String?) -> Person> = listOf(::api, ::hub)
        for (maker in makers) {
            val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
            val seen = mutableListOf<String?>()
            server.createContext("/") { ex ->
                seen += ex.requestHeaders.getFirst("Authorization")
                ex.requestBody.readAllBytes()
                val answer = if (ex.requestURI.path == "/auth") {
                    """{"bearerToken":"jwt_signed_in","userId":"u_1"}"""
                } else {
                    """{"ok":true}"""
                }
                val bytes = answer.toByteArray()
                ex.responseHeaders.add("Content-Type", "application/json")
                ex.sendResponseHeaders(200, bytes.size.toLong())
                ex.responseBody.use { it.write(bytes) }
            }
            server.start()
            try {
                val base = "http://127.0.0.1:${server.address.port}"
                block({ apiKey, bearerToken -> maker(base, apiKey, bearerToken) }, seen)
            } finally {
                server.stop(0)
            }
        }
    }

    private fun wantNotSignedIn(person: Person, seen: MutableList<String?>) {
        val before = seen.size
        val error = assertFailsWith<NorbixError>("a signed-out person's call must fail") { person.needsSignIn() }
        assertEquals("NORBIX_NOT_AUTHENTICATED", error.code)
        assertEquals(before, seen.size, "a call that needs a sign-in left the client")

        val realtime = assertFailsWith<NorbixError>("no realtime stream for a signed-out person") {
            person.transport.realtimeRequest("/event-stream")
        }
        assertEquals("NORBIX_NOT_AUTHENTICATED", realtime.code)

        person.open() // an open route still goes out, with no credentials
        assertEquals(before + 1, seen.size)
        assertNull(seen.last(), "an open call carried an Authorization header")

        assertFalse(person.isAuthenticated(), "isAuthenticated is true for a signed-out person")
    }

    @Test
    fun aSignedOutPersonDoesNotUseTheServerKeyFromTheEnvironment() = eachClient { make, seen ->
        env("NORBIX_API_KEY" to "sk_server")
        val person = make(null, "jwt_person")
        person.needsSignIn()
        assertEquals("Bearer jwt_person", seen.last())

        person.logout()
        wantNotSignedIn(person, seen)
    }

    @Test
    fun aSignedOutPersonDoesNotUseTheKeyGivenToTheClient() = eachClient { make, seen ->
        env()
        for (cleared in listOf<String?>(null, "", "  ")) {
            val person = make("sk_server", "jwt_person")
            person.needsSignIn()
            assertEquals("Bearer jwt_person", seen.last())

            person.setBearerToken(cleared)
            wantNotSignedIn(person, seen)

            // The same blank again changes nothing, and a key set afterwards is used.
            person.setBearerToken(cleared)
            wantNotSignedIn(person, seen)
            person.setApiKey("sk_chosen")
            person.needsSignIn()
            assertEquals("Bearer sk_chosen", seen.last())
            assertTrue(person.isAuthenticated())
        }
    }

    @Test
    fun aPersonWhoLoggedInAndOutDoesNotUseTheServerKey() = eachClient { make, seen ->
        env("NORBIX_API_KEY" to "sk_server")
        val person = make(null, null)
        person.login()
        person.needsSignIn()
        assertEquals("Bearer jwt_signed_in", seen.last())

        person.logout()
        wantNotSignedIn(person, seen)

        // A second sign-out changes nothing.
        person.logout()
        wantNotSignedIn(person, seen)
    }

    @Test
    fun signingInAgainAfterASignOutWorksAsBefore() = eachClient { make, seen ->
        env("NORBIX_API_KEY" to "sk_server")
        val person = make(null, "jwt_person")
        person.logout()

        person.setBearerToken("jwt_again")
        person.needsSignIn()
        assertEquals("Bearer jwt_again", seen.last())
        assertTrue(person.isAuthenticated())

        person.logout()
        person.login()
        person.needsSignIn()
        assertEquals("Bearer jwt_signed_in", seen.last())
        assertTrue(person.isAuthenticated())

        // The key stays blocked: the next sign-out is a sign-out again.
        person.logout()
        wantNotSignedIn(person, seen)
    }

    @Test
    fun setApiKeyAfterASignOutUsesThatKey() = eachClient { make, seen ->
        env("NORBIX_API_KEY" to "sk_server")
        val person = make(null, "jwt_person")
        person.logout()
        wantNotSignedIn(person, seen)

        person.setApiKey("sk_chosen")
        person.needsSignIn()
        assertEquals("Bearer sk_chosen", seen.last())
        assertTrue(person.isAuthenticated())
        assertEquals("Bearer sk_chosen", person.transport.realtimeRequest("/event-stream").header("Authorization"))
    }

    @Test
    fun aKeyClientThatNeverHeldATokenStillUsesItsKey() = eachClient { make, seen ->
        env("NORBIX_API_KEY" to "sk_server")
        val person = make(null, null)
        person.logout()
        person.setBearerToken(null)

        person.needsSignIn()
        assertEquals("Bearer sk_server", seen.last())
        person.open()
        assertEquals("Bearer sk_server", seen.last())
        assertTrue(person.isAuthenticated())
    }

    @Test
    fun aPerCallTokenStillGoesOutAfterASignOut() = eachClient { make, seen ->
        env("NORBIX_API_KEY" to "sk_server")
        val person = make(null, "jwt_person")
        person.logout()

        person.transport.send(path = "/{version}/database/schemas", method = "GET", bearerToken = "jwt_per_call")
        assertEquals("Bearer jwt_per_call", seen.last())
    }
}
