# Architecture

## Current state

The codebase has a NeoForge entry point, a registered custom chunk generator, and datapack resources for the 4546B dimension and its initial biome. Most gameplay modules remain planned, not implemented.

## Runtime boundaries

### Common / server-safe code

Common code may be loaded by both logical sides. It owns registries, shared data types, serialization, gameplay rules and server-authoritative state.

Current implementation:
- `SubnauticaMod`: mod entry point, generator registry and optional dedicated-server smoke test.
- `worldgen.CraterTerrain`: deterministic X/Z terrain profile.
- `worldgen.CraterChunkGenerator`: server-safe chunk fill, base-height and base-column implementation.

The dedicated-server smoke test is enabled only by a Gradle run property used in CI. It verifies dimension lookup, central chunk generation, and the expected center seabed/water/air blocks, then cleanly shuts down the test server.

Planned packages:

- `registry`: deferred registries and bootstrap.
- `world`: dimension, biome and world-generation definitions.
- `entity`: creature types, attributes, navigation and shared entity state.
- `item`: tools, resources, equipment and recipes.
- `survival`: oxygen, pressure, temperature and player state.
- `vehicle`: vehicle entities, controls, modules and persistence.
- `habitat`: build pieces, connections and power networks.
- `scan`: scan definitions, progress and discovery data.
- `network`: versioned client/server messages and validation.

### Client-only code

Client code owns model layers, renderers, animation controllers, key mappings, HUDs, screens, particles and client audio. Client-only classes must not be referenced from common initialization paths.

Planned package: `client`.

## Authority and synchronization

- The logical server is authoritative for terrain generation, oxygen, damage, resource extraction, creature AI, vehicle state, habitat placement and persistent progression.
- Clients send intent, not trusted results. The server validates range, permissions, inventory, cooldowns and world state.
- Synchronize only the state needed for rendering and interaction.
- Keep packet payloads bounded and versioned.
- Dedicated-server startup must never load client renderer or screen classes.

## World generation

- Generation must be deterministic for a world seed and dimension settings.
- Separate large-scale geography from biome decoration and landmark placement.
- Keep expensive terrain sampling out of per-tick entity logic.
- Important landmarks need stable placement rules and chunk-safe structure placement.
- Preserve dimension and generator settings in world data to protect save compatibility.
- The current crater profile is coordinate-deterministic and does not yet include caves or region-specific biome distribution.

## Data and persistence

- Use registries and data files for content definitions where appropriate.
- Use explicit codecs or saved data for persistent world state.
- Version serialized data and provide migration paths before changing formats.
- Do not store mutable per-world state in static fields.

## Assets

- Each model should have a source project, exported runtime model, texture, license/provenance record and animation notes.
- Prefer shared render/animation infrastructure over per-entity duplicated render code.
- Keep source authoring files out of the shipped JAR.
- Do not include extracted Subnautica assets unless redistribution rights are confirmed.

## Performance targets

- Profile before optimizing.
- Avoid unbounded entity scans and per-tick allocations.
- Use chunk-aware and distance-aware AI updates.
- Cache expensive static world samples.
- Test both integrated and dedicated-server execution.
