package ai.norbix.sdk.core

import java.time.Duration
import java.time.Instant
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

/**
 * The gateway's code for a password sign-in refused because the login's
 * e-mail address is not verified yet, while the project blocks sign-in until
 * it is (HTTP 401). Show "check your inbox" and offer
 * `api.membership.resendEmailAddressVerification(mapOf("email" to …))`.
 */
const val EMAIL_NOT_VERIFIED_ERROR_CODE: String = "CM-ERRORS-MEMBERSHIP-USERS-052"

/**
 * `true` when [error] is the "e-mail not verified" sign-in refusal
 * ([EMAIL_NOT_VERIFIED_ERROR_CODE]): a [NorbixError] whose own code, or the
 * code of any error in its list, is that code.
 */
fun isEmailNotVerifiedError(error: Throwable?): Boolean {
    val norbix = error as? NorbixError ?: return false
    if (norbix.code == EMAIL_NOT_VERIFIED_ERROR_CODE) return true
    return norbix.errors.any { it.errorCode == EMAIL_NOT_VERIFIED_ERROR_CODE }
}

/**
 * The answers of the second sign-in step of a project that asks for an
 * e-mailed code after the password (project setting `RequireSignInEmailCode`).
 * All are HTTP 401 on the password sign-in; see [NorbixSignInCodeError].
 */
const val SIGN_IN_CODE_NEEDED_ERROR_CODE: String = "CM-ERRORS-MEMBERSHIP-USERS-055"
const val SIGN_IN_CODE_WRONG_ERROR_CODE: String = "CM-ERRORS-MEMBERSHIP-USERS-056"
const val SIGN_IN_CODE_LOCKED_ERROR_CODE: String = "CM-ERRORS-MEMBERSHIP-USERS-057"
const val SIGN_IN_CODE_TOO_MANY_ERROR_CODE: String = "CM-ERRORS-MEMBERSHIP-USERS-058"
const val SIGN_IN_CODE_CANNOT_SEND_ERROR_CODE: String = "CM-ERRORS-MEMBERSHIP-USERS-059"

/** What the second sign-in step said. [errorCode] is the gateway's code for it. */
enum class SignInCodeKind(val errorCode: String) {
    /**
     * The password was right, a 6-digit code was e-mailed, nobody is signed
     * in yet. Ask for the code and send the same user name and password again
     * with `signInCode`. The same request without a code sends a new one (not
     * within 30 seconds of the last).
     */
    CODE_NEEDED(SIGN_IN_CODE_NEEDED_ERROR_CODE),

    /** The code is wrong, used or older than 10 minutes. Let the user type again. */
    WRONG_CODE(SIGN_IN_CODE_WRONG_ERROR_CODE),

    /** Five wrong codes: code sign-in is locked for 30 minutes. */
    LOCKED(SIGN_IN_CODE_LOCKED_ERROR_CODE),

    /** Five codes were sent within 30 minutes; wait before asking for another. */
    TOO_MANY_CODES(SIGN_IN_CODE_TOO_MANY_ERROR_CODE),

    /** The project cannot send the e-mail right now. */
    CANNOT_SEND(SIGN_IN_CODE_CANNOT_SEND_ERROR_CODE),
    ;

    companion object {
        /** The kind a gateway code names, or `null` for any other code. */
        @JvmStatic
        fun of(errorCode: String?): SignInCodeKind? = entries.firstOrNull { it.errorCode == errorCode }
    }
}

/**
 * `true` when [error] is an answer of the second sign-in step
 * ([NorbixSignInCodeError]). Kotlin can also write `error is NorbixSignInCodeError`.
 */
fun isSignInCodeError(error: Throwable?): Boolean = error is NorbixSignInCodeError

/** One error inside the gateway's `responseStatus.errors` list. */
data class NorbixErrorItem(
    /** The gateway's own code, e.g. `CM-ERRORS-FILES-016`. */
    val errorCode: String? = null,
    /** The gateway's own text. */
    val message: String? = null,
    /** The request field the error is about, when it is about one. */
    val fieldName: String? = null,
    /** Extra values the gateway attached to this error. */
    val context: Map<String, Any?> = emptyMap(),
)

open class NorbixError @JvmOverloads constructor(
    val code: String = "NORBIX_ERROR",
    val status: Int = 0,
    override val message: String,
    val details: Map<String, Any?> = emptyMap(),
    /** Every error the gateway sent, in the order it sent them. */
    val errors: List<NorbixErrorItem> = emptyList(),
    /** The answer exactly as it arrived, for whoever needs the rest of it. */
    val body: Any? = null,
    /**
     * Seconds to wait before sending again, from the answer's `Retry-After`
     * header: the number itself, or the seconds until the HTTP date it names
     * (never below 0). `null` when the header is absent or unreadable. A 429
     * `CM-ERRORS-LOGGING-003` from `writeLogs` carries it.
     */
    val retryAfterSeconds: Int? = null,
) : RuntimeException("$code ($status): $message") {

    /** Same value as [status]. The name every Norbix SDK uses for it. */
    val httpStatus: Int get() = status

    /** Same value as [code]. The name every Norbix SDK uses for it. */
    val errorCode: String get() = code

    companion object {
        /**
         * Build the error a gateway answer describes.
         *
         * The gateway puts its message and its error code inside
         * `responseStatus.errors[]`, not at the top of the block, so that list
         * is read first: the first entry gives the message and the code, and
         * every entry is kept in [errors]. Only when the body has no
         * `responseStatus` are the top-level `message` and `errorCode` read.
         * `Request failed (HTTP N)` is the last fallback, used when the body
         * says nothing at all — a 500 page that is not JSON, say.
         * [retryAfterSeconds] is the answer's `Retry-After`, read by
         * [retryAfterSecondsOf].
         */
        @JvmStatic
        @JvmOverloads
        fun fromBody(
            status: Int,
            parsed: Map<String, Any?>,
            raw: Any? = null,
            retryAfterSeconds: Int? = null,
        ): NorbixError {
            // `source` is responseStatus when the body has one, the body itself
            // when it has none — so the top-level fields are read only then.
            val source = responseStatusOf(parsed) ?: parsed

            val items = itemsOf(source["errors"])
            val first = items.firstOrNull { it.message != null || it.errorCode != null }

            val message = first?.message
                ?: text(source["message"])
                ?: "Request failed (HTTP $status)"
            // Callers switch on `code`, so it is never left empty; the
            // gateway's own code wins whenever the gateway sent one.
            val code = first?.errorCode
                ?: text(source["errorCode"])
                ?: "HTTP_$status"

            // The second sign-in step (an e-mailed code after the password)
            // answers 401 with one of five codes: a typed error, still a NorbixError.
            val kind = if (status == 401) {
                (listOf(code) + items.map { it.errorCode }).firstNotNullOfOrNull { SignInCodeKind.of(it) }
            } else {
                null
            }
            if (kind != null) {
                // `method` / `sentTo` travel in `responseStatus.meta`; an
                // error's own `context` is read too, the top level wins.
                @Suppress("UNCHECKED_CAST")
                val top = source["meta"] as? Map<String, Any?> ?: emptyMap()
                val meta = (items.firstOrNull { it.context.isNotEmpty() }?.context ?: emptyMap()) + top
                return NorbixSignInCodeError(
                    kind = kind,
                    method = text(meta["method"]),
                    sentTo = text(meta["sentTo"]),
                    code = code,
                    status = status,
                    message = message,
                    details = parsed,
                    errors = items,
                    body = raw ?: parsed,
                    retryAfterSeconds = retryAfterSeconds,
                )
            }

            return NorbixError(
                code = code,
                status = status,
                message = message,
                details = parsed,
                errors = items,
                body = raw ?: parsed,
                retryAfterSeconds = retryAfterSeconds,
            )
        }

        /**
         * A `Retry-After` header value as whole seconds: the number itself, or
         * the seconds from [now] until the HTTP date it names (never below 0).
         * `null` when the value is absent or unreadable.
         */
        @JvmStatic
        @JvmOverloads
        fun retryAfterSecondsOf(value: String?, now: Instant = Instant.now()): Int? {
            val text = value?.trim()?.takeIf { it.isNotEmpty() } ?: return null
            val number = text.toDoubleOrNull()
            if (number != null) {
                if (number.isNaN() || number < 0 || number > Int.MAX_VALUE) return null
                return kotlin.math.ceil(number).toInt()
            }
            return try {
                val at = ZonedDateTime.parse(text, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant()
                val millis = Duration.between(now, at).toMillis()
                maxOf(0, kotlin.math.ceil(millis / 1000.0).toInt())
            } catch (ex: DateTimeParseException) {
                null
            }
        }

        /**
         * `true` when the body carries `responseStatus.isSuccess == false`.
         *
         * The gateway answers a business refusal — an unknown id, a rule that
         * says no — with HTTP 200 and that flag. Without this check the SDK
         * would hand such an answer back as a value and the caller would carry
         * on as if the call had worked (10b-files, issue #67).
         */
        @JvmStatic
        fun saysItFailed(parsed: Any?): Boolean {
            @Suppress("UNCHECKED_CAST")
            val body = parsed as? Map<String, Any?> ?: return false
            val status = responseStatusOf(body) ?: return false
            for (key in listOf("isSuccess", "IsSuccess")) {
                if (status.containsKey(key)) return status[key] == false
            }
            return false
        }

        /** The `responseStatus` block of a body, whatever the casing of the key. */
        private fun responseStatusOf(body: Map<String, Any?>): Map<String, Any?>? {
            for (key in listOf("responseStatus", "ResponseStatus")) {
                @Suppress("UNCHECKED_CAST")
                val value = body[key] as? Map<String, Any?>
                if (value != null) return value
            }
            return null
        }

        private fun itemsOf(value: Any?): List<NorbixErrorItem> {
            val list = value as? List<*> ?: return emptyList()
            return list.mapNotNull { entry ->
                @Suppress("UNCHECKED_CAST")
                val map = entry as? Map<String, Any?> ?: return@mapNotNull null
                @Suppress("UNCHECKED_CAST")
                val context = map["context"] as? Map<String, Any?> ?: emptyMap()
                NorbixErrorItem(
                    errorCode = text(map["errorCode"]),
                    message = text(map["message"]),
                    fieldName = text(map["fieldName"]),
                    context = context,
                )
            }
        }

        private fun text(value: Any?): String? =
            (value as? String)?.takeIf { it.isNotEmpty() }
    }
}

/**
 * A password sign-in (`api.login`, `api.auth.authenticate`) stopped at the
 * second step: the project asks for an e-mailed 6-digit code after the
 * password. It is still a [NorbixError] (HTTP 401), so older `catch` blocks
 * keep working; [kind] says which answer it is. For
 * [SignInCodeKind.CODE_NEEDED], [method] is how the code travels (`EmailCode`)
 * and [sentTo] is the masked address (`to•••@example.com`) to show the user.
 *
 * The SDK never keeps the password: the app holds it in memory until the code
 * is typed, then sends the same user name and password again with the code.
 */
class NorbixSignInCodeError @JvmOverloads constructor(
    val kind: SignInCodeKind,
    /** How the code travels. `EmailCode` today. Set for [SignInCodeKind.CODE_NEEDED]. */
    val method: String? = null,
    /** The masked address the code went to. Set for [SignInCodeKind.CODE_NEEDED]. */
    val sentTo: String? = null,
    code: String = kind.errorCode,
    status: Int = 401,
    message: String,
    details: Map<String, Any?> = emptyMap(),
    errors: List<NorbixErrorItem> = emptyList(),
    body: Any? = null,
    retryAfterSeconds: Int? = null,
) : NorbixError(
    code = code,
    status = status,
    message = message,
    details = details,
    errors = errors,
    body = body,
    retryAfterSeconds = retryAfterSeconds,
)
