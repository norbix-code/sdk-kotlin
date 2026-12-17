package ai.norbix.sdk.core.realtime

import com.google.gson.Gson
import kotlin.math.min
import kotlin.math.pow

/**
 * One realtime event, as the gateway sends it to an app user (its
 * `RealtimeEnvelope`). A workflow `sse.publish` step sends:
 *
 * ```json
 * { "channel": "inapp", "eventName": "picture.progress", "projectId": "pr_…",
 *   "notificationId": null, "createdAtUtc": "2026-12-17T10:00:00.0000000Z",
 *   "payload": { "type": "event",
 *                "data": { "workflowId": "wf_…", "runId": "wfr_…", "stepId": "progress",
 *                          "pictureId": "pic-7", "percent": "40" } } }
 * ```
 */
data class NorbixRealtimeEvent(
    /** The event name (`eventName`), e.g. `picture.progress`; a workflow step with none sends `workflow.step.{stepId}`. */
    val name: String,
    /** The channel family: `inapp` for events sent to a user or to everyone. */
    val channel: String = "inapp",
    val projectId: String = "",
    /** Set when the event was also stored in the user's inbox (`persist`). */
    val notificationId: String? = null,
    /** When the gateway sent it, ISO-8601 text. */
    val createdAt: String = "",
    /** `payload.type` (`event` unless the sender set `payloadType`). */
    val type: String? = null,
    /**
     * The values: `payload.data` (workflow / trigger events: the mapped tokens,
     * plus `workflowId`, `runId`, `stepId` or `sourceEvent`), or the payload's
     * own fields for typed payloads with no `data`. Mapped token values are text.
     */
    val data: Map<String, Any?> = emptyMap(),
    /** The whole payload as sent. */
    val payload: Map<String, Any?>? = null,
) {
    /** `data[key]` as text (numbers and booleans written out), or `null`. */
    fun string(key: String): String? = when (val v = data[key]) {
        null -> null
        is String -> v
        is Double -> if (v % 1.0 == 0.0 && kotlin.math.abs(v) < 1e15) v.toLong().toString() else v.toString()
        else -> v.toString()
    }

    /** Decodes [data] into your own class with Gson. */
    fun <T> decode(type: Class<T>, gson: Gson = Gson()): T = gson.fromJson(gson.toJsonTree(data), type)

    companion object {
        /** Reads an envelope; `null` when it has no `eventName`. */
        @JvmStatic
        fun fromEnvelope(envelope: Any?): NorbixRealtimeEvent? {
            val o = envelope as? Map<*, *> ?: return null
            val name = o["eventName"] as? String ?: return null
            @Suppress("UNCHECKED_CAST")
            val payload = o["payload"] as? Map<String, Any?>
            @Suppress("UNCHECKED_CAST")
            val data = (payload?.get("data") as? Map<String, Any?>)
                ?: payload?.filterKeys { it != "type" }
                ?: emptyMap()
            return NorbixRealtimeEvent(
                name = name,
                channel = o["channel"] as? String ?: "",
                projectId = o["projectId"] as? String ?: "",
                notificationId = o["notificationId"] as? String,
                createdAt = o["createdAtUtc"]?.toString() ?: "",
                type = payload?.get("type") as? String,
                data = data,
                payload = payload,
            )
        }
    }
}

/** Decodes [NorbixRealtimeEvent.data] into [T]. */
inline fun <reified T> NorbixRealtimeEvent.decode(gson: Gson = Gson()): T = decode(T::class.java, gson)

/** Connection state of [NorbixRealtimeClient]. */
enum class RealtimeStatus {
    CONNECTING,
    OPEN,
    RECONNECTING,

    /** The gateway answered 401 / 403 / 404 on connect: the client stops and does not reconnect. */
    REFUSED,
    CLOSED,
}

/** Reconnect backoff: exponential with full jitter. */
data class RealtimeReconnect(
    val enabled: Boolean = true,
    val baseDelayMs: Long = 500,
    val maxDelayMs: Long = 10_000,
) {
    /** The longest wait before attempt [attempt] (0-based). */
    fun ceilingMs(attempt: Int): Long =
        min(maxDelayMs.toDouble(), baseDelayMs * 2.0.pow(min(attempt, 30))).toLong()
}

/** Channel names the gateway authorizes (`project:{projectId}:{family}`). */
object NorbixRealtimeChannels {
    /** `project:{projectId}:inapp` — events a workflow or trigger sends to everyone (`ToAll`). Events for one user need no channel. */
    @JvmStatic
    fun inApp(projectId: String): String = "project:$projectId:inapp"

    @JvmStatic
    fun project(projectId: String, family: String): String = "project:$projectId:$family"

    /** `ai-chat:{projectId}:{authId}` — the signed-in user's own AI chat channel. */
    @JvmStatic
    fun aiChat(projectId: String, authId: String): String = "ai-chat:$projectId:$authId"
}

/** A request for a realtime route, built from the client's config (credentials, host, headers). */
data class RealtimeRequest(val url: String, val method: String, val headers: List<Pair<String, String>>) {
    fun header(name: String): String? = headers.lastOrNull { it.first.equals(name, ignoreCase = true) }?.second
    fun withHeader(name: String, value: String): RealtimeRequest =
        copy(headers = headers.filterNot { it.first.equals(name, ignoreCase = true) } + (name to value))
}
