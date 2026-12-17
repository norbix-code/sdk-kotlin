package ai.norbix.sdk.core.realtime

import com.google.gson.Gson
import com.google.gson.JsonParser
import com.google.gson.Strictness
import com.google.gson.stream.JsonReader
import com.google.gson.stream.JsonToken
import java.io.StringReader
import com.google.gson.reflect.TypeToken
import java.io.ByteArrayOutputStream

/** One Server-Sent Events message: the `event:` field ("message" when absent), the joined `data:` lines and the last `id:`. */
data class SseMessage(val event: String = "message", val data: String, val id: String? = null)

/**
 * Incremental SSE wire parser: feed it bytes as they arrive, it returns the
 * complete messages. Handles LF, CRLF and CR line ends (also a CRLF split
 * across two chunks), comment lines (`:` — the gateway's keep-alives),
 * multi-line `data:` (joined with "\n") and the one space after a colon.
 * `retry:` is ignored: the client owns its reconnect policy.
 */
class SseLineParser {
    private val buffer = ByteArrayOutputStream()
    private var heldCr = false
    private var event = "message"
    private val dataLines = mutableListOf<String>()
    private var lastId: String? = null

    /** Feeds one chunk; returns the messages it completed. */
    fun feed(chunk: ByteArray, length: Int = chunk.size): List<SseMessage> {
        val out = mutableListOf<SseMessage>()
        for (i in 0 until length) {
            val b = chunk[i]
            if (heldCr) {
                heldCr = false
                if (b == LF) continue // CRLF: the LF ends the line the CR already ended
            }
            when (b) {
                LF -> line(out)
                CR -> { line(out); heldCr = true }
                else -> buffer.write(b.toInt())
            }
        }
        return out
    }

    /** Ends the stream: a last line without a line end is still read. */
    fun finish(): List<SseMessage> {
        val out = mutableListOf<SseMessage>()
        if (buffer.size() > 0) line(out)
        return out
    }

    private fun line(out: MutableList<SseMessage>) {
        val text = buffer.toString(Charsets.UTF_8.name())
        buffer.reset()
        if (text.isEmpty()) {
            dispatch(out)
            return
        }
        if (text.startsWith(":")) return
        val colon = text.indexOf(':')
        val field = if (colon < 0) text else text.substring(0, colon)
        var value = if (colon < 0) "" else text.substring(colon + 1)
        if (value.startsWith(" ")) value = value.substring(1)
        when (field) {
            "event" -> event = value
            "data" -> dataLines.add(value)
            "id" -> lastId = value
        }
    }

    private fun dispatch(out: MutableList<SseMessage>) {
        if (dataLines.isNotEmpty() || event != "message") {
            out.add(SseMessage(event, dataLines.joinToString("\n"), lastId))
        }
        event = "message"
        dataLines.clear()
    }

    private companion object {
        const val LF: Byte = 0x0A
        const val CR: Byte = 0x0D
    }
}

/** One gateway frame: the name after `cmd.` (`onConnect`, `picture.progress`, …) and the JSON body. */
data class SseFrame(val command: String?, val body: Any?)

private val gson = Gson()
private val anyType = object : TypeToken<Any?>() {}.type

/**
 * Reads one SSE message the way the gateway (ServiceStack server events)
 * writes it: `data: <selector> <json>`, where the selector is `cmd.<name>` or
 * `<channel>@cmd.<name>`. A bare JSON `data:` (selector in `event:`) is
 * accepted too. `null` when the body is not JSON.
 */
fun parseSseFrame(message: SseMessage): SseFrame? {
    val data = message.data.trimStart()
    var selector = message.event
    var json = data
    if (!data.startsWith("{") && !data.startsWith("[")) {
        val space = data.indexOf(' ')
        if (space <= 0) return null
        selector = data.substring(0, space)
        json = data.substring(space + 1)
    }
    val body: Any? = try {
        val reader = JsonReader(StringReader(json)).apply { strictness = Strictness.STRICT }
        val tree = JsonParser.parseReader(reader)
        if (reader.peek() != JsonToken.END_DOCUMENT) return null
        gson.fromJson<Any?>(tree, anyType)
    } catch (e: Exception) {
        return null
    }
    val at = selector.lastIndexOf('@')
    val cmd = if (at >= 0) selector.substring(at + 1) else selector
    return SseFrame(if (cmd.startsWith("cmd.")) cmd.removePrefix("cmd.") else null, body)
}
