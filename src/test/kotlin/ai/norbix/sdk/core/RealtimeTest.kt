package ai.norbix.sdk.core

import ai.norbix.sdk.api.NorbixApi
import ai.norbix.sdk.core.realtime.NorbixRealtimeChannels
import ai.norbix.sdk.core.realtime.NorbixRealtimeClient
import ai.norbix.sdk.core.realtime.NorbixRealtimeEvent
import ai.norbix.sdk.core.realtime.RealtimeReconnect
import ai.norbix.sdk.core.realtime.RealtimeRequest
import ai.norbix.sdk.core.realtime.RealtimeStatus
import ai.norbix.sdk.core.realtime.SseConnector
import ai.norbix.sdk.core.realtime.SseLineParser
import ai.norbix.sdk.core.realtime.SseMessage
import ai.norbix.sdk.core.realtime.SseResponse
import ai.norbix.sdk.core.realtime.decode
import ai.norbix.sdk.core.realtime.parseSseFrame
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import java.io.IOException
import java.util.Collections
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * The frames the gateway sends. The event line is the frame a real host sent in the gateway test
 * `SseUserChannelIsolationTests.A_Workflow_Event_Reaches_The_App_User_As_These_Frames`
 * (support case sup_3N1h97M7pWrRNZL4bHWw73); the onConnect line uses the keys and the timing
/// values (as text) that test captured. Ids and URLs are stand-ins. The Swift and Dart SDK tests use the same lines.
 */
private object Golden {
    const val ON_CONNECT = """data: cmd.onConnect {"id":"sub-1","userId":"usr_anna","isAuthenticated":"true","heartbeatIntervalMs":"5000","idleTimeoutMs":"30000","heartbeatUrl":"https://h/event-heartbeat?id=sub-1","unRegisterUrl":"https://h/event-unregister?id=sub-1"}"""
    const val WORKFLOW_EVENT = """data: cmd.picture.progress {"channel":"inapp","eventName":"picture.progress","projectId":"pr_5XvmrTA6JVggZdmEE5bGdm","notificationId":null,"createdAtUtc":"2026-12-17T10:00:00.0000000Z","payload":{"type":"event","data":{"workflowId":"wf_5eyZVuvhi5ZqvIFuiSdW4","runId":"wfr_3dKA0KTahjevstCtUfs9Hw","stepId":"progress","pictureId":"pic-7","percent":"40"}}}"""
    const val OTHER_EVENT = """data: cmd.order.paid {"channel":"inapp","eventName":"order.paid","projectId":"pr_5XvmrTA6JVggZdmEE5bGdm","notificationId":"ntf_1","createdAtUtc":"2026-12-17T10:00:01.0000000Z","payload":{"type":"event","data":{"sourceEvent":"OrderPaid","orderId":"o-1"}}}"""
}

/** A scripted network: each open takes the next script; send answers from a queue. */
private class FakeConnector(scripts: List<Script>, sendStatuses: List<Int> = emptyList()) : SseConnector {
    sealed interface Script
    data class Fail(val error: Exception) : Script
    data class Status(val code: Int, val body: String) : Script
    data class Open(val chunks: List<String>, val end: Boolean = false) : Script

    private val scripts = ArrayDeque(scripts)
    private val sendStatuses = ArrayDeque(sendStatuses)
    val opened: MutableList<RealtimeRequest> = Collections.synchronizedList(mutableListOf())
    val sent: MutableList<RealtimeRequest> = Collections.synchronizedList(mutableListOf())

    override suspend fun open(request: RealtimeRequest): SseResponse {
        opened.add(request)
        return when (val s = synchronized(scripts) { scripts.removeFirstOrNull() } ?: Open(emptyList())) {
            is Fail -> throw s.error
            is Status -> chunked(s.code, listOf(s.body), end = true)
            is Open -> chunked(200, s.chunks, s.end)
        }
    }

    override suspend fun send(request: RealtimeRequest): Int {
        sent.add(request)
        return synchronized(sendStatuses) { sendStatuses.removeFirstOrNull() } ?: 200
    }

    private fun chunked(code: Int, chunks: List<String>, end: Boolean): SseResponse {
        val channel = Channel<ByteArray>(Channel.UNLIMITED)
        chunks.forEach { channel.trySend(it.toByteArray()) }
        if (end) channel.close()
        return object : SseResponse {
            override val status = code
            override suspend fun read(buffer: ByteArray): Int {
                val bytes = channel.receiveCatching().getOrNull() ?: return -1
                bytes.copyInto(buffer)
                return bytes.size
            }
            override fun cancel() { channel.close() }
        }
    }
}

private fun request(path: String, method: String, query: List<Pair<String, String>>) =
    RealtimeRequest(
        "https://pr-x.api.norbix.ai$path" + if (query.isEmpty()) "" else "?" + query.joinToString("&") { "${it.first}=${it.second}" },
        method,
        listOf("Authorization" to "Bearer token-1"),
    )

private suspend fun waitUntil(condition: () -> Boolean) = withTimeout(3_000) { while (!condition()) delay(5) }

class SseParserTest {
    @Test
    fun goldenFramesParseIntoAWorkflowEvent() {
        val messages = SseLineParser().feed("${Golden.ON_CONNECT}\n\n${Golden.WORKFLOW_EVENT}\n\n".toByteArray())
        assertEquals(2, messages.size)
        val connect = parseSseFrame(messages[0])!!
        assertEquals("onConnect", connect.command)
        assertEquals("5000", (connect.body as Map<*, *>)["heartbeatIntervalMs"])

        val frame = parseSseFrame(messages[1])!!
        assertEquals("picture.progress", frame.command)
        val event = NorbixRealtimeEvent.fromEnvelope(frame.body)!!
        assertEquals("picture.progress", event.name)
        assertEquals("inapp", event.channel)
        assertEquals("event", event.type)
        assertNull(event.notificationId)
        assertEquals("40", event.string("percent"))
        assertEquals("wf_5eyZVuvhi5ZqvIFuiSdW4", event.data["workflowId"])
        assertEquals("progress", event.data["stepId"])

        data class Progress(val pictureId: String, val percent: String)
        val progress = event.decode<Progress>()
        assertEquals(Progress("pic-7", "40"), progress)
    }

    @Test
    fun crlfSplitAcrossChunksCommentsAndMultiLineData() {
        val parser = SseLineParser()
        val out = parser.feed(": keep-alive\r".toByteArray()) +
            parser.feed("\nid: 7\r\ndata: line one\r".toByteArray()) +
            parser.feed("\ndata: line two\r\n\r\n".toByteArray())
        assertEquals(listOf(SseMessage("message", "line one\nline two", "7")), out)
    }

    @Test
    fun channelSelectorBareJsonAndNonJson() {
        assertEquals("order.new", parseSseFrame(SseMessage(data = """project:pr_x:inapp@cmd.order.new {"eventName":"order.new"}"""))?.command)
        assertEquals("x", parseSseFrame(SseMessage(event = "cmd.x", data = """{"eventName":"x"}"""))?.command)
        assertNull(parseSseFrame(SseMessage(data = "cmd.onHeartbeat not-json")))
    }

    @Test
    fun backoffCeilingDoublesUpToTheMax() {
        val r = RealtimeReconnect(baseDelayMs = 500, maxDelayMs = 10_000)
        assertEquals(listOf(500L, 1_000, 2_000, 4_000, 8_000, 10_000, 10_000), (0 until 7).map { r.ceilingMs(it) })
    }
}

class NorbixRealtimeClientTest {
    private val sleeps: MutableList<Long> = Collections.synchronizedList(mutableListOf())

    private fun client(connector: FakeConnector, channels: List<String> = emptyList()) = NorbixRealtimeClient(
        requests = ::request,
        channels = channels,
        connector = connector,
        scope = CoroutineScope(SupervisorJob() + Dispatchers.Default),
        sleep = { sleeps.add(it); delay(2) },
        random = { it },
    )

    @Test
    fun routesEventsByNameToHandlersAndTheFlow() = runBlocking {
        val connector = FakeConnector(listOf(FakeConnector.Open(listOf("${Golden.ON_CONNECT}\n\n", "${Golden.WORKFLOW_EVENT}\n\n${Golden.OTHER_EVENT}\n\n"))))
        val realtime = client(connector)
        val progress = Collections.synchronizedList(mutableListOf<String?>())
        val all = Collections.synchronizedList(mutableListOf<String>())
        realtime.on("picture.progress") { progress.add(it.string("percent")) }
        realtime.onMessage { all.add(it.name) }
        val paid = async(Dispatchers.Default) { realtime.events.first { it.name == "order.paid" } }
        delay(20)

        realtime.connect()
        val event = withTimeout(3_000) { paid.await() }
        realtime.close()

        assertEquals("ntf_1", event.notificationId)
        assertEquals(listOf<String?>("40"), progress.toList())
        assertEquals(listOf("picture.progress", "order.paid"), all.toList())
        assertEquals(RealtimeStatus.CLOSED, realtime.status.value)
    }

    @Test
    fun reconnectsWithBackoffAfterANetworkErrorAndA5xx() = runBlocking {
        val connector = FakeConnector(listOf(
            FakeConnector.Fail(IOException("connection lost")),
            FakeConnector.Status(502, "bad gateway"),
            FakeConnector.Open(listOf("${Golden.WORKFLOW_EVENT}\n\n")),
        ))
        val statuses = Collections.synchronizedList(mutableListOf<RealtimeStatus>())
        val errors = Collections.synchronizedList(mutableListOf<String>())
        val realtime = client(connector)
        realtime.onStatus { statuses.add(it) }
        realtime.onError { errors.add((it as? NorbixError)?.code ?: "network") }

        realtime.connect()
        realtime.close()

        assertEquals(3, connector.opened.size)
        assertEquals(listOf(RealtimeStatus.CONNECTING, RealtimeStatus.RECONNECTING, RealtimeStatus.RECONNECTING, RealtimeStatus.OPEN, RealtimeStatus.CLOSED), statuses.toList())
        assertEquals(listOf("network", "HTTP_502"), errors.toList())
        assertEquals(listOf(500L, 1_000L), sleeps.take(2), "full jitter up to base × 2^attempt")
    }

    @Test
    fun aRefusalIsFinalAndCarriesTheGatewayCode() = runBlocking {
        val body = """{"responseStatus":{"errorCode":"AiChatChannelRefused","message":"Not your channel."}}"""
        val connector = FakeConnector(listOf(FakeConnector.Status(403, body)))
        val statuses = Collections.synchronizedList(mutableListOf<RealtimeStatus>())
        val realtime = client(connector, channels = listOf("ai-chat:pr_x:usr_other"))
        realtime.onStatus { statuses.add(it) }

        val error = assertFailsWith<NorbixError> { realtime.connect() }
        assertEquals(403, error.status)
        assertEquals("AiChatChannelRefused", error.code)
        delay(50)
        assertEquals(1, connector.opened.size, "never retried")
        assertEquals(listOf(RealtimeStatus.CONNECTING, RealtimeStatus.REFUSED), statuses.toList())
        assertEquals("https://pr-x.api.norbix.ai/event-stream?channels=ai-chat:pr_x:usr_other", connector.opened.single().url)
    }

    @Test
    fun heartbeatsAtTheAskedIntervalAndReopensWhenTheGatewayForgetsTheSubscription() = runBlocking {
        val connector = FakeConnector(
            listOf(FakeConnector.Open(listOf("${Golden.ON_CONNECT}\n\n")), FakeConnector.Open(emptyList())),
            sendStatuses = listOf(200, 404),
        )
        val realtime = client(connector)
        realtime.connect()
        waitUntil { connector.opened.size == 2 }
        realtime.close()

        val beats = connector.sent.filter { it.url.contains("/event-heartbeat") }
        assertTrue(beats.size >= 2)
        assertEquals("POST", beats.first().method)
        assertTrue(beats.first().url.endsWith("/event-heartbeat?id=sub-1"))
        assertTrue(5_000L in sleeps, "heartbeatIntervalMs 5000 → every 5 s")
        assertEquals(2, connector.opened.size, "a 404 heartbeat opens a new stream")
    }

    @Test
    fun closeUnregistersTheSubscription() = runBlocking {
        val connector = FakeConnector(listOf(FakeConnector.Open(listOf("${Golden.ON_CONNECT}\n\n"))))
        val realtime = client(connector)
        realtime.connect()
        delay(30)
        realtime.close()
        waitUntil { connector.sent.any { it.url.contains("/event-unregister") } }
        assertTrue(connector.sent.first { it.url.contains("/event-unregister") }.url.endsWith("?id=sub-1"))
    }

    @Test
    fun theStreamRequestAsksForEvents() = runBlocking {
        val connector = FakeConnector(listOf(FakeConnector.Open(emptyList())))
        val realtime = client(connector, channels = listOf(NorbixRealtimeChannels.inApp("pr_x")))
        realtime.connect()
        realtime.close()
        val sent = connector.opened.single()
        assertEquals("https://pr-x.api.norbix.ai/event-stream?channels=project:pr_x:inapp", sent.url)
        assertEquals("text/event-stream", sent.header("Accept"))
        assertEquals("Bearer token-1", sent.header("Authorization"))
    }
}

class RealtimeRequestTest {
    @Test
    fun theStreamUsesTheProjectHostAndTheCurrentSession() {
        val api = NorbixApi(
            projectId = "pr_5XvmrTA6JVggZdmEE5bGdm",
            bearerToken = "old-token",
            env = "TEST",
            region = "nb-eu-germany",
        )
        api.setBearerToken("renewed-token")
        val request = api.transport.realtimeRequest("/event-stream", query = listOf("channels" to "project:pr_x:inapp"))
        assertEquals("https://pr-022c4aca9f9e4df787ab0a20c83c44b6.api.norbix.ai/event-stream?channels=project%3Apr_x%3Ainapp", request.url)
        assertEquals("Bearer renewed-token", request.header("Authorization"))
        assertEquals("pr_5XvmrTA6JVggZdmEE5bGdm", request.header("norbix-project-id"))
        assertEquals("TEST", request.header("norbix-env"))
        assertEquals("nb-eu-germany", request.header("nb-region"))
    }

    @Test
    fun noSessionNoStream() {
        val api = NorbixApi(projectId = "pr_5XvmrTA6JVggZdmEE5bGdm", apiKey = null, bearerToken = null)
        val realtime = api.realtime() // building it needs no session
        val error = assertFailsWith<NorbixError> { runBlocking { realtime.connect() } }
        assertEquals("NORBIX_NOT_AUTHENTICATED", error.code)
        assertEquals(RealtimeStatus.REFUSED, realtime.status.value, "final, not retried")
    }
}
