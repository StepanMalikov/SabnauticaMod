# Architecture

## Current state

The codebase has a NeoForge entry point, a registered custom chunk generator, a coordinate-based biome source, a deterministic crater terrain profile, first-pass underwater cave volumes and a server-authoritative handheld scanner.

## Runtime boundaries

### Common / server-safe code

Common code may be loaded by both logical sides. It owns registries, shared data types, serialization, gameplay rules and server-authoritative state.

Current implementation:
- `worldgen.CraterTerrain`: deterministic X/Z terrain profile.
- `worldgen.CraterChunkGenerator`: server-safe chunk fill, base-height/base-column lookup and cave-carver integration.
- `worldgen.CraterBiomeLayout`: deterministic coordinate-to-region mapping.
- `worldgen.CraterBiomeSource`: registry-codec-backed biome source using datapack biome holders.
- `worldgen.CraterCaveGeometry`: pure Java ellipsoid and tunnel-capsule definitions, plus chunk-clipped cave-cell enumeration.
- `worldgen.CraterCaveProfile`: Minecraft chunk adapter that replaces cave cells with source water and preserves bedrock.
- `item.ScannerItem`: logical-server block/entity interaction handlers for scanning.
- `scan.ScanLedger`: per-player persistent NBT registry-ID ledger with duplicate prevention.
- `registry.ModItems`: deferred item registration and creative-tab integration.
- `SubnauticaMod`: registry bootstrap and dedicated-server smoke tests.

The scanner does not trust client-side scan results. Block/entity interactions are handled on the logical server; only the target registry ID and discovery category are persisted. The player's persistent entity data holds the unique discovery set. The current feedback is an action-bar translation message; a PDA screen and scan animation are planned separately.

The dedicated-server test verifies the dimension, central terrain column, all 12 biome IDs, actual water blocks at representative chamber/passage/shaft positions, and add/duplicate/count/NBT-copy behavior of the scanner ledger.

### Client-only code

Client code owns model layers, renderers, animation controllers, key mappings, HUDs, screens, particles and client audio. Client-only classes must not be referenced from common initialization paths.

Planned package: `client`.

## Authority and synchronization

- The logical server is authoritative for terrain, cave carving, scanning, oxygen, damage, resource extraction, creature AI, vehicle state, habitat placement and persistent progression.
- Clients send interaction intent, not trusted scan results. The server resolves the target registry ID and updates the player's persistent discovery set.
- Synchronize only the state needed for rendering and interaction.
- Keep packet payloads bounded and versioned.
- Dedicated-server startup must never load client renderer or screen classes.

## World generation

- Generation must be deterministic for a world seed and dimension settings.
- Separate large-scale geography from biome decoration and landmark placement.
- Keep expensive terrain sampling out of per-tick entity logic.
- Important landmarks need stable placement rules and chunk-safe structure placement.
- Preserve dimension and generator settings in world data to protect save compatibility.
- The current crater profile, biome regions and cave volumes are coordinate-deterministic approximations; they are not yet a reference-accurate map.
- Cave carving runs during the AIR carver stage and replaces cave cells with source water. Bedrock is preserved.
- Cave-cell enumeration clips each cave primitive to the current chunk and local seabed bounds rather than scanning the whole dimension.
- Lost River and Lava biome selection is tied to the current deep cave volumes; expanding those areas requires coordinated changes to the cave geometry and biome layout.

## Data and persistence

- Use registries and data files for content definitions where appropriate.
- Use explicit codecs or saved data for persistent world state.
- Player discovery data is stored in the player's persistent entity NBT under the scanner ledger key.
- Version serialized data and provide migration paths before changing formats.
- Do not store mutable per-world state in static fields.

## Assets

- Each model should have a source project, exported runtime model, texture, license/provenance record and animation notes.
- Prefer shared render/animation infrastructure over per-entity duplicated render code.
- Keep source authoring files out of the shipped JAR.
- Do not include extracted Subnautica assets unless redistribution rights are confirmed.

## Performance targets

- Profile before optimizing.
- Cave carving only checks fixed primitive bounds intersecting the current chunk.
- Avoid unbounded entity scans and per-tick allocations.
- Use chunk-aware and distance-aware AI updates.
- Cache expensive static world samples.
- Test both integrated and dedicated-server execution.
