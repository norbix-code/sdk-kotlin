package ai.norbix.sdk.core

/**
 * Where [ai.norbix.sdk.api.NorbixApi] and [ai.norbix.sdk.hub.NorbixHub] read
 * the `NORBIX_*` environment variables from. Always the process environment;
 * tests swap [read] for a fixed map, because the JVM cannot set environment
 * variables of a running process.
 */
internal object ClientEnvironment {
    @Volatile
    var read: () -> Map<String, String> = { System.getenv() }
}
