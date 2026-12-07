# Subnautica Mod

A large-scale underwater exploration mod for **Minecraft Java Edition 1.21.1**, built on **NeoForge** and **Java 21**.

The goal is to create an exploration-focused adventure with a coherent ocean world, creatures, technology, submersibles, habitats and survival systems.

## Current development status

The development branch contains the NeoForge foundation, a deterministic first-pass crater terrain generator, a coordinate-based biome source with 12 data-driven biome definitions, the first water-filled cave chambers/passages/access shafts, and a working handheld scanner.

The custom `sabnauticamod:4546b` dimension creates a shallow central shelf, a deeper outer basin, a raised circular rim and a deep outer drop-off. Water fills low terrain to sea level 63. The exact radii and shape are an initial approximation, **not a verified recreation of Subnautica's original map**.

The biome source maps the surface regions and reserves deep areas for Jellyshroom Caves, Lost River and Lava Zone. The cave generator carves deterministic chamber ellipsoids and capsule-shaped connecting passages during the AIR carver stage, replacing carved terrain blocks with source water.

The scanner can scan blocks and living creatures with right-click. It records their registry IDs in the player's persistent NBT, ignores duplicate discoveries and displays the total number of discoveries. It has a custom icon and a crafting recipe using copper, iron, redstone and glass.

**Verified in CI:** a real NeoForge 1.21.1 dedicated server loaded the dimension, generated the central seabed, selected all 12 expected biome IDs, and confirmed water in three cave chambers, three connecting passages and three access shafts. The same server test verifies scanner ledger behavior for block/entity IDs, duplicate prevention, discovery counts and NBT copy/reload.

This is still an early gameplay foundation. The PDA/discovery journal screen, scanner progress animations, blueprint unlock progression, visual client testing, accurate cave/map layout, fauna models/AI, Aurora/wreck structures, vehicles, oxygen/depth/pressure systems and base construction remain future work.

See [IMPLEMENTED.md](IMPLEMENTED.md), [ROADMAP.md](ROADMAP.md) and [docs/WORLDGEN.md](docs/WORLDGEN.md).

## Requirements

- Minecraft Java Edition 1.21.1
- Java Development Kit 21
- NeoForge 21.1.x (the development workspace currently targets 21.1.268)

## Build on Windows

```powershell
java -version
.\gradlew.bat build
```

The build validates datapack JSON and runs smoke tests for the crater's terrain, cave volumes, cave passages, chunk-edge geometry, biome regions and scanner ledger. GitHub Actions also launches a dedicated server and checks the dimension, all 12 biome IDs, water-filled cave chambers/passages/access shafts and persistent scanner data. The mod JAR is written to `build/libs/`.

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

Craft the scanner with a shaped recipe using copper ingot, iron ingots, redstone and a glass pane. Hold it and right-click a block or a living creature to record that registry ID in your personal discovery ledger. The action-bar message tells you whether it is a new discovery and shows your total.

The ledger is saved in the player's persistent entity data. The scanner records identifiers only; the full PDA interface, scan-time bar, unlock progression and detailed creature research are not implemented yet.

## Latest verified build

- [GitHub Actions build and dedicated-server tests](https://github.com/StepanMalikov/SabnauticaMod/actions/runs/47785142432)
- [Download the built JAR artifact](https://github.com/StepanMalikov/SabnauticaMod/actions/runs/47785142432/artifacts/16044756434)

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
