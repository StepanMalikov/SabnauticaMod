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
| Previous Gradle build | Passed | GitHub Actions run `47780434942` |
| Previous dedicated-server smoke test | Passed | Dimension loaded and center chunk checks passed |
| Current 11-biome build | Pending | CI run triggered by the current commit |

## World checkpoint

| Component | Status | Notes |
|---|---|---|
| Dimension resource | Runtime-loaded | `sabnauticamod:4546b` |
| Dimension type | Runtime-loaded | Build range -192..191 |
| Custom chunk-generator registry | Runtime-loaded | `sabnauticamod:crater` |
| Crater terrain profile | Implemented | Central shelf, basin, raised rim and abyss |
| Water fill | Implemented | Low terrain filled to Y=63 |
| Stable chunk-border sampling | Implemented in profile | Height is a pure function of world X/Z |
| Geometry smoke test | Passed in prior build | Checks central shelf, basin, rim, abyss and determinism |
| Dedicated-server dimension test | Passed in prior build | CI run `47780434942` |
| Center seabed/water/air checks | Passed in prior build | Sand Y=27, water Y=40, air Y=70 |
| Coordinate-based biome source | Added, runtime test pending | Registered `sabnauticamod:crater` biome source |
| Data-driven biome definitions | Added, runtime test pending | 11 biome JSON resources |
| Biome-region smoke tests | Added, build pending | Checks all 11 region classifications |
| Client visual test | Pending | Needs in-game inspection |
| Full game-map fidelity | Not implemented | Current radial profile is an approximation |
| Multiple cave networks | Not implemented | Lost River/Lava biomes are reserved; caves not carved |
| Aurora, islands and wreck structures | Not implemented | Landmark generation is planned |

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
