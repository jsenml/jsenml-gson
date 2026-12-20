# Codec and Type Adapters

The `jsenml-json-gson` module contains the codec `GsonSenmlJsonCodec`, its provider and `SenmlTypeAdapterFactory`, which
reads and writes `SenmlPack` and `SenmlRecord`. Gson has no CBOR support, so the module has only the JSON
representation.

## Backend selection

The codec is registered as the provider `gson` with priority 1000. Select it by name:

```java
SenmlJsonCodec json = SenmlJson.jsonCodec("gson");
```

or leave the choice to the entry points, which use the provider with the highest priority.

## Own Gson

A codec created with a `Gson` registers `SenmlTypeAdapterFactory` and disables HTML escaping on a derived instance, so
the given one is not modified:

```java
SenmlJsonCodec json = new GsonSenmlJsonCodec(myGson);
```

To read and write packs inside your own types, register the factory on your `GsonBuilder`:

```java
Gson gson = new GsonBuilder().registerTypeAdapterFactory(new SenmlTypeAdapterFactory()).create();
```

## Representation

Labels are text keys, numbers are written without trailing zeros and the data value is an unpadded base64url string, as
described in [RFC 8428](https://www.rfc-editor.org/rfc/rfc8428#section-5) and in the
[JSenML Facade wiki](https://github.com/jsenml/jsenml-facade/wiki/Representations).
