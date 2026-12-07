# Implemented functionality

This file records verified functionality only. A planned feature is not an implemented feature.

## Build foundation

| Component | Status | Evidence |
|---|---|---|
| Repository audit | Complete | Initial branch contained only `README.md` |
| Minecraft target | Configured | `minecraft_version=1.21.1` |
| Java target | Configured | Gradle Java toolchain 21 |
| NeoForge dependency | Configured | `neo_version=21.1.268` |
| Mod entry point | Added | `SubnauticaMod.java` |
| Mod metadata | Added | Generated from the template TOML |
| Gradle wrapper | Added | Gradle 9.2.1 wrapper files |
| Gradle build | Passed | GitHub Actions run `47785142432`, commit `7f9d773` |
| Datapack JSON validation | Passed | Same CI run |
| Dedicated-server smoke test | Passed | Same CI run |

## World checkpoint

| Component | Status | Notes |
|---|---|---|
| Dimension resource | Runtime-loaded | `sabnauticamod:4546b` |
| Dimension type | Runtime-loaded | Build range -192..191 |
| Custom chunk-generator registry | Runtime-loaded | `sabnauticamod:crater` |
| Crater terrain profile | Implemented | Central shelf, basin, raised rim and abyss |
| Water fill | Implemented | Low terrain filled to Y=63 |
| Stable terrain sampling | Implemented | Height is a pure function of world X/Z |
| Terrain smoke test | Passed | Central shelf, basin, rim, abyss and deterministic sampling |
| Coordinate biome source | Runtime-loaded | Custom codec with data-driven biome holders |
| Biome definitions | Runtime-loaded | 18 biome JSON resources, including Jellyshroom Caves |
| Biome-region smoke test | Passed | All 12 coordinate classifications |
| Runtime biome selection | Passed | Dedicated server queried all 18 expected biome IDs |
| Pure cave geometry | Implemented and smoke-tested | Ellipsoid chambers and capsule-shaped tunnel volumes |
| Chunk cave adapter | Implemented | Clips cave volumes to chunk bounds and the seabed column |
| Cave carving stage | Implemented | Runs during the AIR carver stage after base terrain generation |
| Cave fill | Implemented | Carved terrain blocks are replaced by source water; bedrock is preserved |
| Jellyshroom Caves | Server-tested | Two chambers, connector and two seabed access shafts |
| Lost River | Server-tested | Deep chamber pair, connector and seabed access shaft |
| Lava Zone | Server-tested | Deep chamber pair, connector and long access shaft |
| Floating Island and Mountain Island | First pass implemented | Fixed-coordinate elevated landforms with terrestrial vegetation |
| Underwater Islands | First pass implemented | Three fixed-coordinate submerged seamounts |
| Biome flora placement | First pass implemented | Deterministic biome palettes, kelp-like growths, mushroom-tree silhouettes and cave-floor accents |
| Landmark placement | First pass implemented | 10 lifepods, 37 wreck sites, 5 Degasi habitats, 35 alien sites and an Aurora hull reconstruction |
| Dedicated Subnautica flora models | Not implemented | Current flora uses vanilla Minecraft block stand-ins |
| Full structure interiors and original meshes | Not implemented | Current wrecks, pods, bases and alien sites are block reconstructions
| Passage/shaft water checks | Passed | CI checked actual water blocks in 3 chamber centers, 3 passages and 3 access shafts |
| Chunk-edge geometry enumeration | Passed | Pure smoke-test verified cave cells at X=1007 and X=1008 in adjacent chunks |
| Dedicated-server cave checks | Passed | GitHub Actions run `47783963399` |
| Runtime chunk-border continuity | Pending | Need to inspect generated blocks across chunk boundaries in-game/server |
| Client visual test | Pending | Cave entrances, passage continuity and biome visuals need in-game inspection |
| Complete cave networks | Not implemented | Current volumes are first-pass hand-authored approximations |
| Full game-map fidelity | Not implemented | Current radial profile and cave coordinates are not a surveyed original map |
| Full map fidelity | Not implemented | Current world remains a first-pass procedural approximation; surveyed terrain, all cave entrances, custom structure interiors and species-specific models remain future work |

## Items and scanning

| Component | Status | Notes |
|---|---|---|
| Scanner item registration | Implemented | `sabnauticamod:scanner` |
| Scanner icon and model | Added | Custom 32x32 pixel-art texture |
| Scanner crafting recipe | Added | Copper, iron, redstone and glass |
| Block scanning | Implemented and server-compiled | Right-click records the block registry ID |
| Living entity scanning | Implemented and server-compiled | Right-click records the entity-type registry ID |
| Duplicate prevention | Tested | Existing ID does not increase discovery count |
| Discovery count | Tested | Ledger reports the number of unique discoveries |
| Per-player persistent NBT ledger | Tested | Scan entries survive an NBT copy/reload check |
| PDA journal UI and scan animation | Not implemented | The current scanner records IDs and displays an action-bar message |
| Blueprint unlock progression | Not implemented | Scan entries do not unlock recipes yet |

## Gameplay

| System | Status |
|---|---|
| Creatures, models, animations and AI | Not implemented |
| Oxygen, depth, pressure and temperature | Not implemented |
| Seamoth, Prawn Suit, Cyclops and rocket | Not implemented |
| Habitat construction and power | Not implemented |
| Sound, visual effects and gameplay UI | Not implemented |
| Multiplayer gameplay synchronization | Not implemented |

## Verification policy

A component is marked complete only after:
1. Its code and required resources exist.
2. The project compiles.
3. Relevant client and dedicated-server behavior has been tested.
4. Save/load behavior is checked when the feature persists world or player data.
5. The corresponding roadmap entry and test notes are updated.
