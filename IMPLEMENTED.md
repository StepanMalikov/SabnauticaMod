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
| CI build | Passed | GitHub Actions run for commit `367358a` |
| Local build | Not run here | No local project checkout in this environment |

## World checkpoint

| Component | Status | Notes |
|---|---|---|
| Dimension resource | Added | `sabnauticamod:4546b` |
| Dimension type | Added | 384-block build height, overworld skylight/effects |
| Safe Shallows biome resource | Added | Water/fog colors and underwater feature references |
| Datapack JSON validation | Added | `python tools/validate_worldgen.py` |
| Worldgen runtime loading | Pending | Must be checked in a Minecraft 1.21.1 NeoForge launch |
| Crater-specific terrain | Not implemented | Current dimension intentionally uses vanilla overworld noise |
| Full biome layout | Not implemented | Dimension currently has one fixed biome |
| Aurora, islands, Lost River and lava zones | Not implemented | Planned worldgen milestones |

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
