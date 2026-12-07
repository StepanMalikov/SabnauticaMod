# Development roadmap

The roadmap tracks the intended full project. Checkboxes represent completed work, not aspirations.

## 1. Foundation and dimension architecture

- [x] Configure Minecraft 1.21.1, Java 21 and NeoForge 21.1.x.
- [x] Add the mod entry point and Gradle wrapper.
- [x] Pass the initial GitHub Actions Gradle build.
- [x] Add the `sabnauticamod:4546b` dimension resource.
- [x] Add the Subnautica dimension type and custom chunk generator.
- [x] Add JSON validation for worldgen registry references.
- [x] Verify dimension registry loading on a NeoForge dedicated server.
- [x] Verify the crater center-chunk generation and seabed/water/air column.
- [x] Register a coordinate-based biome source and add 18 biome definitions.
- [x] Verify all 18 biome IDs through the dedicated server.
- [x] Verify water in three cave chambers, three connecting passages and three access shafts.
- [ ] Verify dimension rendering, cave entrances and teleport flow in a NeoForge client.
- [ ] Define world/save migration policy.
- [ ] Replace the approximate crater profile with a reference-coordinate map.

## 2. Crater world generation

- [x] Implement a first-pass central basin, raised rim and outer abyss.
- [x] Fill low terrain with water to a fixed sea level.
- [x] Add deterministic Jellyshroom, Lost River and Lava Zone cave chambers.
- [x] Add connecting cave passages and seabed access shafts to the initial cave volumes.
- [x] Carve cave volumes during the AIR carver stage and fill them with source water.
- [x] Add pure geometry tests for cave cells on both sides of a chunk boundary.
- [ ] Verify generated cave blocks remain continuous on both sides of chunk boundaries.
- [ ] Inspect every entrance and passage in a NeoForge client.
- [ ] Establish verified reference coordinate system and scale.
- [ ] Implement more detailed shelves, ridges and trenches from reference geography.
- [ ] Expand cave geometry into a continuous, map-accurate network.
- [x] Add first-pass biome-dependent seabed materials and deterministic flora decoration.
- [x] Add fixed-coordinate Floating Island, Mountain Island and submerged island landforms.
- [x] Add first-pass deterministic placements for lifepods, wrecks, Degasi habitats, alien sites and the Aurora hull.
- [ ] Replace vanilla flora stand-ins with dedicated species models, textures, growth and harvesting behavior.
- [ ] Replace block-reconstruction structures with detailed interiors, original meshes and map-accurate geometry.
- [ ] Replace the approximate crater shape and radial biome layout with the full surveyed map and all minor regions.
- [ ] Profile chunk generation and server performance.

## 3. Biomes and environment

- [x] Add 18 data-driven biome definitions.
- [x] Implement coordinate-based biome classification for 18 surface and deep regions.
- [x] Verify all 18 biome IDs through the dedicated server.
- [ ] Verify visual biome boundaries in a client.
- [ ] Add biome-specific seabed materials and decoration.
- [ ] Add cave flora, crystals, river vegetation and lava-zone materials.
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

- [x] Add a handheld scanner item and creative-tab registration.
- [x] Add an original scanner icon, item model and crafting recipe.
- [x] Scan blocks and living entity types by registry ID on the logical server.
- [x] Persist unique discoveries in the player's NBT data.
- [x] Prevent duplicate discoveries from increasing the ledger count.
- [x] Verify the scan ledger's add/duplicate/count/persistence behavior on the dedicated server.
- [ ] Add a PDA/discovery journal screen and scan progress animation.
- [ ] Add scan-time, range and equipment upgrade rules.
- [ ] Connect discovered entries to blueprint unlock progression.
- [ ] Resource nodes and harvesting.
- [ ] Raw materials and processed materials.
- [ ] Tools, batteries, fins, tanks and suits.
- [ ] Fabricator and crafting recipes for the remaining equipment.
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
- [ ] PDA and scanner discovery journal interface.
- [ ] Vehicle HUDs and cockpit interaction.
- [ ] Accessibility, controls and configuration.

## 10. Optimization and release testing

- [ ] Dedicated-server and multiplayer test matrix.
- [ ] Chunk generation profiling and caching.
- [ ] Entity AI and rendering profiling.
- [ ] Save compatibility and upgrade tests.
- [ ] Clean install and modpack compatibility tests.
- [ ] Release build, changelog and installation guide.
