# Development roadmap

The roadmap tracks the intended full project. Checkboxes represent completed work, not aspirations.

## 1. Foundation and dimension architecture

- [x] Configure Minecraft 1.21.1, Java 21 and NeoForge 21.1.x.
- [x] Add the mod entry point and Gradle wrapper.
- [x] Pass the initial GitHub Actions Gradle build.
- [x] Add the `sabnauticamod:4546b` dimension resource.
- [x] Add the Subnautica dimension type and initial biome resource.
- [x] Add JSON validation for worldgen registry references.
- [x] Register a custom server-safe chunk generator.
- [x] Implement and smoke-test the first deterministic crater height profile.
- [x] Verify dimension registry loading on a NeoForge dedicated server.
- [x] Verify center-chunk generation and the seabed/water/air column.
- [x] Verify the custom biome-source registry and 11 biome resources on a dedicated server.
- [x] Verify runtime biome selection at representative coordinates for all 11 regions.
- [ ] Verify dimension rendering and teleport flow in a NeoForge client.
- [ ] Define world/save migration policy.
- [ ] Replace the approximate crater profile with a reference-coordinate map.

## 2. Crater world generation

- [x] Implement a first-pass central basin, raised rim and outer abyss.
- [x] Fill low terrain with water to a fixed sea level.
- [ ] Establish verified reference coordinate system and scale.
- [ ] Implement more detailed shelves, ridges and trenches from reference geography.
- [ ] Implement underwater caves and vertical shafts.
- [ ] Implement biome-dependent seabed materials and decoration.
- [ ] Place major landmarks and wreck sites through deterministic world features.
- [ ] Add chunk-boundary and seed-repeatability tests.
- [ ] Profile chunk generation and server performance.

## 3. Biomes and environment

- [x] Add 11 data-driven biome definitions.
- [x] Implement and register the coordinate-based biome source.
- [x] Validate all biome resources and source references.
- [x] Verify runtime biome selection on a dedicated server.
- [ ] Verify visual biome boundaries in a client.
- [ ] Add biome-specific terrain materials and decoration.
- [ ] Add Jellyshroom Caves and other cave systems.
- [ ] Add Lost River, inactive/lava zones and Lava Lakes cave geometry.
- [ ] Add temperature, visibility, ambient effects and biome audio.

## 4. Creatures

- [ ] Shared creature attributes, navigation and animation framework.
- [ ] Passive and small fauna.
- [ ] Medium fauna and predators.
- [ ] Large fauna and leviathans.
- [ ] Creature reactions, territory, fear, hunting and combat behavior.
- [ ] Original models, UVs, textures, rigs and animations.
- [ ] Multiplayer tracking and performance tests.

## 5. Items, resources and technology

- [ ] Resource nodes and harvesting.
- [ ] Raw materials and processed materials.
- [ ] Scanner and scan database.
- [ ] Blueprints and unlock progression.
- [ ] Tools, batteries, fins, tanks and suits.
- [ ] Fabricator and crafting recipes.
- [ ] Upgrade modules and equipment slots.

## 6. Vehicles

- [ ] Shared vehicle physics, input and synchronization.
- [ ] Seamoth.
- [ ] Prawn Suit with walking and arm tools.
- [ ] Cyclops with piloting, interior and onboard systems.
- [ ] Neptune rocket and launch progression.
- [ ] Vehicle damage, power, upgrades and docking.

## 7. Habitats and construction

- [ ] Habitat pieces and placement rules.
- [ ] Modular room connections and airtightness.
- [ ] Hatches, windows, corridors and foundations.
- [ ] Power generation, storage and distribution.
- [ ] Interior modules, storage and fabrication.
- [ ] Server-side placement validation and persistence.

## 8. Survival and gameplay systems

- [ ] Oxygen consumption and equipment capacity.
- [ ] Depth and pressure limits.
- [ ] Temperature and environmental damage.
- [ ] Health, hunger, thirst and recovery.
- [ ] Resource collection and inventory progression.
- [ ] Scanning, discovery log and progression gates.

## 9. Audio, effects and interface

- [ ] Underwater ambience and creature audio.
- [ ] Bubbles, particles, light scattering and water effects.
- [ ] Scanner and PDA interfaces.
- [ ] Vehicle HUDs and cockpit interaction.
- [ ] Accessibility, controls and configuration.

## 10. Optimization and release testing

- [ ] Dedicated-server and multiplayer test matrix.
- [ ] Chunk generation profiling and caching.
- [ ] Entity AI and rendering profiling.
- [ ] Save compatibility and upgrade tests.
- [ ] Clean install and modpack compatibility tests.
- [ ] Release build, changelog and installation guide.
