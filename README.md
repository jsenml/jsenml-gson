# JSenML Gson

[![CI](https://github.com/jsenml/jsenml-gson/actions/workflows/ci.yml/badge.svg)](https://github.com/jsenml/jsenml-gson/actions/workflows/ci.yml)

Gson backend of [JSenML](https://github.com/jsenml) for SenML JSON, registered as provider `gson` with lower priority
than the Jackson backends. Gson has no CBOR support, so there is no Gson backend for that representation. See
[Codecs and Backends](https://github.com/jsenml/jsenml-facade/wiki/Codecs-and-Backends).

## JSenML

JSenML is [SenML (RFC 8428)](https://www.rfc-editor.org/rfc/rfc8428) for Java 8+, developed in several repositories:

| Repository | Contents |
|------------|----------|
| [`jsenml-api`](https://github.com/jsenml/jsenml-api) | immutable model of packs and records, resolution |
| [`jsenml-facade`](https://github.com/jsenml/jsenml-facade) | JSON and CBOR representations (`jsenml-json`, `jsenml-cbor`) |
| [`jsenml-jackson`](https://github.com/jsenml/jsenml-jackson) | Jackson 3 backends |
| [`jsenml-jackson2`](https://github.com/jsenml/jsenml-jackson2) | Jackson 2 backends |
| [`jsenml-gson`](https://github.com/jsenml/jsenml-gson) | Gson backend (JSON only) |
| [`jsenml-spring`](https://github.com/jsenml/jsenml-spring) | Spring Boot integration and examples |

## `jsenml-json-gson`

`GsonSenmlJsonCodec` and `SenmlTypeAdapterFactory`, to register on your own `Gson`.

```java
Gson gson = new GsonBuilder().registerTypeAdapterFactory(new SenmlTypeAdapterFactory()).create();

SenmlJsonCodec codec = new GsonSenmlJsonCodec(myGson); // myGson is not modified
```

## Installation

JSenML is published to [GitHub Packages](https://github.com/orgs/jsenml/packages), not to Maven Central. GitHub requires
a personal access token with `read:packages` to download from it, and serves the packages of every repository from its
own URL, so add the repository of the module and of the JSenML modules it builds on:

```kotlin
repositories {
    mavenCentral()
    listOf("jsenml-api", "jsenml-facade", "jsenml-gson").forEach { repository ->
        maven("https://maven.pkg.github.com/jsenml/$repository") {
            credentials {
                username = providers.gradleProperty("gpr.user").orNull ?: System.getenv("GITHUB_ACTOR")
                password = providers.gradleProperty("gpr.token").orNull ?: System.getenv("GITHUB_TOKEN")
            }
        }
    }
}

dependencies {
    implementation("io.github.jsenml:jsenml-json-gson:<version>")
}
```

## Building

```shell
./gradlew  # spotlessApply build
```

Upstream repositories (`jsenml-api`, `jsenml-facade`) are resolved from the local Maven repository: run `./gradlew publishToMavenLocal` in them first.

Licensed under the [Apache License 2.0](LICENSE).
