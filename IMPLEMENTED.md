# Implemented functionality

This file records verified functionality only. A planned feature is not an implemented feature.

## Foundation

| Component | Status | Evidence |
|---|---|---|
| Repository audit | Complete | Initial branch contained only `README.md` |
| Minecraft target | Configured | `minecraft_version=1.21.1` |
| Java target | Configured | Gradle Java toolchain 21 |
| NeoForge dependency | Configured | `neo_version=21.1.268` |
| Mod entry point | Added | `SubnauticaMod.java` |
| Mod metadata | Added | Generated from `src/main/templates/META-INF/neoforge.mods.toml` |
| Gradle wrapper | Being added | Wrapper scripts and JAR are in this foundation change |
| CI build workflow | Being added | GitHub Actions build workflow |
| Local build | Not yet verified | Requires a successful Gradle build |
| CI build | Pending | Requires GitHub Actions run |

## Gameplay

| System | Status |
|---|---|
| Custom Subnautica dimension / crater map | Not implemented |
| Biomes and cave generation | Not implemented |
| Aurora, islands, wrecks and Lost River | Not implemented |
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
