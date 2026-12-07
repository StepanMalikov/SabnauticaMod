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
| Gradle build | Passed | GitHub Actions run for commit `ae8505e` and later |
| Datapack JSON validation | Passed | CI run for commit `4a3c767` |

## World checkpoint

| Component | Status | Notes |
|---|---|---|
| Dimension resource | Added and runtime-loaded | `sabnauticamod:4546b` |
| Dimension type | Added | Build range -192..191, overworld skylight |
| Safe Shallows biome resource | Added and runtime-loaded | Water/fog colors and underwater feature references |
| Custom chunk-generator registry | Added and runtime-loaded | `sabnauticamod:crater` |
| Crater terrain profile | Added | Central shelf, outer basin, raised rim and abyss |
| Water fill | Added | Low terrain is filled to Y=63 |
| Stable chunk-border sampling | Designed into profile | Height is a pure function of world X/Z |
| Geometry smoke test | Passed | Gradle `check` runs `verifyCraterProfile` |
| Datapack JSON validation | Passed | `python tools/validate_worldgen.py` |
| Dedicated-server dimension test | Passed | CI run `47780434942`; dimension loaded and center chunk was generated |
| Center seabed/water/air checks | Passed | Sand at Y=27, water at Y=40, air at Y=70 |
| Client visual test | Pending | Needs an in-game client inspection |
| Full game-map fidelity | Not implemented | Current radial profile is an approximation |
| Multiple biome regions | Not implemented | One fixed biome is active |
| Custom cave networks | Not implemented | Vanilla carvers intentionally disabled |
| Aurora, islands, wrecks and Lost River | Not implemented | Landmark generation is planned |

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
