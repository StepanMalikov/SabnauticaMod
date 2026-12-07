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
| Previous dimension/biome build | Passed | GitHub Actions run `47781670431` |
| Previous 11-biome server check | Passed | Dedicated server selected all 11 prior biome regions |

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
| Coordinate biome source | Runtime-loaded | Custom codec with data-driven biome holders |
| Surface/deep biome definitions | Added | 12 biome JSON resources, including Jellyshroom Caves |
| Previous biome mapping test | Passed | Run `47782103476` checks all 11 biome regions before Jellyshroom was added |
| Cave geometry profile | Added, runtime test pending | Ellipsoid chambers and capsule-shaped connecting tunnels |
| Cave water carving | Added, runtime test pending | Runs during the AIR carving pass and fills cave cells with source water |
| Jellyshroom chamber and entrance | Added, runtime test pending | First chamber system around radius 1,000 |
| Lost River chamber and branch | Added, runtime test pending | Deep outer cave around radius 2,050 |
| Lava Zone chamber and shaft | Added, runtime test pending | Deep inner cave around radius 350-520 |
| Cave volume smoke tests | Added, build pending | Checks representative points and non-cave space |
| Dedicated-server cave tests | Added, CI pending | Generates three cave chunks and checks biome plus water |
| Client visual test | Pending | Needs in-game inspection |
| Full game-map fidelity | Not implemented | Current radial profile is an approximation |
| Complete cave networks | Not implemented | Only first chambers and access shafts exist |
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
