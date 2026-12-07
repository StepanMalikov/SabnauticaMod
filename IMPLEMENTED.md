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
| Gradle build | Passed | GitHub Actions run `47782103476`, commit `8a2bc1e` |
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
| Stable chunk-border sampling | Implemented in profile | Height is a pure function of world X/Z |
| Geometry smoke test | Passed | Checks central shelf, basin, rim, abyss and determinism |
| Coordinate-based biome source | Runtime-loaded | Registered as `sabnauticamod:crater` |
| Data-driven biome definitions | Runtime-loaded | 11 biome JSON resources decoded by the dimension |
| Biome layout smoke test | Passed | Checks all 11 coordinate regions in `CraterBiomeLayout` |
| Runtime biome selection test | Passed | Dedicated server checked all 11 expected biome IDs through `ServerLevel.getBiome` |
| Center seabed/water/air checks | Passed | Sand Y=27, water Y=40, air Y=70 |
| Client visual test | Pending | Needs in-game inspection |
| Full game-map fidelity | Not implemented | Current radial profile is an approximation |
| Multiple cave networks | Not implemented | Lost River/Lava regions are assigned below ground; caves are not carved |
| Aurora, islands and wreck structures | Not implemented | Landmark generation is planned |

### Biome selection samples

The dedicated-server smoke test checks:
- Safe Shallows at (0, 40, 0)
- Kelp Forest at (800, 40, 0)
- Grassy Plateaus at (1100, 40, 0)
- Mushroom Forest at (-1450, 40, -300)
- Sparse Reef at (-1450, 40, 300)
- Grand Reef at (-1900, 40, 500)
- Blood Kelp at (-1900, 40, -500)
- Crash Zone at (1900, 40, 500)
- Dunes at (2200, 40, -200)
- Lost River at (300, -120, 300)
- Lava Zone at (300, -160, 300)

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
