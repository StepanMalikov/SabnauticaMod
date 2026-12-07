# Subnautica Mod

A large-scale underwater exploration mod for **Minecraft Java Edition 1.21.1**, built on **NeoForge** and **Java 21**.

The goal is to create an exploration-focused adventure with a coherent ocean world, creatures, technology, submersibles, habitats and survival systems.

## Current development status

The current development branch contains the NeoForge project foundation and a first procedural world-generation checkpoint.

The custom `sabnauticamod:4546b` dimension uses a server-safe crater chunk generator. It creates a shallow central shelf, a deeper outer basin, a raised circular rim and a deep outer drop-off. Water fills low terrain to sea level 63. The exact radii and shape are an initial deterministic approximation, **not a verified recreation of Subnautica's original map**.

The dimension has passed a headless NeoForge dedicated-server check: the server loaded the dimension, generated the central chunk, and verified sand on the seabed, water above it and air above the sea surface. This is not yet a full visual/client test or proof of map fidelity.

The dimension currently uses one fixed Safe Shallows biome. Custom cave networks, region-specific biomes, accurate landmark coordinates, Aurora/wreck structures, fauna, items, vehicles and survival mechanics remain future work. See [IMPLEMENTED.md](IMPLEMENTED.md), [ROADMAP.md](ROADMAP.md) and [docs/WORLDGEN.md](docs/WORLDGEN.md).

## Requirements

- Minecraft Java Edition 1.21.1
- Java Development Kit 21
- NeoForge 21.1.x (the development workspace currently targets 21.1.268)

## Build on Windows

```powershell
java -version
.\gradlew.bat build
```

The build validates the datapack JSON and runs a dependency-free smoke test for the crater's key height zones. The mod JAR is written to `build/libs/`.

## Run a development client or server

```powershell
.\gradlew.bat runClient
.\gradlew.bat runServer
```

The first Gradle setup downloads Minecraft and NeoForge development dependencies, so the first run needs an internet connection.

## Enter the 4546B dimension

After loading a world with the mod installed and cheats enabled (or as an operator), use:

```mcfunction
/execute in sabnauticamod:4546b run tp @s 0 45 0
```

Return to the Overworld with:

```mcfunction
/execute in minecraft:overworld run tp @s 0 80 0
```

The custom dimension currently contains only the first crater terrain profile and one biome. Caves, structures, actual map landmarks and gameplay systems are not present yet.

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
- [World-generation profile](docs/WORLDGEN.md)
