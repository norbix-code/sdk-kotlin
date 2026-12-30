# API · Public projects

No sign-in: both calls go out with no `Authorization` header, even when the
client has a key (like the public file link).

| Method | Verb | Path | Scope |
| --- | --- | --- | --- |
| `getPublicProjectConfig` | `GET` | `/{version}/public/projects/{ProjectId}/config` | `unauthenticated` |

```kotlin
val config = api.publicProjects.getPublicProjectConfig(projectId = "p1")
```
