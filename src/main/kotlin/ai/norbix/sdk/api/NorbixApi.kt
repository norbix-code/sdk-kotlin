package ai.norbix.sdk.api

import ai.norbix.sdk.core.ClientEnvironment
import ai.norbix.sdk.core.LoginCredentials
import ai.norbix.sdk.core.Scope
import ai.norbix.sdk.core.Transport
import ai.norbix.sdk.core.TransportConfig
import ai.norbix.sdk.core.composeRegionalUrl
import ai.norbix.sdk.core.projectApiBaseUrl
import ai.norbix.sdk.core.projectHostLabel
import ai.norbix.sdk.core.withSignInCode
import ai.norbix.sdk.core.realtime.NorbixRealtimeChannels
import ai.norbix.sdk.core.realtime.NorbixRealtimeClient
import ai.norbix.sdk.core.realtime.RealtimeReconnect

/**
 * Top-level client for the Norbix **API** plane (project-scoped data).
 *
 * Modules are exposed as flat fields, so call sites read like:
 *
 * ```kotlin
 * val api = NorbixApi(apiKey = "sk_live_xxx", projectId = "proj_123")
 * val orders = api.database.find(mapOf("collectionName" to "orders", "take" to 20))
 * val auth   = api.login(LoginCredentials("alice@team.io", "secret"))
 * ```
 *
 * Defaults connect to `https://api.norbix.ai`; there, and on any norbix.ai API
 * address written out (`https://nb-eu-germany.api.norbix.ai`), every call goes
 * to the project's own host, `https://pr-<32 hex>.api.norbix.ai` (see
 * [projectHostLabel]). Override [baseUrl] (or set the `NORBIX_API_URL` env var)
 * for an install on its own domain: a template such as
 * `https://{projectHostLabel}.api.customer.com` (the install's `/echo`
 * `apiUrlTemplate`) is filled with the project's label, while a plain address
 * such as `https://api.customer.com` or `http://localhost:5000` is used as
 * given — see [projectApiBaseUrl].
 *
 * Construction order for every option: explicit constructor argument
 * → `NORBIX_*` env var → built-in default.
 */
class NorbixApi(
    projectId: String? = null,
    apiKey: String? = null,
    bearerToken: String? = null,
    accountId: String? = null,
    env: String? = null,
    region: String? = null,
    language: String? = null,
    /** Base address; `null` (the default) reads `NORBIX_API_URL`, then [DEFAULT_BASE_URL]. */
    baseUrl: String? = null,
    /** Route version; `null` (the default) reads `NORBIX_API_VERSION`, then [DEFAULT_VERSION]. */
    version: String? = null,
    timeoutMs: Long = 30_000,
    defaultHeaders: Map<String, String> = emptyMap(),
    /** Called with a renewed bearer token (`norbix-session-token`); see [TransportConfig.onSessionToken]. */
    onSessionToken: ((String) -> Unit)? = null,
) : AutoCloseable {

    val transport: Transport
    val accessToken: AccessTokenModule
    val ai: AiModule
    val apikeys: ApikeysModule
    val auth: AuthModule
    val code: CodeModule
    val database: DatabaseModule
    val echo: EchoModule
    val files: FilesModule
    val logs: LogsModule
    val membership: MembershipModule
    val payments: PaymentsModule
    val publicProjects: PublicProjectsModule

    /** True when the client owns the base URL (the SDK default) and may compose a regional variant of it. */
    private val managedBaseUrl: Boolean

    init {
        val sysEnv = ClientEnvironment.read()
        val resolvedProject = projectId ?: sysEnv["NORBIX_PROJECT_ID"]
            ?: throw IllegalArgumentException("NorbixApi: projectId is required (pass it or set NORBIX_PROJECT_ID).")

        val resolvedRegion = (region ?: sysEnv["NORBIX_REGION"])?.takeIf { it.isNotBlank() }
        val resolvedBaseUrl = baseUrl ?: sysEnv["NORBIX_API_URL"]?.takeIf { it.isNotBlank() } ?: DEFAULT_BASE_URL
        // The regional base URL is composed only from the SDK default. Where
        // the calls go is decided per call from whichever base URL this is
        // (projectApiBaseUrl), a user-supplied one too.
        managedBaseUrl = resolvedBaseUrl == DEFAULT_BASE_URL

        transport = Transport(
            TransportConfig(
                apiKey = apiKey ?: sysEnv["NORBIX_API_KEY"],
                bearerToken = bearerToken ?: sysEnv["NORBIX_BEARER_TOKEN"],
                projectId = resolvedProject,
                accountId = accountId ?: sysEnv["NORBIX_ACCOUNT_ID"],
                env = env ?: sysEnv["NORBIX_ENV"] ?: "PROD",
                region = resolvedRegion,
                language = (language ?: sysEnv["NORBIX_LANGUAGE"])?.takeIf { it.isNotBlank() },
                baseUrl = if (managedBaseUrl) regionalBaseUrl(resolvedRegion) else resolvedBaseUrl,
                version = version ?: sysEnv["NORBIX_API_VERSION"]?.takeIf { it.isNotBlank() } ?: DEFAULT_VERSION,
                timeoutMs = timeoutMs,
                defaultHeaders = defaultHeaders,
                onSessionToken = onSessionToken,
                useProjectHost = true,
            ),
        )

        accessToken = AccessTokenModule(transport)
        ai = AiModule(transport)
        apikeys = ApikeysModule(transport)
        auth = AuthModule(transport)
        code = CodeModule(transport)
        database = DatabaseModule(transport)
        echo = EchoModule(transport)
        files = FilesModule(transport)
        logs = LogsModule(transport)
        membership = MembershipModule(transport)
        payments = PaymentsModule(transport)
        publicProjects = PublicProjectsModule(transport)
    }

    /**
     * Username/password login. On success the bearer token is stored on the
     * client. `credentials.rememberMe` (default `false`) asks for a 30-day
     * session instead of 12 hours.
     *
     * A project that asks for an e-mailed code after the password answers the
     * first call with [ai.norbix.sdk.core.NorbixSignInCodeError]
     * (`kind = CODE_NEEDED`, `sentTo`): nobody is signed in yet. Call again
     * with the same user name and password plus `credentials.signInCode`. The
     * same call without a code sends a new one. The client never keeps the
     * password.
     */
    fun login(credentials: LoginCredentials): Map<String, Any?> {
        @Suppress("UNCHECKED_CAST")
        val res = transport.send(
            path = "/auth",
            method = "POST",
            request = withSignInCode(
                mapOf(
                    "userName" to credentials.userName,
                    "password" to credentials.password,
                    "provider" to credentials.provider,
                    "rememberMe" to credentials.rememberMe,
                ),
                credentials.signInCode,
            ),
            scope = Scope.UNAUTHENTICATED,
        ) as? Map<String, Any?> ?: emptyMap()
        val token = res["bearerToken"] as? String
        if (!token.isNullOrBlank()) transport.config.bearerToken = token
        return res
    }

    /**
     * A realtime client for the signed-in user: it receives the events a
     * workflow `sse.publish` step or a trigger's SSE action sends to this user
     * (and, with [NorbixRealtimeChannels.inApp] in
     * [channels], the ones sent to everyone). It uses this client's host and
     * credentials as they are at each connect, so sign the user in first.
     *
     * ```kotlin
     * val realtime = norbix.realtime()
     * realtime.on("picture.progress") { println(it.string("percent")) }
     * realtime.connect()
     * ```
     */
    @JvmOverloads
    fun realtime(
        channels: List<String> = emptyList(),
        reconnect: RealtimeReconnect = RealtimeReconnect(),
    ): NorbixRealtimeClient = NorbixRealtimeClient(
        requests = { path, method, query -> transport.realtimeRequest(path, method, query) },
        channels = channels,
        reconnect = reconnect,
    )

    /**
     * Sign out: clears the stored bearer token. A client that held a person's
     * token does not fall back to its API key (the `apiKey` argument or
     * `NORBIX_API_KEY`): the next call that needs credentials fails with
     * `NORBIX_NOT_AUTHENTICATED`, without a request, until [login],
     * [setBearerToken] or [setApiKey]. A client that never held a token is
     * not changed.
     */
    fun logout() { transport.setBearerToken(null) }

    /** Replace the stored bearer token. `null` or blank on a client that holds a token is the same as [logout]. */
    fun setBearerToken(token: String?) { transport.setBearerToken(token) }

    /** Replace the API key. After a sign-out ([logout]) this is what makes the client use a key again. */
    fun setApiKey(apiKey: String?) { transport.setApiKey(apiKey) }
    fun setAccountId(accountId: String?) { transport.config.accountId = accountId }

    /** Switch the project environment for subsequent requests (norbix-env header). Pass "PROD"/null for production. */
    fun setEnv(env: String?) { transport.config.env = if (env.isNullOrBlank()) "PROD" else env }

    /** Current project environment the client targets (defaults to "PROD"). */
    fun getEnv(): String = transport.config.env

    /**
     * Switch the Norbix region for subsequent requests (nb-region header).
     * Pass null/blank to unset. Calls of a project keep going to the project's
     * own host, which carries no region label. On the SDK default base URL the
     * regional shared URL (used for a project id that does not decode and for
     * the sign-in link) is (re)composed under the same rule as construction; a
     * base URL the user gave is never rewritten here.
     */
    fun setRegion(region: String?) {
        val resolved = region?.takeIf { it.isNotBlank() }
        transport.config.region = resolved
        if (managedBaseUrl) transport.config.baseUrl = regionalBaseUrl(resolved)
    }

    /** Current Norbix region the client targets, or null when unset. */
    fun getRegion(): String? = transport.config.region

    /**
     * Switch the language for subsequent requests, sent as the standard
     * `Accept-Language` header (e.g. "lt" or "lt-LT, en;q=0.8"). Pass
     * null/blank to unset: no header is sent and the gateway answers in the
     * project's default language. The base URL is never touched.
     */
    fun setLanguage(language: String?) {
        transport.config.language = language?.takeIf { it.isNotBlank() }
    }

    /** Current language (`Accept-Language` value) the client asks for, or null when unset. */
    fun getLanguage(): String? = transport.config.language

    /**
     * The base URL calls go to right now: the project's own host
     * (`https://pr-<32 hex>.api.norbix.ai`, or a template filled in) where the
     * address serves one, else the base URL as given — see [projectApiBaseUrl].
     */
    fun getBaseUrl(): String = transport.requestBaseUrl()

    /** Whether the next call would carry a bearer token or an API key. False after [logout] on a client that held a person's token. */
    fun isAuthenticated(): Boolean = transport.hasCredentials()

    override fun close() { transport.close() }

    companion object {
        const val DEFAULT_BASE_URL: String = "https://api.norbix.ai"
        const val DEFAULT_VERSION: String = "v3"

        /** `https://{region}.api.norbix.ai` for a region, or the plain default when unset. */
        internal fun regionalBaseUrl(region: String?): String = composeRegionalUrl(region, DEFAULT_BASE_URL)
    }
}
