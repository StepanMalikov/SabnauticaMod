# Subnautica Mod

A large-scale underwater exploration mod for **Minecraft Java Edition 1.21.1**, built on **NeoForge 21.1.x** and **Java 21**.

The goal is to create an exploration-focused adventure with a coherent ocean world, fauna, technology, submersibles, habitats and survival systems.

## Current verified state

The development branch contains a standalone **4546B** dimension with a deterministic crater terrain generator and **37 registered biome regions**. Each region has its own biome resource and dedicated seabed block, with per-biome flora palettes.

The current content foundation includes:

- **37 biomes/regions**, each with its own floor block, block model, item model, texture, loot table and localized names.
- **50 flora blocks** with 32×32 pixel-art PNG textures, crossed cutout models and waterlogged placement.
- **53 aquatic fauna species** registered as water-creature entity types, with per-species attributes and 53 unique 64×64 PNG skins.
- Client renderers for all registered fauna, using 14 shared voxel body-shape families and first-pass fin, tail, limb, tentacle and segment animation.
- Basic aquatic AI: floating, swimming, looking at nearby players and simple melee targeting for aggressive species.
- A handheld scanner that records block/entity registry IDs in the player's persistent NBT discovery ledger.
- First-pass placements for lifepods, wrecks, Degasi habitats, alien facilities, the Aurora hull, the QEP access bay and selected flora landmarks.

## Verification

The latest verified GitHub Actions run is [47825584588](https://github.com/StepanMalikov/SabnauticaMod/actions/runs/47825584588), on commit `f41183e`.

It passed datapack validation, the Gradle build, and the NeoForge 1.21.1 dedicated-server smoke test. The server verified all 37 biome selections and substrate blocks, water in four cave chambers, four connecting passages and three access shafts, all 50 flora blocks/items, all 53 fauna entity types and attributes, representative structures and scanner-ledger persistence.

The build artifact is available from the [sabnauticamod artifact](https://github.com/StepanMalikov/SabnauticaMod/actions/runs/47825584588/artifacts/16061289123).

## Important limitations

The crater is a **procedural reconstruction**, not a block-for-block import of the original Subnautica heightmap. Biome boundaries, cave routes and structure layouts remain approximations and still need visual comparison in a running client.

The fauna models are first-pass shared rigs from 14 general shape families. Their textures are individual, but the project does **not** yet have original species-specific meshes, complete animations or a full predator/prey ecosystem. Water spawn-placement predicates are registered; per-biome weighted natural spawn tables and in-game population balancing still need work.

The scanner currently records discoveries and displays a short message. The full PDA journal, scanning progress animation and blueprint unlock progression are not implemented. Vehicles, habitat construction, oxygen/depth/pressure survival systems, full crafting progression and multiplayer synchronization are also future work.

## Requirements

- Minecraft Java Edition 1.21.1
- Java Development Kit 21
- NeoForge 21.1.x (the development workspace currently targets 21.1.268)

## Build on Windows

```powershell
java -version
.\gradlew.bat build
```

The build validates datapack JSON and runs smoke tests for the crater terrain, all 37 biome regions, cave geometry, cave connections, chunk-edge enumeration and the scanner ledger. GitHub Actions additionally launches a dedicated server and checks the custom dimension and representative world content. The mod JAR is written to `build/libs/`.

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

## Scanner

Craft the scanner with the shaped recipe using copper, iron, redstone and glass. Hold it and right-click a block or living creature to record that registry ID in your personal discovery ledger. Duplicate discoveries do not increase the count. The ledger is saved in the player's persistent entity data.

The PDA interface, scan-time bar, unlock progression and detailed creature research remain future work.

## Project rules

- Use NeoForge APIs only. Do not mix Forge and NeoForge classes or event buses.
- Keep gameplay simulation authoritative on the logical server.
- Isolate rendering, key bindings and client UI in client-only code.
- Do not mark a feature as complete until it is implemented and tested.
- Prefer data-driven definitions for content that should be extended without Java changes.
- Preserve existing work and make changes in focused commits.
- Record implementation and verification status in the project documentation.

## Assets and licensing

The project must not redistribute Subnautica game assets unless their use and redistribution are explicitly permitted. Current flora, substrate and fauna textures are original procedural pixel-art assets. Models, sounds and other assets should be original or separately licensed. Asset provenance and licenses must be recorded before they are added.

## Documentation

- [Implemented features and verification](IMPLEMENTED.md)
- [Development roadmap](ROADMAP.md)
- [Architecture and module boundaries](docs/ARCHITECTURE.md)
- [World-generation profile](docs/WORLDGEN.md)
