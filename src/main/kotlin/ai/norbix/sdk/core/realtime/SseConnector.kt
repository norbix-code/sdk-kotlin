package ai.norbix.sdk.core.realtime

import ai.norbix.sdk.core.Transport
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runInterruptible
import kotlinx.coroutines.suspendCancellableCoroutine
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import java.io.IOException
import java.util.concurrent.TimeUnit
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

/** An open stream: its HTTP status and a way to read its body. */
interface SseResponse {
    val status: Int

    /** Reads the next bytes into [buffer]; -1 at the end. Blocks until data arrives. */
    suspend fun read(buffer: ByteArray): Int

    /** Stops the request (a pending [read] ends). */
    fun cancel()
}

/** The network seam of [NorbixRealtimeClient]: opens the event stream and sends the small heartbeat / unregister calls. */
interface SseConnector {
    /** Opens [request]; returns once the response headers arrived. */
    suspend fun open(request: RealtimeRequest): SseResponse

    /** A short call (heartbeat, unregister); returns the HTTP status. */
    suspend fun send(request: RealtimeRequest): Int
}

/**
 * OkHttp implementation. The stream has no read or call timeout (the gateway
 * sends keep-alives and the client reconnects); short calls keep OkHttp's.
 * Shares the SDK's connection pool.
 */
class OkHttpSseConnector internal constructor(base: OkHttpClient) : SseConnector {
    constructor() : this(Transport.sharedClient)

    private val streaming = base.newBuilder()
        .readTimeout(0, TimeUnit.MILLISECONDS)
        .callTimeout(0, TimeUnit.MILLISECONDS)
        .build()
    private val short = base.newBuilder().callTimeout(30, TimeUnit.SECONDS).build()

    override suspend fun open(request: RealtimeRequest): SseResponse {
        val call = streaming.newCall(request.toOkHttp())
        val response = call.await()
        val source = response.body?.source()
        return object : SseResponse {
            override val status: Int = response.code

            override suspend fun read(buffer: ByteArray): Int {
                val s = source ?: return -1
                return try {
                    runInterruptible(Dispatchers.IO) { s.read(buffer) }
                } catch (e: IOException) {
                    if (call.isCanceled()) -1 else throw e
                }
            }

            override fun cancel() {
                call.cancel()
                response.close()
            }
        }
    }

    override suspend fun send(request: RealtimeRequest): Int =
        short.newCall(request.toOkHttp()).await().use { it.code }

    private fun RealtimeRequest.toOkHttp(): Request {
        val builder = Request.Builder().url(url)
        headers.forEach { (k, v) -> builder.addHeader(k, v) }
        if (method == "POST") builder.post(ByteArray(0).toRequestBody()) else builder.get()
        return builder.build()
    }

    private suspend fun Call.await(): Response = suspendCancellableCoroutine { cont ->
        cont.invokeOnCancellation { cancel() }
        enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                if (cont.isActive) cont.resumeWithException(e)
            }

            override fun onResponse(call: Call, response: Response) {
                if (cont.isActive) cont.resume(response) else response.close()
            }
        })
    }
}
