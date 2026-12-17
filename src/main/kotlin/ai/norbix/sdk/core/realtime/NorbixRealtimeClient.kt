package ai.norbix.sdk.core.realtime

import ai.norbix.sdk.core.NorbixError
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.IOException
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.ConcurrentHashMap
import kotlin.random.Random

/** Builds a request for a realtime route from the client's current config. */
fun interface RealtimeRequestFactory {
    fun build(path: String, method: String, query: List<Pair<String, String>>): RealtimeRequest
}

/**
 * Receives realtime events over Server-Sent Events: what a workflow
 * `sse.publish` step or a trigger's SSE action sends to the signed-in user.
 *
 * ```kotlin
 * val realtime = norbix.realtime()                 // the signed-in user's own events
 * realtime.on("picture.progress") { event -> println(event.string("percent")) }
 * realtime.connect()                               // suspends until the stream is open
 * // …
 * realtime.close()
 * ```
 *
 * Or as a Flow (Compose: `collectAsState`):
 *
 * ```kotlin
 * realtime.events.filter { it.name == "picture.progress" }.collect { … }
 * ```
 *
 * - Events for one user (`ToCurrentUser`, `ToSpecifiedUsers`) need no
 *   channel; add [NorbixRealtimeChannels.inApp] to also get `ToAll` events.
 * - The client keeps the subscription alive (the gateway drops one that sends
 *   no heartbeat for 30 s) and reconnects with backoff. A 401 / 403 / 404 on
 *   connect is final: status [RealtimeStatus.REFUSED], [connect] throws a
 *   [NorbixError] with the gateway's code, no retry.
 * - No replay: read the current state once the status is [RealtimeStatus.OPEN].
 * - Handlers run on the client's scope (an IO thread by default): switch to the
 *   main thread for UI work, or collect [events] where you need them.
 */
class NorbixRealtimeClient @JvmOverloads constructor(
    private val requests: RealtimeRequestFactory,
    val channels: List<String> = emptyList(),
    val reconnect: RealtimeReconnect = RealtimeReconnect(),
    private val connector: SseConnector = OkHttpSseConnector(),
    private val scope: CoroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.IO),
    private val sleep: suspend (Long) -> Unit = { delay(it) },
    private val random: (Long) -> Long = { if (it <= 0) 0 else Random.nextLong(it + 1) },
) : AutoCloseable {
    private val handlers = CopyOnWriteArrayList<(NorbixRealtimeEvent) -> Unit>()
    private val named = ConcurrentHashMap<String, CopyOnWriteArrayList<(NorbixRealtimeEvent) -> Unit>>()
    private val statusHandlers = CopyOnWriteArrayList<(RealtimeStatus) -> Unit>()
    private val errorHandlers = CopyOnWriteArrayList<(Throwable) -> Unit>()

    private val _events = MutableSharedFlow<NorbixRealtimeEvent>(extraBufferCapacity = 256)
    private val _status = MutableStateFlow(RealtimeStatus.CLOSED)

    /** Every event, as a hot Flow. */
    val events: SharedFlow<NorbixRealtimeEvent> = _events.asSharedFlow()

    /** The connection state. */
    val status: StateFlow<RealtimeStatus> = _status.asStateFlow()

    private val lock = Any()
    @Volatile private var closed = true
    private var loop: Job? = null
    private var heartbeat: Job? = null
    private var current: SseResponse? = null
    private var subscriptionId: String? = null
    private var lastEventId: String? = null
    private var attempt = 0
    private var firstOpen = CompletableDeferred<Unit>()

    /** Every event, whatever its name. */
    fun onMessage(handler: (NorbixRealtimeEvent) -> Unit): NorbixRealtimeClient = apply { handlers.add(handler) }

    /** Events with one name, e.g. `picture.progress`. */
    fun on(eventName: String, handler: (NorbixRealtimeEvent) -> Unit): NorbixRealtimeClient = apply {
        named.getOrPut(eventName) { CopyOnWriteArrayList() }.add(handler)
    }

    /** Events of the `inapp` channel family (everything a workflow or trigger sends). */
    fun onInApp(handler: (NorbixRealtimeEvent) -> Unit): NorbixRealtimeClient =
        onMessage { if (it.channel == "inapp") handler(it) }

    /** Connection state changes. */
    fun onStatus(handler: (RealtimeStatus) -> Unit): NorbixRealtimeClient = apply { statusHandlers.add(handler) }

    /** Each failed attempt (before a reconnect) and a refusal. */
    fun onError(handler: (Throwable) -> Unit): NorbixRealtimeClient = apply { errorHandlers.add(handler) }

    /**
     * Opens the stream and suspends until it is open; it then keeps running
     * (and reconnecting) until [close]. Throws, without retry, when the gateway
     * refuses the subscription (401 / 403 / 404) before it opened, and with the
     * first error when reconnect is off. [close] before it opened makes it return.
     */
    suspend fun connect() {
        start().await()
    }

    /**
     * Starts the stream without suspending (Java, or Android code with no
     * coroutine at hand). The result completes when it is open, or with the
     * refusal.
     */
    fun start(): CompletableDeferred<Unit> {
        synchronized(lock) {
            if (loop?.isActive == true && !closed) return firstOpen
            closed = false
            attempt = 0
            firstOpen = CompletableDeferred()
            loop = scope.launch { runLoop() }
            return firstOpen
        }
    }

    /** Stops the stream for good (no reconnect) and tells the gateway. */
    override fun close() {
        val (job, stream, id) = synchronized(lock) {
            closed = true
            val r = Triple(loop, current, subscriptionId)
            current = null
            subscriptionId = null
            r
        }
        stopHeartbeat()
        stream?.cancel()
        job?.cancel()
        if (id != null) {
            val request = runCatching { requests.build("/event-unregister", "POST", listOf("id" to id)) }.getOrNull()
            if (request != null) scope.launch { runCatching { connector.send(request) } }
        }
        setStatus(RealtimeStatus.CLOSED)
        firstOpen.complete(Unit)
    }

    private suspend fun runLoop() {
        while (!closed) {
            setStatus(if (attempt == 0) RealtimeStatus.CONNECTING else RealtimeStatus.RECONNECTING)
            try {
                readOnce()
            } catch (e: CancellationException) {
                if (closed) return
                // our own cancel after a failed heartbeat: a restart, not an error
            } catch (e: Throwable) {
                if (closed) return
                errorHandlers.forEach { runCatching { it(e) } }
                if (e is NorbixError && (e.status in REFUSALS || e.code == "NORBIX_NOT_AUTHENTICATED")) {
                    // Refused (or no session to send): a retry repeats the same answer.
                    closed = true
                    stopHeartbeat()
                    setStatus(RealtimeStatus.REFUSED)
                    firstOpen.completeExceptionally(e)
                    return
                }
                if (!reconnect.enabled) firstOpen.completeExceptionally(e)
            }
            stopHeartbeat()
            synchronized(lock) { current = null; subscriptionId = null }
            if (closed) return
            if (!reconnect.enabled) {
                closed = true
                setStatus(RealtimeStatus.CLOSED)
                firstOpen.completeExceptionally(NorbixError(code = "NORBIX_REALTIME_ENDED", message = "The realtime stream ended before it opened."))
                return
            }
            sleep(random(reconnect.ceilingMs(attempt)))
            attempt++
        }
    }

    private suspend fun readOnce() {
        val query = if (channels.isEmpty()) emptyList() else listOf("channels" to channels.joinToString(","))
        var request = requests.build("/event-stream", "GET", query)
            .withHeader("Accept", "text/event-stream")
            .withHeader("Cache-Control", "no-cache")
        lastEventId?.let { request = request.withHeader("Last-Event-Id", it) }

        val response = connector.open(request)
        synchronized(lock) {
            if (closed) {
                response.cancel()
                return
            }
            current = response
        }
        val buffer = ByteArray(8 * 1024)
        if (response.status !in 200..299) {
            val body = java.io.ByteArrayOutputStream()
            try {
                while (true) {
                    val n = response.read(buffer)
                    if (n < 0) break
                    body.write(buffer, 0, n)
                }
            } catch (_: IOException) {
            }
            response.cancel()
            throw errorOf(response.status, body.toString(Charsets.UTF_8.name()))
        }

        attempt = 0
        setStatus(RealtimeStatus.OPEN)
        firstOpen.complete(Unit)

        val parser = SseLineParser()
        while (true) {
            val n = response.read(buffer)
            if (n < 0) break
            parser.feed(buffer, n).forEach { dispatch(it) }
        }
        parser.finish().forEach { dispatch(it) }
    }

    internal fun dispatch(message: SseMessage) {
        message.id?.let { lastEventId = it }
        val frame = parseSseFrame(message) ?: return
        if (frame.command == "onConnect") {
            startHeartbeat(frame.body as? Map<*, *> ?: return)
            return
        }
        val event = NorbixRealtimeEvent.fromEnvelope(frame.body) ?: return
        handlers.forEach { runCatching { it(event) } }
        named[event.name]?.forEach { runCatching { it(event) } }
        _events.tryEmit(event)
    }

    private fun startHeartbeat(connectArgs: Map<*, *>) {
        stopHeartbeat()
        val id = connectArgs["id"]?.toString()?.takeIf { it.isNotEmpty() } ?: return
        val asked = connectArgs["heartbeatIntervalMs"]?.toString()?.toDoubleOrNull() ?: 0.0
        val intervalMs = if (asked > 0) asked.toLong() else DEFAULT_HEARTBEAT_MS
        val job = scope.launch {
            while (isActive) {
                sleep(intervalMs)
                try {
                    val status = connector.send(requests.build("/event-heartbeat", "POST", listOf("id" to id)))
                    if (status !in 200..299) {
                        // The gateway no longer knows this subscription: open a new one.
                        synchronized(lock) { current }?.cancel()
                        return@launch
                    }
                } catch (e: CancellationException) {
                    throw e
                } catch (_: Exception) {
                    // a missed heartbeat is retried at the next tick
                }
            }
        }
        synchronized(lock) {
            subscriptionId = id
            heartbeat = job
        }
    }

    private fun stopHeartbeat() {
        val job = synchronized(lock) { heartbeat.also { heartbeat = null } }
        job?.cancel()
    }

    private fun setStatus(s: RealtimeStatus) {
        _status.value = s
        statusHandlers.forEach { runCatching { it(s) } }
    }

    private companion object {
        const val DEFAULT_HEARTBEAT_MS = 5_000L
        val REFUSALS = setOf(401, 403, 404)
        val gson = Gson()
        val mapType = object : TypeToken<Map<String, Any?>>() {}.type

        fun errorOf(status: Int, body: String): NorbixError {
            val parsed: Map<String, Any?>? = try {
                gson.fromJson(body, mapType)
            } catch (_: Exception) {
                null
            }
            return if (parsed != null) {
                NorbixError.fromBody(status, parsed, body)
            } else {
                NorbixError(code = "HTTP_$status", status = status, message = "Request failed (HTTP $status)", body = body)
            }
        }
    }
}
