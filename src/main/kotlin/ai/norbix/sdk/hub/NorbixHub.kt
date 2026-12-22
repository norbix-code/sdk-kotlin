package ai.norbix.sdk.hub

import ai.norbix.sdk.core.ClientEnvironment
import ai.norbix.sdk.core.LoginCredentials
import ai.norbix.sdk.core.Scope
import ai.norbix.sdk.core.Transport
import ai.norbix.sdk.core.TransportConfig
import ai.norbix.sdk.core.realtime.NorbixRealtimeClient
import ai.norbix.sdk.core.realtime.RealtimeReconnect

/**
 * Top-level client for the Norbix **Hub** plane (project/account configuration).
 *
 * Modules are exposed as flat fields, so call sites read like:
 *
 * ```kotlin
 * val hub = NorbixHub(apiKey = "sk_live_xxx", projectId = "proj_123", accountId = "acc_456")
 * val schemas  = hub.database.getDatabaseSchemas()
 * val profile  = hub.account.getAccountProfile()
 * ```
 *
 * Defaults connect to `https://hub.norbix.ai`. Override [baseUrl] (or set the
 * `NORBIX_HUB_URL` env var) for a custom domain, e.g. `https://hub.norbix.isidos.lt`
 * or `http://localhost:5001`.
 *
 * Construction order for every option: explicit constructor argument
 * → `NORBIX_*` env var → built-in default.
 */
class NorbixHub(
    projectId: String? = null,
    apiKey: String? = null,
    bearerToken: String? = null,
    accountId: String? = null,
    env: String? = null,
    region: String? = null,
    language: String? = null,
    /** Base address; `null` (the default) reads `NORBIX_HUB_URL`, then [DEFAULT_BASE_URL]. */
    baseUrl: String? = null,
    /** Route version; `null` (the default) reads `NORBIX_HUB_VERSION`, then [DEFAULT_VERSION]. */
    version: String? = null,
    timeoutMs: Long = 30_000,
    defaultHeaders: Map<String, String> = emptyMap(),
    /** Called with a renewed bearer token (`norbix-session-token`); see [TransportConfig.onSessionToken]. */
    onSessionToken: ((String) -> Unit)? = null,
) : AutoCloseable {

    val transport: Transport
    val accessToken: AccessTokenModule
    val account: AccountModule
    val ai: AiModule
    val apikeys: ApikeysModule
    val auth: AuthModule
    val code: CodeModule
    val database: DatabaseModule
    val echo: EchoModule
    val email: EmailModule
    val environments: EnvironmentsModule
    val files: FilesModule
    val integrations: IntegrationsModule
    val logs: LogsModule
    val membership: MembershipModule
    val notifications: NotificationsModule
    val payments: PaymentsModule
    val regions: RegionsModule
    val scheduler: SchedulerModule
    val triggers: TriggersModule
    val webhooks: WebhooksModule

    /** True when the client owns the base URL (the SDK default) and may compose a regional variant of it. */
    private val managedBaseUrl: Boolean

    init {
        val sysEnv = ClientEnvironment.read()
        // projectId is optional: an account owner logs in and lists projects
        // before choosing one (then setProjectId). Without a project no
        // `norbix-project-id` header is sent.
        val resolvedProject = projectId ?: sysEnv["NORBIX_PROJECT_ID"] ?: ""

        val resolvedRegion = (region ?: sysEnv["NORBIX_REGION"])?.takeIf { it.isNotBlank() }
        val resolvedBaseUrl = baseUrl ?: sysEnv["NORBIX_HUB_URL"]?.takeIf { it.isNotBlank() } ?: DEFAULT_BASE_URL
        // Regional base URL is composed only from the SDK default; a
        // user-supplied custom base URL is never rewritten.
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
                version = version ?: sysEnv["NORBIX_HUB_VERSION"]?.takeIf { it.isNotBlank() } ?: DEFAULT_VERSION,
                timeoutMs = timeoutMs,
                defaultHeaders = defaultHeaders,
                onSessionToken = onSessionToken,
            ),
        )

        accessToken = AccessTokenModule(transport)
        account = AccountModule(transport)
        ai = AiModule(transport)
        apikeys = ApikeysModule(transport)
        auth = AuthModule(transport)
        code = CodeModule(transport)
        database = DatabaseModule(transport)
        echo = EchoModule(transport)
        email = EmailModule(transport)
        environments = EnvironmentsModule(transport)
        files = FilesModule(transport)
        integrations = IntegrationsModule(transport)
        logs = LogsModule(transport)
        membership = MembershipModule(transport)
        notifications = NotificationsModule(transport)
        payments = PaymentsModule(transport)
        regions = RegionsModule(transport)
        scheduler = SchedulerModule(transport)
        triggers = TriggersModule(transport)
        webhooks = WebhooksModule(transport)
    }

    /**
     * Username/password login of an account user. On success the bearer
     * token is stored on the client. `credentials.rememberMe` is for project
     * users ([ai.norbix.sdk.api.NorbixApi.login]) and is not sent here.
     */
    fun login(credentials: LoginCredentials): Map<String, Any?> {
        @Suppress("UNCHECKED_CAST")
        val res = transport.send(
            path = "/auth",
            method = "POST",
            request = mapOf(
                "userName" to credentials.userName,
                "password" to credentials.password,
                "provider" to credentials.provider,
            ),
            scope = Scope.UNAUTHENTICATED,
        ) as? Map<String, Any?> ?: emptyMap()
        val token = res["bearerToken"] as? String
        if (!token.isNullOrBlank()) transport.config.bearerToken = token
        return res
    }

    /** A realtime client on the Hub host with this client's credentials. End-user apps use `NorbixApi.realtime()`. */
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
    /** Choose the project for subsequent requests (`norbix-project-id` header). Pass null to clear it. */
    fun setProjectId(projectId: String?) { transport.config.projectId = projectId ?: "" }

    /** Switch the project environment for subsequent requests (norbix-env header). Pass "PROD"/null for production. */
    fun setEnv(env: String?) { transport.config.env = if (env.isNullOrBlank()) "PROD" else env }

    /** Current project environment the client targets (defaults to "PROD"). */
    fun getEnv(): String = transport.config.env

    /**
     * Switch the Norbix region for subsequent requests (nb-region header).
     * Pass null/blank to unset. When the client still points at the SDK
     * default base URL, the regional URL is (re)composed under the same rule
     * as construction; a custom base URL is never rewritten.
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

    /** Whether the next call would carry a bearer token or an API key. False after [logout] on a client that held a person's token. */
    fun isAuthenticated(): Boolean = transport.hasCredentials()

    override fun close() { transport.close() }

    companion object {
        const val DEFAULT_BASE_URL: String = "https://hub.norbix.ai"
        const val DEFAULT_VERSION: String = "v3"

        /** `https://{region}.hub.norbix.ai` for a region, or the plain default when unset. */
        internal fun regionalBaseUrl(region: String?): String =
            if (region.isNullOrBlank()) DEFAULT_BASE_URL
            else DEFAULT_BASE_URL.replaceFirst("https://", "https://$region.")
    }
}
