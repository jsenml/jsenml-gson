<h1 align="center">JSenML Gson</h1>

<p align="center">
  <a href="https://github.com/jsenml/jsenml-gson/actions/workflows/ci.yml"><img src="https://github.com/jsenml/jsenml-gson/actions/workflows/ci.yml/badge.svg" alt="Build Status"></a>
  <a href="https://central.sonatype.com/artifact/io.github.jsenml/jsenml-json-gson"><img src="https://img.shields.io/maven-central/v/io.github.jsenml/jsenml-json-gson" alt="Sonatype"></a>
  <a href="https://github.com/jsenml/jsenml-gson/blob/main/LICENSE"><img src="https://img.shields.io/badge/license-Apache%202.0-green" alt="License"></a>
</p>

Gson backend of the SenML JSON representation of [`jsenml-facade`](https://github.com/jsenml/jsenml-facade), registered
as provider `gson`. The codec can be created with your own `Gson`, which is not modified. Gson has no CBOR support, so
there is no CBOR backend.

Full documentation - the codec, type adapters and development - lives in [`docs/`](docs) and is published to the
[wiki](https://github.com/jsenml/jsenml-gson/wiki).

## Encode and decode

The backend is found by the entry points of `jsenml-facade`. When no other backend is present, `jsonCodec()` returns
its codec:

```java
String json = SenmlJson.toJson(pack);
SenmlPack decoded = SenmlJson.fromJson(json);

SenmlJsonCodec codec = SenmlJson.jsonCodec();

// or select it by name
SenmlJsonCodec named = SenmlJson.jsonCodec("gson");
```

## `jsenml-json-gson`

`GsonSenmlJsonCodec` and `SenmlTypeAdapterFactory`, to register on your own `Gson`.

```java
SenmlJsonCodec codec = new GsonSenmlJsonCodec(myGson);

// or register the factory on a Gson used for your own types
Gson gson = new GsonBuilder().registerTypeAdapterFactory(new SenmlTypeAdapterFactory()).create();
```

## Installation

Gradle:

```kotlin
dependencies {
    implementation("io.github.jsenml:jsenml-json-gson:<version>")
}
```

Maven:

```xml
<dependency>
  <groupId>io.github.jsenml</groupId>
  <artifactId>jsenml-json-gson</artifactId>
  <version>${jsenml-gson.version}</version>
</dependency>
```

The module works on Java 8+; on Java 9+ it is the JPMS module `io.github.jsenml.json.gson`.

## Building

```shell
./gradlew  # spotlessApply build
```

See [Development](https://github.com/jsenml/jsenml-gson/blob/main/docs/Development.md) for conventions, CI and
releasing.

Licensed under the [Apache License 2.0](LICENSE).
