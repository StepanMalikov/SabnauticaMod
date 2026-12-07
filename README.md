# Subnautica Mod

A large-scale underwater exploration mod for **Minecraft Java Edition 1.21.1**, built on **NeoForge** and **Java 21**.

The goal is to create an exploration-focused adventure with a coherent ocean world, creatures, technology, submersibles, habitats and survival systems.

## Current development status

The repository started as an empty project containing only this README. The current branch establishes the build and documentation foundation. **Gameplay systems, world generation, creatures, models, items, vehicles and survival mechanics are not implemented yet.** See [IMPLEMENTED.md](IMPLEMENTED.md) and [ROADMAP.md](ROADMAP.md).

## Requirements

- Minecraft Java Edition 1.21.1
- Java Development Kit 21
- NeoForge 21.1.x (the development workspace currently targets 21.1.268)

## Build on Windows

```powershell
java -version
.\gradlew.bat build
```

The mod JAR is written to `build/libs/`.

## Run a development client or server

```powershell
.\gradlew.bat runClient
.\gradlew.bat runServer
```

The first Gradle setup downloads Minecraft and NeoForge development dependencies, so the first run needs an internet connection.

## Project rules

- Use NeoForge APIs only. Do not mix Forge and NeoForge classes or event buses.
- Keep gameplay simulation authoritative on the logical server.
- Isolate rendering, key bindings and client UI in client-only code.
- Do not mark a feature as complete until it is implemented and tested.
- Prefer data-driven definitions for content that should be extended without Java changes.
- Preserve existing work and make changes in focused commits.
- Record implementation and verification status in the project documentation.

## Assets and licensing

The project must not redistribute Subnautica game assets unless their use and redistribution are explicitly permitted. Models, textures, sounds and other assets should be original or separately licensed. Asset provenance and licenses must be recorded before they are added.

## Documentation

- [Implemented features and verification](IMPLEMENTED.md)
- [Development roadmap](ROADMAP.md)
- [Architecture and module boundaries](docs/ARCHITECTURE.md)
