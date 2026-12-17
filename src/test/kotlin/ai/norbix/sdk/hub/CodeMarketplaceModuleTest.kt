package ai.norbix.sdk.hub

import com.google.gson.Gson
import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

/**
 * `hub.code` — the 32 marketplace routes of the gateway contract
 * (Code.Marketplace.md §14; 24 = the MCP tool catalog; 25–27 = connection access;
 * 28 = OAuth sign-in start, 30 = OAuth sign-out — 29, the callback, is not in the metadata;
 * 31 = categories, 32 = discover, campaign feat/composio; 33 = a listing's tools, paged), one test per method, against a throw-away local
 * server. Never a real gateway. Each test checks the verb, the resolved path,
 * and where the parameters go (query for GET / DELETE, JSON body for POST / PUT).
 */
class CodeMarketplaceModuleTest {

    private val gson = Gson()

    private class Recorder {
        var method: String? = null
        var path: String? = null
        var query: String? = null
        var body: String? = null
        var auth: String? = null
    }

    private fun withServer(block: (NorbixHub, Recorder) -> Unit) {
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        val rec = Recorder()
        server.createContext("/") { ex ->
            rec.method = ex.requestMethod
            rec.path = ex.requestURI.path
            rec.query = ex.requestURI.query
            rec.body = ex.requestBody.readAllBytes().toString(Charsets.UTF_8)
            rec.auth = ex.requestHeaders.getFirst("Authorization")
            val bytes = "{}".toByteArray()
            ex.responseHeaders.add("Content-Type", "application/json")
            ex.sendResponseHeaders(200, bytes.size.toLong())
            ex.responseBody.use { it.write(bytes) }
        }
        server.start()
        try {
            val base = "http://127.0.0.1:${server.address.port}"
            block(NorbixHub(projectId = "proj", bearerToken = "token", baseUrl = base), rec)
        } finally {
            server.stop(0)
        }
    }

    @Test
    fun getMarketplaceListings() = withServer { hub, rec ->
        hub.code.getMarketplaceListings(mapOf("search" to "slack"))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/listings", rec.path)
        assertEquals("search=slack", rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun getMarketplaceListingsByKind() = withServer { hub, rec ->
        hub.code.getMarketplaceListings(mapOf("kind" to "Workflow"))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/listings", rec.path)
        assertEquals("kind=Workflow", rec.query)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun installMarketplaceWorkflow() = withServer { hub, rec ->
        val references = mapOf("orders" to "orders", "emailIntegration" to "int_1")
        hub.code.installMarketplaceWorkflow(mapOf("listingViewId" to "ml_workflow_order_thanks_v1", "name" to "Thanks", "references" to references))
        assertEquals("POST", rec.method)
        assertEquals("/v3/code/marketplace/listings/ml_workflow_order_thanks_v1/install-workflow", rec.path)
        assertNull(rec.query)
        assertEquals(gson.toJsonTree(mapOf("name" to "Thanks", "references" to references)), gson.fromJson(rec.body, com.google.gson.JsonElement::class.java))
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun getMarketplaceListingFunctionTokens() = withServer { hub, rec ->
        hub.code.getMarketplaceListingFunctionTokens(mapOf("listingViewId" to "ml_slack_v1", "functionKey" to "slack.post-message"))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/listings/ml_slack_v1/functions/slack.post-message/tokens", rec.path)
        assertEquals(null, rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun getMarketplaceIntegrations() = withServer { hub, rec ->
        hub.code.getMarketplaceIntegrations()
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/integrations", rec.path)
        assertEquals(null, rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun getMarketplaceIntegration() = withServer { hub, rec ->
        hub.code.getMarketplaceIntegration(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb"))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb", rec.path)
        assertEquals(null, rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun saveMarketplaceIntegration() = withServer { hub, rec ->
        hub.code.saveMarketplaceIntegration(mapOf("integration" to mapOf("listingViewId" to "ml_slack_v1", "config" to mapOf("workspace" to "acme")), "secrets" to mapOf("botToken" to "xoxb-test")))
        assertEquals("POST", rec.method)
        assertEquals("/v3/code/marketplace/integrations", rec.path)
        assertNull(rec.query)
        assertEquals(gson.toJsonTree(mapOf("integration" to mapOf("listingViewId" to "ml_slack_v1", "config" to mapOf("workspace" to "acme")), "secrets" to mapOf("botToken" to "xoxb-test"))), gson.fromJson(rec.body, com.google.gson.JsonElement::class.java))
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun deleteMarketplaceIntegration() = withServer { hub, rec ->
        hub.code.deleteMarketplaceIntegration(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb"))
        assertEquals("DELETE", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb", rec.path)
        assertEquals(null, rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun enableMarketplaceIntegration() = withServer { hub, rec ->
        hub.code.enableMarketplaceIntegration(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb"))
        assertEquals("POST", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/enable", rec.path)
        assertNull(rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun disableMarketplaceIntegration() = withServer { hub, rec ->
        hub.code.disableMarketplaceIntegration(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb"))
        assertEquals("POST", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/disable", rec.path)
        assertNull(rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun getMarketplaceFunctions() = withServer { hub, rec ->
        hub.code.getMarketplaceFunctions(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb"))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/functions", rec.path)
        assertEquals(null, rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun getMarketplaceFunction() = withServer { hub, rec ->
        hub.code.getMarketplaceFunction(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb", "functionViewId" to "func_4hT2b9QkLm3XcT1yRfGh7a"))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/functions/func_4hT2b9QkLm3XcT1yRfGh7a", rec.path)
        assertEquals(null, rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun saveMarketplaceFunction() = withServer { hub, rec ->
        hub.code.saveMarketplaceFunction(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb", "function" to mapOf("functionKey" to "slack.post-message", "displayName" to "Post order", "arguments" to mapOf("channel" to "#orders"))))
        assertEquals("POST", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/functions", rec.path)
        assertNull(rec.query)
        assertEquals(gson.toJsonTree(mapOf("function" to mapOf("functionKey" to "slack.post-message", "displayName" to "Post order", "arguments" to mapOf("channel" to "#orders")))), gson.fromJson(rec.body, com.google.gson.JsonElement::class.java))
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun deleteMarketplaceFunction() = withServer { hub, rec ->
        hub.code.deleteMarketplaceFunction(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb", "functionViewId" to "func_4hT2b9QkLm3XcT1yRfGh7a"))
        assertEquals("DELETE", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/functions/func_4hT2b9QkLm3XcT1yRfGh7a", rec.path)
        assertEquals(null, rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun enableMarketplaceFunction() = withServer { hub, rec ->
        hub.code.enableMarketplaceFunction(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb", "functionViewId" to "func_4hT2b9QkLm3XcT1yRfGh7a"))
        assertEquals("POST", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/functions/func_4hT2b9QkLm3XcT1yRfGh7a/enable", rec.path)
        assertNull(rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun disableMarketplaceFunction() = withServer { hub, rec ->
        hub.code.disableMarketplaceFunction(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb", "functionViewId" to "func_4hT2b9QkLm3XcT1yRfGh7a"))
        assertEquals("POST", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/functions/func_4hT2b9QkLm3XcT1yRfGh7a/disable", rec.path)
        assertNull(rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun getMarketplaceFunctionTokens() = withServer { hub, rec ->
        hub.code.getMarketplaceFunctionTokens(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb", "functionViewId" to "func_4hT2b9QkLm3XcT1yRfGh7a"))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/functions/func_4hT2b9QkLm3XcT1yRfGh7a/tokens", rec.path)
        assertEquals(null, rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun invokeMarketplaceFunction() = withServer { hub, rec ->
        hub.code.invokeMarketplaceFunction(mapOf("functionViewId" to "func_4hT2b9QkLm3XcT1yRfGh7a", "payload" to mapOf("text" to "Order 6ac54a59 shipped")))
        assertEquals("POST", rec.method)
        assertEquals("/v3/code/marketplace/functions/func_4hT2b9QkLm3XcT1yRfGh7a/invoke", rec.path)
        assertNull(rec.query)
        assertEquals(gson.toJsonTree(mapOf("payload" to mapOf("text" to "Order 6ac54a59 shipped"))), gson.fromJson(rec.body, com.google.gson.JsonElement::class.java))
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun getMarketplaceListing() = withServer { hub, rec ->
        hub.code.getMarketplaceListing(mapOf("listingViewId" to "ml_slack_v1"))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/listings/ml_slack_v1", rec.path)
        assertEquals(null, rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun testMarketplaceIntegration() = withServer { hub, rec ->
        hub.code.testMarketplaceIntegration(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb"))
        assertEquals("POST", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/test", rec.path)
        assertNull(rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun getMarketplaceIntegrationTools() = withServer { hub, rec ->
        hub.code.getMarketplaceIntegrationTools(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb"))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/tools", rec.path)
        assertNull(rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun getMarketplaceIntegrationAccess() = withServer { hub, rec ->
        hub.code.getMarketplaceIntegrationAccess(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb"))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/access", rec.path)
        assertNull(rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun setMarketplaceIntegrationRoleAccess() = withServer { hub, rec ->
        hub.code.setMarketplaceIntegrationRoleAccess(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb") + mapOf("roleId" to "acc_6Qp1dW2kRm8NsT4vYc0Hb_nr_3kLm9QwErTyU", "package" to "ReadOnly", "manage" to false))
        assertEquals("PUT", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/access/roles", rec.path)
        assertNull(rec.query)
        assertEquals(gson.toJsonTree(mapOf("roleId" to "acc_6Qp1dW2kRm8NsT4vYc0Hb_nr_3kLm9QwErTyU", "package" to "ReadOnly", "manage" to false)), gson.fromJson(rec.body, com.google.gson.JsonElement::class.java))
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun saveMarketplaceIntegrationCustomAccess() = withServer { hub, rec ->
        hub.code.saveMarketplaceIntegrationCustomAccess(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb") + mapOf("roleId" to "acc_6Qp1dW2kRm8NsT4vYc0Hb_nr_3kLm9QwErTyU", "basePackage" to "ReadOnly", "tools" to listOf("create_issue"), "functions" to listOf("func_4hT2b9QkLm3XcT1yRfGh7a"), "manage" to false, "newPolicyForThisRoleOnly" to true))
        assertEquals("POST", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/access/roles/custom", rec.path)
        assertNull(rec.query)
        assertEquals(gson.toJsonTree(mapOf("roleId" to "acc_6Qp1dW2kRm8NsT4vYc0Hb_nr_3kLm9QwErTyU", "basePackage" to "ReadOnly", "tools" to listOf("create_issue"), "functions" to listOf("func_4hT2b9QkLm3XcT1yRfGh7a"), "manage" to false, "newPolicyForThisRoleOnly" to true)), gson.fromJson(rec.body, com.google.gson.JsonElement::class.java))
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun startMarketplaceIntegrationSignIn() = withServer { hub, rec ->
        hub.code.startMarketplaceIntegrationSignIn(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb"))
        assertEquals("POST", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/oauth/start", rec.path)
        assertNull(rec.query)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun signOutMarketplaceIntegration() = withServer { hub, rec ->
        hub.code.signOutMarketplaceIntegration(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb"))
        assertEquals("POST", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/oauth/sign-out", rec.path)
        assertNull(rec.query)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun replaceMarketplaceIntegrationSecrets() = withServer { hub, rec ->
        hub.code.replaceMarketplaceIntegrationSecrets(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb", "secrets" to mapOf("botToken" to "xoxb-new")))
        assertEquals("PUT", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/secrets", rec.path)
        assertNull(rec.query)
        assertEquals(gson.toJsonTree(mapOf("secrets" to mapOf("botToken" to "xoxb-new"))), gson.fromJson(rec.body, com.google.gson.JsonElement::class.java))
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun revealMarketplaceIntegrationSecrets() = withServer { hub, rec ->
        hub.code.revealMarketplaceIntegrationSecrets(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb"))
        assertEquals("POST", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/secrets/reveal", rec.path)
        assertNull(rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun setMarketplaceIntegrationTokenMappings() = withServer { hub, rec ->
        hub.code.setMarketplaceIntegrationTokenMappings(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb", "tokenMappings" to listOf(mapOf("key" to "channel", "value" to "#orders", "resolver" to "Custom"))))
        assertEquals("PUT", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/token-mappings", rec.path)
        assertNull(rec.query)
        assertEquals(gson.toJsonTree(mapOf("tokenMappings" to listOf(mapOf("key" to "channel", "value" to "#orders", "resolver" to "Custom")))), gson.fromJson(rec.body, com.google.gson.JsonElement::class.java))
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun getMarketplaceFunctionCatalog() = withServer { hub, rec ->
        hub.code.getMarketplaceFunctionCatalog(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb"))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/catalog", rec.path)
        assertEquals(null, rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun getMarketplaceFunctionRuns() = withServer { hub, rec ->
        hub.code.getMarketplaceFunctionRuns(mapOf("triggerId" to "trg_1p4R3gTobGZpD6fXvHT4rd", "limit" to 5))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/functions/runs", rec.path)
        assertEquals("triggerId=trg_1p4R3gTobGZpD6fXvHT4rd&limit=5", rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    /** Exactly one of functionId / triggerId / taskId (gateway item gw-runs): a function's own runs. */
    @Test
    fun getMarketplaceFunctionRunsByFunctionId() = withServer { hub, rec ->
        hub.code.getMarketplaceFunctionRuns(mapOf("functionId" to "func_1p4R3gTobGZpD6fXvHT4rd", "limit" to 50))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/functions/runs", rec.path)
        assertEquals("functionId=func_1p4R3gTobGZpD6fXvHT4rd&limit=50", rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    /** Route 31 (campaign feat/composio): the category list, no parameters. */
    @Test
    fun getMarketplaceCategories() = withServer { hub, rec ->
        hub.code.getMarketplaceCategories()
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/categories", rec.path)
        assertEquals(null, rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    /** Route 32 (campaign feat/composio): one category, a page size and the token of the previous page go in the query. */
    @Test
    fun discoverMarketplace() = withServer { hub, rec ->
        hub.code.discoverMarketplace(mapOf("category" to "email", "pageSize" to 20, "startingAfter" to "tok_page_2"))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/discover", rec.path)
        assertEquals("category=email&pageSize=20&startingAfter=tok_page_2", rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    @Test
    fun discoverMarketplaceByVendor() = withServer { hub, rec ->
        hub.code.discoverMarketplace(mapOf("vendor" to "hubspot"))
        assertEquals("/v3/code/marketplace/discover", rec.path)
        assertEquals("vendor=hubspot", rec.query)
    }

    /** Browse filter by listing source (Norbix, Mcp, Composio). */
    @Test
    fun getMarketplaceListingsBySource() = withServer { hub, rec ->
        hub.code.getMarketplaceListings(mapOf("sources" to listOf("Composio")))
        assertEquals("/v3/code/marketplace/listings", rec.path)
        assertEquals("sources=Composio", rec.query)
    }

    /** Catalog paging of a Composio connection: pageSize, startingAfter, prefix in the query. */
    @Test
    fun getMarketplaceFunctionCatalogPaged() = withServer { hub, rec ->
        hub.code.getMarketplaceFunctionCatalog(mapOf("integrationViewId" to "int_6Qp1dW2kRm8NsT4vYc0Hb", "pageSize" to 25, "startingAfter" to "GMAIL_A", "prefix" to "GMAIL_"))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/integrations/int_6Qp1dW2kRm8NsT4vYc0Hb/catalog", rec.path)
        assertEquals("pageSize=25&startingAfter=GMAIL_A&prefix=GMAIL_", rec.query)
    }

    /** A listing's tools before any connection: listingViewId in the path, pageSize, startingAfter, prefix in the query. */
    @Test
    fun getMarketplaceListingTools() = withServer { hub, rec ->
        hub.code.getMarketplaceListingTools(mapOf("listingViewId" to "ml_composio_gmail", "pageSize" to 50, "startingAfter" to "GMAIL_A", "prefix" to "gmail_fetch"))
        assertEquals("GET", rec.method)
        assertEquals("/v3/code/marketplace/listings/ml_composio_gmail/tools", rec.path)
        assertEquals("pageSize=50&startingAfter=GMAIL_A&prefix=gmail_fetch", rec.query)
        assertEquals("", rec.body)
        assertEquals("Bearer token", rec.auth)
    }

    /** Enable a Composio listing with a new key: composioApiKey and composioIntegrationName go in the JSON body. */
    @Test
    fun saveMarketplaceIntegrationWithComposioKey() = withServer { hub, rec ->
        val req = mapOf("integration" to mapOf("listingViewId" to "ml_composio_gmail_v1"), "composioApiKey" to "placeholder-not-a-key", "composioIntegrationName" to "Composio")
        hub.code.saveMarketplaceIntegration(req)
        assertEquals("POST", rec.method)
        assertEquals("/v3/code/marketplace/integrations", rec.path)
        assertEquals(gson.toJsonTree(req), gson.fromJson(rec.body, com.google.gson.JsonElement::class.java))
    }
}
