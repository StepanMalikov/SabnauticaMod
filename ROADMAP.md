# Development roadmap

The roadmap tracks the intended full project. Checkboxes represent completed work, not aspirations.

## 1. Foundation and dimension architecture

- [ ] Verify clean Gradle build on Java 21.
- [ ] Verify mod loading in a NeoForge 1.21.1 client.
- [ ] Verify dedicated-server startup.
- [ ] Define world/dimension identity, save compatibility and migration policy.
- [ ] Implement the custom dimension and stable world coordinate model.
- [ ] Add automated tests for common code and serialization.

## 2. Crater world generation

- [ ] Establish reference coordinate system and scale.
- [ ] Implement terrain height/depth representation.
- [ ] Generate the main crater geography.
- [ ] Implement islands, shelves, trenches and underwater caves.
- [ ] Place major landmarks and wreck sites through deterministic world features.
- [ ] Test chunk boundaries, server performance and world saving.

## 3. Biomes and environment

- [ ] Safe Shallows and Kelp Forest.
- [ ] Grassy Plateaus, Mushroom Forest and Sparse Reef.
- [ ] Jellyshroom Caves and other cave systems.
- [ ] Grand Reef, Deep Grand Reef and Blood Kelp zones.
- [ ] Crash Zone and Dunes.
- [ ] Lost River, inactive/lava zones and Lava Lakes.
- [ ] Temperature, visibility, ambient effects and biome audio.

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
