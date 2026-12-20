# JSenML Gson

Gson backend of the SenML JSON representation: a codec registered as the provider `gson`, and Gson type adapters that
read and write `SenmlPack` and `SenmlRecord` with any `Gson`.

> These pages live in the [`docs/`][docs-folder] folder of the repository and are published to the wiki on every push
> to `main`. Edit them there - changes made directly in the wiki are overwritten on the next publish.

## Contents

- [Codec and Type Adapters](./Codec-and-Type-Adapters.md) - the codec, backend selection, own `Gson` and type adapters.
- [Development](./Development.md) - building, conventions, CI, releasing and these docs.

## At a glance

- **Java:** 8+, JPMS module on Java 9+, JSpecify nullness annotations
- **Dependencies:** Gson, `jsenml-facade`
- **License:** Apache 2.0

[docs-folder]: https://github.com/jsenml/jsenml-gson/tree/main/docs
