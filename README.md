# Auudio (UNOFFICIAL) — Fabric 1.21.1

An unofficial compatibility port of the Auudio client audio library by Keksuccino. Other mods can use it to play internal OGG assets and external local or web audio with individual volume, looping, pause and resume controls.

## Requirements

- Minecraft Java 1.21.1
- Fabric Loader 0.16.14 or newer
- Fabric API and Java 21

Install on the client. This library does nothing on its own without a mod that uses its API.

## Development and validation

Run `gradlew build` with Java 21. The build uses official Mojang mappings. The port adapts Minecraft's final ResourceLocation and the 1.21.1 OGG stream classes. External sound identifiers are associated with their original paths in a registry. Compilation, remapping and the headless sound-location smoke test have passed. Run the smoke test with `gradlew soundLocationSmokeTest`. It checks internal and external path conversion, source-type separation and validation. Fabric Loader JUnit tests also verify that client accessors apply and that the sound-buffer mixin decodes local and loopback HTTP OGG streams, including repeated reads through the looping stream. The tests use a generated 440 Hz test tone. An isolated Fabric 1.21.1 client with Java 21 and Loader 0.16.14 played a silent local OGG through OpenAL's null output. Play, pause, resume and stop worked before and after a resource reload. A separate half-second clip continued to replay with looping enabled and stopped with looping disabled. Audible output, remote streaming in-game and third-party mod compatibility remain unverified.

## Attribution and license

Original project by Keksuccino, https://github.com/Keksuccino/Auudio/tree/fabric-1.19 . The upstream repository changed its LICENSE to MIT in July 2026. The MIT notice is included in this repository and the JAR. This community port is not affiliated with the original author.

AI tools assisted with the compatibility changes and release documentation.
