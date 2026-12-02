package ai.norbix.sdk.core

import com.sun.net.httpserver.HttpExchange
import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress
import java.net.ServerSocket
import java.util.Collections
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * The HTTP engine under the transport (OkHttp, so the client also runs on
 * Android), checked on the wire against a throw-away local server: verbs,
 * bodies, headers, error mapping, redirects, timeouts and raw / byte answers.
 * Never a real gateway.
 */
class TransportTest {

    /** What the server saw of one request. */
    private class Seen(
        val method: String,
        val uri: String,
        val headers: Map<String, List<String>>,
        val body: ByteArray,
    ) {
        fun header(name: String): String? =
            headers.entries.firstOrNull { it.key.equals(name, ignoreCase = true) }?.value?.firstOrNull()
        fun text(): String = body.toString(Charsets.UTF_8)
    }

    private class Server(val base: String) {
        val seen: MutableList<Seen> = Collections.synchronizedList(mutableListOf())
        val last: Seen get() = seen.last()
    }

    /** Starts a local server whose every answer comes from [answer]. */
    private fun withServer(answer: (HttpExchange) -> Unit, block: (Server) -> Unit) {
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        val state = Server("http://127.0.0.1:${server.address.port}")
        server.createContext("/") { ex ->
            state.seen += Seen(
                method = ex.requestMethod,
                uri = ex.requestURI.toString(),
                headers = ex.requestHeaders.toMap(),
                body = ex.requestBody.readBytes(),
            )
            answer(ex)
        }
        server.executor = java.util.concurrent.Executors.newCachedThreadPool()
        server.start()
        try {
            block(state)
        } finally {
            server.stop(0)
        }
    }

    private fun reply(
        ex: HttpExchange,
        status: Int,
        body: String = "",
        headers: Map<String, String> = emptyMap(),
    ) = replyBytes(ex, status, body.toByteArray(), headers + ("Content-Type" to "application/json"))

    private fun replyBytes(ex: HttpExchange, status: Int, bytes: ByteArray, headers: Map<String, String> = emptyMap()) {
        headers.forEach { (k, v) -> ex.responseHeaders.add(k, v) }
        // -1 = no body (Content-Length: 0)
        ex.sendResponseHeaders(status, if (bytes.isEmpty()) -1 else bytes.size.toLong())
        if (bytes.isNotEmpty()) ex.responseBody.use { it.write(bytes) } else ex.close()
    }

    private fun transport(base: String, timeoutMs: Long = 30_000, configure: TransportConfig.() -> Unit = {}) =
        Transport(
            TransportConfig(apiKey = "key-1", projectId = "p1", baseUrl = base, timeoutMs = timeoutMs).apply(configure),
        )

    private val ok = """{"result":{"id":"r1","n":2},"responseStatus":{"isSuccess":true}}"""

    // ── verbs and bodies ────────────────────────────────────────────────────

    @Test
    fun getSendsQueryAndEveryHeaderAndParsesTheJson() = withServer({ reply(it, 200, ok) }) { s ->
        val t = transport(s.base) {
            env = "TEST"
            region = "nb-eu-germany"
            language = "lt"
            accountId = "acc1"
            defaultHeaders = mapOf("X-App" to "demo")
        }
        val result = t.send(
            "/{version}/db/{collection}/find",
            "GET",
            mapOf("collection" to "cars", "q" to "a b&c", "tags" to listOf("x", "y")),
        )

        assertEquals(mapOf("result" to mapOf("id" to "r1", "n" to 2.0), "responseStatus" to mapOf("isSuccess" to true)), result)
        val seen = s.last
        assertEquals("GET", seen.method)
        assertEquals("/v3/db/cars/find?q=a+b%26c&tags=x&tags=y", seen.uri)
        assertEquals(0, seen.body.size)
        assertEquals("application/json", seen.header("Accept"))
        assertEquals("Bearer key-1", seen.header("Authorization"))
        assertEquals("p1", seen.header("norbix-project-id"))
        assertEquals("acc1", seen.header("norbix-account-id"))
        assertEquals("TEST", seen.header("norbix-env"))
        assertEquals("nb-eu-germany", seen.header("nb-region"))
        assertEquals("lt", seen.header("Accept-Language"))
        assertEquals("demo", seen.header("X-App"))
        assertNull(seen.header("Content-Type"))
        assertNull(seen.header("Cookie"))
    }

    @Test
    fun postSendsTheJsonBodyWithTheExactContentType() = withServer({ reply(it, 200, ok) }) { s ->
        transport(s.base).send("/{version}/things", "POST", mapOf("name" to "Ąžuolas", "count" to 3))

        val seen = s.last
        assertEquals("POST", seen.method)
        assertEquals("/v3/things", seen.uri)
        assertEquals("application/json", seen.header("Content-Type"))
        assertEquals("""{"name":"Ąžuolas","count":3}""", seen.text())
    }

    @Test
    fun patchPutAndDeleteReachTheServerWithTheirOwnVerb() = withServer({ reply(it, 200, ok) }) { s ->
        val t = transport(s.base)
        t.send("/{version}/things/{id}", "PATCH", mapOf("id" to "t1", "name" to "n"))
        assertEquals("PATCH", s.last.method)
        assertEquals("/v3/things/t1", s.last.uri)
        assertEquals("""{"name":"n"}""", s.last.text())

        t.send("/{version}/things/{id}", "PUT", mapOf("id" to "t1", "name" to "m"))
        assertEquals("PUT", s.last.method)
        assertEquals("""{"name":"m"}""", s.last.text())

        t.send("/{version}/things/{id}", "DELETE", mapOf("id" to "t1", "hard" to true))
        assertEquals("DELETE", s.last.method)
        assertEquals("/v3/things/t1?hard=true", s.last.uri)
    }

    @Test
    fun aPostWithNothingLeftForTheBodySendsAnEmptyBody() = withServer({ reply(it, 200, ok) }) { s ->
        transport(s.base).send("/{version}/things/{id}/archive", "POST", mapOf("id" to "t1"))
        assertEquals("POST", s.last.method)
        assertEquals(0, s.last.body.size)
        assertEquals("0", s.last.header("Content-Length"))
        assertNull(s.last.header("Content-Type"))
    }

    @Test
    fun anEmptySuccessIsNull() = withServer({ reply(it, 204) }) { s ->
        assertNull(transport(s.base).send("/{version}/things", "DELETE"))
    }

    // ── errors ──────────────────────────────────────────────────────────────

    @Test
    fun aRefusedPostBecomesTheGatewayError() = withServer({
        reply(
            it,
            401,
            """{"responseStatus":{"errorCode":"CM-ERRORS-AUTH-001","message":"Bad key","errors":[]}}""",
        )
    }) { s ->
        val err = assertFailsWith<NorbixError> {
            transport(s.base).send("/{version}/things", "POST", mapOf("name" to "x"))
        }
        assertEquals(401, err.status)
        assertEquals("CM-ERRORS-AUTH-001", err.code)
        assertEquals("Bad key", err.message)
        assertEquals("""{"name":"x"}""", s.last.text())
    }

    @Test
    fun aServerErrorWithoutJsonStillMapsTheStatus() = withServer({
        replyBytes(it, 502, "Bad Gateway".toByteArray(), mapOf("Content-Type" to "text/plain"))
    }) { s ->
        val err = assertFailsWith<NorbixError> { transport(s.base).send("/{version}/things", "GET") }
        assertEquals(502, err.status)
        assertEquals("HTTP_502", err.code)
        assertEquals("Bad Gateway", err.body)
    }

    @Test
    fun retryAfterIsReadWhateverTheHeaderCase() = withServer({
        reply(it, 429, """{"responseStatus":{"errorCode":"CM-ERRORS-LOGGING-003","message":"Slow down"}}""", mapOf("RETRY-AFTER" to "7"))
    }) { s ->
        val err = assertFailsWith<NorbixError> { transport(s.base).send("/{version}/logs", "POST", mapOf("a" to 1)) }
        assertEquals(429, err.status)
        assertEquals(7, err.retryAfterSeconds)
    }

    @Test
    fun a200ThatSaysItFailedIsAnError() = withServer({
        reply(it, 200, """{"responseStatus":{"isSuccess":false,"errorCode":"CM-ERRORS-FILES-016","message":"No file"}}""")
    }) { s ->
        val err = assertFailsWith<NorbixError> { transport(s.base).send("/{version}/files", "GET") }
        assertEquals(200, err.status)
        assertEquals("CM-ERRORS-FILES-016", err.code)
    }

    @Test
    fun noServerIsANetworkError() {
        val port = ServerSocket(0).use { it.localPort }
        val err = assertFailsWith<NorbixError> { transport("http://127.0.0.1:$port").send("/{version}/echo", "GET") }
        assertEquals("NORBIX_NETWORK_ERROR", err.code)
        assertEquals(0, err.status)
    }

    // ── redirects, timeouts ─────────────────────────────────────────────────

    @Test
    fun aRedirectIsNotFollowed() = withServer({ ex ->
        if (ex.requestURI.path == "/elsewhere") reply(ex, 200, ok) else reply(ex, 302, headers = mapOf("Location" to "/elsewhere"))
    }) { s ->
        assertNull(transport(s.base).send("/{version}/things", "GET"))
        assertEquals(listOf("/v3/things"), s.seen.map { it.uri })
    }

    @Test
    fun aSlowAnswerHitsThePerCallTimeout() = withServer({ ex ->
        Thread.sleep(1_500)
        reply(ex, 200, ok)
    }) { s ->
        val t = transport(s.base)
        val started = System.nanoTime()
        val err = assertFailsWith<NorbixError> { t.send("/{version}/things", "GET", timeoutMs = 300) }
        val tookMs = (System.nanoTime() - started) / 1_000_000
        assertEquals("NORBIX_NETWORK_ERROR", err.code)
        assertTrue(tookMs < 1_400, "timed out after $tookMs ms")
        assertEquals(1, s.seen.size, "a timed-out call is not sent again")
    }

    @Test
    fun aSlowAnswerHitsTheClientTimeout() = withServer({ ex ->
        Thread.sleep(1_500)
        reply(ex, 200, ok)
    }) { s ->
        val err = assertFailsWith<NorbixError> { transport(s.base, timeoutMs = 300).send("/{version}/things", "POST", mapOf("a" to 1)) }
        assertEquals("NORBIX_NETWORK_ERROR", err.code)
        assertEquals(1, s.seen.size, "a timed-out POST is not sent again")
    }

    @Test
    fun anAnswerWithinTheTimeoutArrives() = withServer({ ex ->
        Thread.sleep(200)
        reply(ex, 200, ok)
    }) { s ->
        val result = transport(s.base, timeoutMs = 2_000).send("/{version}/things", "GET")
        assertTrue(result is Map<*, *>)
    }

    /**
     * A server that keeps the connection open after its answer (keep-alive
     * headers) and then closes it: the next call finds a dead pooled
     * connection. A GET is sent again on a new one; a POST is not.
     */
    private fun withClosingServer(block: (String, () -> Int) -> Unit) {
        val socket = ServerSocket(0, 50, java.net.InetAddress.getByName("127.0.0.1"))
        val count = java.util.concurrent.atomic.AtomicInteger()
        val thread = Thread {
            while (!socket.isClosed) {
                val conn = runCatching { socket.accept() }.getOrNull() ?: break
                conn.use { c ->
                    val input = c.getInputStream().bufferedReader()
                    var length = 0
                    while (true) {
                        val line = input.readLine() ?: break
                        if (line.isEmpty()) break
                        if (line.startsWith("Content-Length:", ignoreCase = true)) length = line.substringAfter(':').trim().toInt()
                    }
                    repeat(length) { input.read() }
                    count.incrementAndGet()
                    val body = ok.toByteArray()
                    c.getOutputStream().write(
                        ("HTTP/1.1 200 OK\r\nContent-Type: application/json\r\nConnection: keep-alive\r\n" +
                            "Content-Length: ${body.size}\r\n\r\n").toByteArray() + body,
                    )
                    c.getOutputStream().flush()
                    Thread.sleep(50) // the client reads the answer and pools the connection
                }
            }
        }.apply { isDaemon = true; start() }
        try {
            block("http://127.0.0.1:${socket.localPort}") { count.get() }
        } finally {
            socket.close()
            thread.join(1_000)
        }
    }

    @Test
    fun aGetOnAConnectionTheServerClosedIsSentAgain() = withClosingServer { base, served ->
        val t = transport(base)
        t.send("/{version}/things", "GET")
        Thread.sleep(200)
        t.send("/{version}/things", "GET")
        Thread.sleep(200)
        assertTrue(t.send("/{version}/things", "GET") is Map<*, *>)
        assertEquals(3, served())
    }

    // ── raw, bytes, session token ───────────────────────────────────────────

    @Test
    fun sendBytesReturnsTheBytesUntouched() {
        val bytes = ByteArray(256) { it.toByte() } + byteArrayOf(0x1f, 0x8b.toByte(), 0, -1)
        withServer({ replyBytes(it, 200, bytes, mapOf("Content-Type" to "application/octet-stream")) }) { s ->
            val got = transport(s.base).sendBytes("/{version}/files/{id}", request = mapOf("id" to "f1"))
            assertContentEquals(bytes, got)
            assertEquals("*/*", s.last.header("Accept"))
        }
    }

    @Test
    fun sendBytesMapsAJsonErrorAnswer() = withServer({
        reply(it, 404, """{"responseStatus":{"errorCode":"CM-ERRORS-FILES-001","message":"Not found"}}""")
    }) { s ->
        val err = assertFailsWith<NorbixError> { transport(s.base).sendBytes("/{version}/files/{id}", request = mapOf("id" to "f1")) }
        assertEquals(404, err.status)
        assertEquals("CM-ERRORS-FILES-001", err.code)
    }

    @Test
    fun sendRawGivesStatusHeadersAndBodyAndLetsCallerHeadersWin() = withServer({
        replyBytes(
            it,
            202,
            "event: x\ndata: 1\n\n".toByteArray(),
            mapOf("Content-Type" to "text/event-stream", "Mcp-Session-Id" to "s-9"),
        )
    }) { s ->
        val raw = transport(s.base).sendRaw(
            path = "/{version}/account/mcp",
            method = "POST",
            body = """{"jsonrpc":"2.0"}""",
            query = mapOf("toolsets" to "db"),
            headers = mapOf("Accept" to "text/event-stream", "Mcp-Protocol-Version" to "2025-06-18"),
            accept = "application/json, text/event-stream",
        )
        assertEquals(202, raw.statusCode)
        assertEquals("s-9", raw.header("mcp-session-id"))
        assertEquals("s-9", raw.header("MCP-SESSION-ID"))
        assertEquals("event: x\ndata: 1\n\n", raw.body)

        val seen = s.last
        assertEquals("POST", seen.method)
        assertEquals("/v3/account/mcp?toolsets=db", seen.uri)
        assertEquals("""{"jsonrpc":"2.0"}""", seen.text())
        assertEquals("application/json", seen.header("Content-Type"))
        assertEquals(listOf("text/event-stream"), seen.headers.entries.first { it.key.equals("Accept", true) }.value)
        assertEquals("2025-06-18", seen.header("Mcp-Protocol-Version"))
    }

    @Test
    fun anSseStreamIsReadToItsEndWithoutAReadLimit() = withServer({ ex ->
        ex.responseHeaders.add("Content-Type", "text/event-stream")
        ex.sendResponseHeaders(200, 0)
        ex.responseBody.use { out ->
            out.write("data: 1\n\n".toByteArray()); out.flush()
            Thread.sleep(800) // longer than the client timeout below
            out.write("data: 2\n\n".toByteArray())
        }
    }) { s ->
        val raw = transport(s.base, timeoutMs = 300).sendRaw(
            path = "/{version}/account/mcp",
            method = "GET",
            accept = "text/event-stream",
        )
        assertEquals("data: 1\n\ndata: 2\n\n", raw.body)
    }

    @Test
    fun aRenewedSessionTokenIsTakenWhateverTheHeaderCase() = withServer({
        reply(it, 200, ok, mapOf("Norbix-Session-Token" to "new"))
    }) { s ->
        val seen = mutableListOf<String>()
        val t = transport(s.base) {
            apiKey = null
            bearerToken = "old"
            onSessionToken = { seen += it }
        }
        t.send("/{version}/things", "GET")
        assertEquals("new", t.config.bearerToken)
        assertEquals(listOf("new"), seen)
    }
}
