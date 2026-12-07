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
| Initial Gradle build | Passed | GitHub Actions run for commit `367358a` |
| Dimension/biome datapack JSON check | Passed | CI run for commit `974d12a` |
| Current crater-generator build | Pending | CI run is triggered by the current commit |

## World checkpoint

| Component | Status | Notes |
|---|---|---|
| Dimension resource | Added | `sabnauticamod:4546b` |
| Dimension type | Added | Build range -192..191, overworld skylight |
| Safe Shallows biome resource | Added | Water/fog colors and underwater feature references |
| Custom chunk-generator registry | Added | `sabnauticamod:crater` |
| Crater terrain profile | Added | Central shelf, outer basin, raised rim and abyss |
| Water fill | Added | Low terrain is filled to Y=63 |
| Stable chunk-border sampling | Designed into profile | Height is a pure function of world X/Z |
| Geometry smoke test | Added | Gradle `check` runs `verifyCraterProfile` |
| Datapack JSON validation | Added | `python tools/validate_worldgen.py` |
| Runtime dimension loading | Pending | Requires a NeoForge game launch |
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
