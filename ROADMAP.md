# Development roadmap

The roadmap tracks the intended full project. Checkboxes represent completed work, not aspirations.

## 1. Foundation and dimension architecture

- [x] Configure Minecraft 1.21.1, Java 21 and NeoForge 21.1.x.
- [x] Add the mod entry point and Gradle wrapper.
- [x] Pass the GitHub Actions Gradle build.
- [x] Add the `sabnauticamod:4546b` dimension resource.
- [x] Add the Subnautica dimension type and custom chunk generator.
- [x] Add JSON validation for worldgen registry references.
- [x] Verify dimension registry loading on a NeoForge dedicated server.
- [x] Verify crater terrain, water and air columns on a dedicated server.
- [x] Register a coordinate-based biome source and all 37 biome-region definitions.
- [x] Verify all 37 biome IDs and substrate blocks through the dedicated server.
- [x] Verify water in four cave chambers, four connecting passages and three access shafts.
- [x] Verify 53 fauna entity types and their attributes on the dedicated server.
- [ ] Verify dimension rendering, fauna models, cave entrances and teleport flow in a NeoForge client.
- [ ] Define world/save migration policy.

## 2. Crater world generation

- [x] Implement first-pass biome-aware seabed heights, ridges, shelves, crater rim and outer abyss.
- [x] Fill low terrain with water to a fixed sea level.
- [x] Add 37 dedicated biome substrate blocks with separate textures and item forms.
- [x] Add 50 original flora blocks with biome-specific palettes and textures.
- [x] Add deterministic Jellyshroom, Lost River, Lava Zone and PCF cave chambers/passages/access routes.
- [x] Carve cave volumes during the AIR carver stage and fill them with source water.
- [x] Add pure geometry tests for cave cells across adjacent chunk boundaries.
- [x] Add first-pass Floating Island, Mountain Island, Underwater Islands and QEP underwater bay terrain.
- [x] Add first-pass placements for lifepods, wrecks, Degasi habitats, alien facilities, Aurora and selected flora landmarks.
- [ ] Verify generated cave blocks remain continuous on both sides of many chunk boundaries.
- [ ] Inspect each biome, cave entrance and passage visually in a NeoForge client.
- [ ] Replace approximate cave coordinates with a documented surveyed reference map.
- [ ] Expand cave geometry into a continuous, visually map-accurate network.
- [ ] Replace block-reconstruction structures with detailed interiors and species-faithful original meshes.
- [ ] Replace the approximate crater profile with a surveyed terrain heightmap.
- [ ] Profile chunk generation and server performance.

## 3. Biomes and environment

- [x] Add 37 data-driven biome-region definitions.
- [x] Implement coordinate-based biome classification for all 37 regions.
- [x] Give each region its own substrate block and localized name.
- [x] Assign biome-specific flora palettes and validate block/item tags.
- [x] Disable generic vanilla seagrass/kelp generation in the Subnautica biome resources.
- [ ] Verify visual biome boundaries, fog and water palette transitions in a client.
- [ ] Add temperature, visibility, ambient effects and biome audio.
- [ ] Add more map-specific mineral deposits, crystals, river vegetation and lava-zone materials.

## 4. Creatures

- [x] Register 53 aquatic fauna species as NeoForge water-creature entity types.
- [x] Register per-species health, movement and attack attributes.
- [x] Register water-animal spawn-placement predicates for the fauna types.
- [x] Add one unique 64×64 PNG skin for each of the 53 species.
- [x] Register a client renderer for every species.
- [x] Add 14 reusable voxel shape families for the initial species rigs.
- [x] Add first-pass procedural fin, tail, limb, tentacle and body-segment animation.
- [x] Add baseline floating/swimming/look behavior and player-targeting melee for aggressive species.
- [ ] Add weighted biome spawn tables and tune population density; placement predicates alone do not populate biomes.
- [ ] Replace shared family rigs with species-specific original meshes, UVs and animations.
- [ ] Add feeding, schooling, flee, territory and predator/prey behaviors.
- [ ] Add leviathan-specific combat, patrol and interaction logic.
- [ ] Verify entity rendering, animation and spawning in a NeoForge client.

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
- [ ] Add resource nodes, harvesting and processed materials.
- [ ] Add tools, batteries, fins, tanks and suits.
- [ ] Add fabricator recipes and upgrade modules.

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

- [x] Dedicated-server smoke test for the custom dimension, all 37 biome selections, representative cave water, flora, fauna and structures.
- [ ] Dedicated-server and multiplayer test matrix beyond the current smoke test.
- [ ] Chunk generation profiling and caching.
- [ ] Entity AI and rendering profiling.
- [ ] Save compatibility and upgrade tests.
- [ ] Clean install and modpack compatibility tests.
- [ ] Full client visual inspection and bug-fix pass.
- [ ] Release build, changelog and installation guide.
