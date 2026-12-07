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
| Gradle build | Passed | GitHub Actions run `47783194526`, commit `8d634bd` |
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
| Biome definitions | Runtime-loaded | 12 biome JSON resources, including Jellyshroom Caves |
| Biome-region smoke test | Passed | All 12 coordinate classifications |
| Runtime biome selection | Passed | Dedicated server queried all 12 expected biome IDs |
| Pure cave geometry | Implemented and smoke-tested | Ellipsoid chambers and capsule-shaped tunnel volumes |
| Chunk cave adapter | Implemented | Clips cave volumes to chunk bounds and the seabed column |
| Cave carving stage | Implemented | Runs during the AIR carver stage after base terrain generation |
| Cave fill | Implemented | Carved terrain blocks are replaced by source water; bedrock is preserved |
| Jellyshroom Caves | Server-tested | Two chambers, connector and two seabed access shafts |
| Lost River | Server-tested | Deep chamber pair, connector and seabed access shaft |
| Lava Zone | Server-tested | Deep chamber pair, connector and long access shaft |
| Dedicated-server cave checks | Passed | CI run `47783194526` confirmed water at all three chamber centers |
| Client visual test | Pending | Cave entrances, passage continuity and biome visuals need in-game inspection |
| Complete cave networks | Not implemented | Current volumes are first-pass hand-authored approximations |
| Full game-map fidelity | Not implemented | Current radial profile and cave coordinates are not a surveyed original map |
| Aurora, islands and wreck structures | Not implemented | Landmark generation is planned |

## Cave geometry currently in the world

| System | Main chamber center(s) | Current shape |
|---|---|---|
| Jellyshroom Caves | (1000,-100,0), (1210,-115,160) | Two ellipsoid rooms, connector and two vertical access shafts |
| Lost River | (2050,-155,400), (2080,-158,600) | Deep chambers, tunnel and access shaft |
| Lava Zone | (350,-165,-350), (520,-172,-420) | Deep chambers, connector and long shaft |

The dedicated-server smoke test checks actual water blocks at the representative chamber centers and verifies the corresponding biome IDs. It does not yet prove every passage is walkable/swimmable or inspect the caves visually.

## Gameplay

| System | Status |
|---|---|
| Creatures, models, animations and AI | Not implemented |
| Items, resources, scanner and blueprints | Not implemented |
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
