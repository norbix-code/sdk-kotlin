package ai.norbix.sdk.core

import ai.norbix.sdk.api.NorbixApi
import ai.norbix.sdk.hub.NorbixHub
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

/**
 * Construction order for every option, as documented on both clients:
 * explicit constructor argument → `NORBIX_*` environment variable → built-in
 * default. Support case sup_1T9a17q6lHDQnc9LstyBHY: `NORBIX_API_URL`,
 * `NORBIX_API_VERSION`, `NORBIX_HUB_URL` and `NORBIX_HUB_VERSION` used to win
 * over an explicit `baseUrl` / `version`.
 */
class EnvPrecedenceTest {

    private val original = ClientEnvironment.read

    @AfterTest
    fun restore() {
        ClientEnvironment.read = original
    }

    private fun env(vararg pairs: Pair<String, String>) {
        val map = mapOf(*pairs)
        ClientEnvironment.read = { map }
    }

    private val allEnv = arrayOf(
        "NORBIX_PROJECT_ID" to "env-project",
        "NORBIX_API_KEY" to "env-key",
        "NORBIX_BEARER_TOKEN" to "env-token",
        "NORBIX_ACCOUNT_ID" to "env-account",
        "NORBIX_ENV" to "ENVTEST",
        "NORBIX_REGION" to "env-region",
        "NORBIX_LANGUAGE" to "env-lang",
        "NORBIX_API_URL" to "http://env-api.example",
        "NORBIX_API_VERSION" to "v-env-api",
        "NORBIX_HUB_URL" to "http://env-hub.example",
        "NORBIX_HUB_VERSION" to "v-env-hub",
    )

    // ── explicit argument wins over the environment ──────────────────────

    @Test
    fun apiExplicitArgumentsWinOverEnvironment() {
        env(*allEnv)
        val c = NorbixApi(
            projectId = "arg-project", apiKey = "arg-key", bearerToken = "arg-token",
            accountId = "arg-account", env = "ARGTEST", region = "arg-region", language = "arg-lang",
            baseUrl = "http://arg-api.example", version = "v-arg",
        ).transport.config
        assertEquals("arg-project", c.projectId)
        assertEquals("arg-key", c.apiKey)
        assertEquals("arg-token", c.bearerToken)
        assertEquals("arg-account", c.accountId)
        assertEquals("ARGTEST", c.env)
        assertEquals("arg-region", c.region)
        assertEquals("arg-lang", c.language)
        assertEquals("http://arg-api.example", c.baseUrl)
        assertEquals("v-arg", c.version)
    }

    @Test
    fun hubExplicitArgumentsWinOverEnvironment() {
        env(*allEnv)
        val c = NorbixHub(
            projectId = "arg-project", apiKey = "arg-key", bearerToken = "arg-token",
            accountId = "arg-account", env = "ARGTEST", region = "arg-region", language = "arg-lang",
            baseUrl = "http://arg-hub.example", version = "v-arg",
        ).transport.config
        assertEquals("arg-project", c.projectId)
        assertEquals("arg-key", c.apiKey)
        assertEquals("arg-token", c.bearerToken)
        assertEquals("arg-account", c.accountId)
        assertEquals("ARGTEST", c.env)
        assertEquals("arg-region", c.region)
        assertEquals("arg-lang", c.language)
        assertEquals("http://arg-hub.example", c.baseUrl)
        assertEquals("v-arg", c.version)
    }

    @Test
    fun explicitDefaultBaseUrlAndVersionStillWinOverEnvironment() {
        env(*allEnv)
        val api = NorbixApi(projectId = "p", baseUrl = NorbixApi.DEFAULT_BASE_URL, version = NorbixApi.DEFAULT_VERSION)
            .transport.config
        // The default address is still the managed one, so the region from the
        // environment labels it.
        assertEquals("https://env-region.api.norbix.ai", api.baseUrl)
        assertEquals(NorbixApi.DEFAULT_VERSION, api.version)

        val hub = NorbixHub(projectId = "p", baseUrl = NorbixHub.DEFAULT_BASE_URL, version = NorbixHub.DEFAULT_VERSION)
            .transport.config
        assertEquals("https://env-region.hub.norbix.ai", hub.baseUrl)
        assertEquals(NorbixHub.DEFAULT_VERSION, hub.version)
    }

    // ── no argument: the environment is used ─────────────────────────────

    @Test
    fun apiFallsBackToEnvironment() {
        env(*allEnv)
        val c = NorbixApi().transport.config
        assertEquals("env-project", c.projectId)
        assertEquals("env-key", c.apiKey)
        assertEquals("env-token", c.bearerToken)
        assertEquals("env-account", c.accountId)
        assertEquals("ENVTEST", c.env)
        assertEquals("env-region", c.region)
        assertEquals("env-lang", c.language)
        assertEquals("http://env-api.example", c.baseUrl)
        assertEquals("v-env-api", c.version)
    }

    @Test
    fun hubFallsBackToEnvironment() {
        env(*allEnv)
        val c = NorbixHub().transport.config
        assertEquals("env-project", c.projectId)
        assertEquals("env-key", c.apiKey)
        assertEquals("env-token", c.bearerToken)
        assertEquals("env-account", c.accountId)
        assertEquals("ENVTEST", c.env)
        assertEquals("env-region", c.region)
        assertEquals("env-lang", c.language)
        assertEquals("http://env-hub.example", c.baseUrl)
        assertEquals("v-env-hub", c.version)
    }

    // ── neither: built-in defaults ───────────────────────────────────────

    @Test
    fun apiDefaultsWithoutArgumentOrEnvironment() {
        env()
        val c = NorbixApi(projectId = "p").transport.config
        assertNull(c.apiKey)
        assertNull(c.bearerToken)
        assertNull(c.accountId)
        assertEquals("PROD", c.env)
        assertNull(c.region)
        assertNull(c.language)
        assertEquals(NorbixApi.DEFAULT_BASE_URL, c.baseUrl)
        assertEquals(NorbixApi.DEFAULT_VERSION, c.version)
    }

    @Test
    fun hubDefaultsWithoutArgumentOrEnvironment() {
        env()
        val c = NorbixHub().transport.config
        assertEquals("", c.projectId)
        assertNull(c.apiKey)
        assertNull(c.bearerToken)
        assertNull(c.accountId)
        assertEquals("PROD", c.env)
        assertNull(c.region)
        assertNull(c.language)
        assertEquals(NorbixHub.DEFAULT_BASE_URL, c.baseUrl)
        assertEquals(NorbixHub.DEFAULT_VERSION, c.version)
    }

    @Test
    fun blankUrlAndVersionVariablesAreUnset() {
        env("NORBIX_API_URL" to " ", "NORBIX_API_VERSION" to "", "NORBIX_HUB_URL" to "", "NORBIX_HUB_VERSION" to " ")
        val api = NorbixApi(projectId = "p").transport.config
        assertEquals(NorbixApi.DEFAULT_BASE_URL, api.baseUrl)
        assertEquals(NorbixApi.DEFAULT_VERSION, api.version)
        val hub = NorbixHub().transport.config
        assertEquals(NorbixHub.DEFAULT_BASE_URL, hub.baseUrl)
        assertEquals(NorbixHub.DEFAULT_VERSION, hub.version)
    }
}
