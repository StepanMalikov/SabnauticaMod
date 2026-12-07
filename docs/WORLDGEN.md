# 4546B world-generation checkpoint

## Current implementation

The dimension `sabnauticamod:4546b` uses the registered `sabnauticamod:crater` chunk generator.

The generator creates each column from a deterministic function of world X/Z coordinates. The same coordinate always has the same floor height, so neighboring chunks share exact edge heights.

The current vertical build range is Y=-192 through Y=255 (448 blocks). Sea level is Y=63. Low terrain is filled with water; elevated rim terrain remains above the waterline. The additional headroom allows Mountain Island to reach its mapped 155 m peak above sea level without being clipped by the dimension ceiling.

## First-pass radial terrain profile

The center of the map is at (0, 0). The current profile is intentionally simple and serves as a procedural foundation:

| Region | Approximate radius from center | Intended result |
|---|---:|---|
| Central shelf | 0-250 blocks | Shallow central seabed around Y=24 |
| Main basin slope | 250-1,680 blocks | Seabed descends toward roughly Y=-54 |
| Outer basin shelf | 1,450-1,750 blocks | Deeper floor, around Y=-78 |
| Raised crater rim | Centered near 1,840 blocks | High circular ridge, with peak near Y=150 |
| Outer drop-off | 1,980-2,450 blocks | Rapid descent into deep water, clamped near Y=-190 |

Three scales of deterministic value noise add small surface variation. These radii are a first gameplay-oriented approximation. They are **not measured coordinates from the original Subnautica world**.

## Coordinate-based biome map

The biome source evaluates Minecraft quart coordinates as block coordinates, then selects a biome from this deterministic layout:

| Region | Approximate area | Biome |
|---|---|---|
| Central shelf | Radius below 520 | Safe Shallows |
| Inner ring | Radius 520-950 | Kelp Forest |
| Mid basin | Radius 950-1,320 | Grassy Plateaus |
| Northwest mid ring | Radius 1,320-1,720 | Mushroom Forest |
| Western mid ring | Radius 1,320-1,720 | Sparse Reef |
| Southwest outer ring | Radius 1,720-2,200 | Grand Reef |
| Northwest outer ring | Radius 1,720-2,200 | Blood Kelp |
| Eastern outer ring | Radius 1,720-2,200 | Dunes |
| Southeast outer ring | Radius 1,720-2,200 | Crash Zone |
| Deep cave volume | Below Y=-85 and radius 700-1,400 | Jellyshroom Caves |
| Deep outer caves | Below Y=-110 and radius 1,400-2,450 | Lost River |
| Deep inner caves | Below Y=-150 and radius below 700 | Lava Zone |

Twenty-five localized first-pass regions now supplement the twelve core biomes. The additions separate the north-eastern Mushroom Forest, both islands, Crater Edge, the northern Blood Kelp and Blood Kelp Trench, Crash Zone Mesas, Deep Sparse Reef, and named cave regions such as Kelp Forest Caves, Mushroom Forest Caves, Safe Shallows Caves, Grassy Plateaus Caves, Sea Treader's Tunnel Caves, Underwater Islands Caves, Mountains Caves, Bulb Zone Caves, Grand Reef Caves, Dunes Caves, Blood Kelp Caves and Lava Lakes. Coordinates use community-map anchors where available; the ellipses and vertical thresholds remain approximations, not surveyed boundaries.

## First-pass cave volumes

Cave geometry is defined in `CraterCaveGeometry` using deterministic ellipsoids and capsule-shaped tunnels in absolute block coordinates. `CraterCaveProfile` adapts that geometry to Minecraft chunks. The custom chunk generator applies this adapter during the AIR carver stage after base terrain has been generated.

For each chunk, the cave adapter first clips cave primitives to the chunk's X/Z bounds and the local seabed height, then visits only matching cave cells. This keeps carved geometry deterministic on neighboring chunk borders and avoids scanning the entire crater for every chunk. Carved cells are replaced with source water; bedrock is preserved.

The cave network now has an expanded first pass. The revised pass uses the published map coordinates for all four Jellyshroom entrances and the Lost River Junction, Tree Cove, Bone Fields, Ancient Skeleton, Ghost Forest, Mountains Corridor, Blood Kelp Trench and Ghost Canyon approaches:

| System | Approximate chamber centers | Added geometry |
|---|---|---|
| Jellyshroom Caves | (1000,-100,0), (1210,-115,160), (1095,-118,-72), (1275,-126,238) | Four chambers, side rooms, branching tunnels and two access shafts |
| Lost River | (1920,-150,300), (2050,-155,400), (2080,-158,600), (2210,-160,530), (2250,-158,690) | Five chambers, a longer river corridor, side tunnels and access shaft |
| Lava Zone | (250,-166,-470), (350,-165,-350), (520,-172,-420), (650,-174,-500), (455,-170,-620) | Five chambers, perimeter galleries, magma tunnels and long access shaft |
| Deep Grand Reef | (-760,-132,-1030), (-900,-145,-1260) | Two deep pockets and a connecting tunnel |
| Blood Kelp trench | (-1260,-145,760), (-1390,-154,930) | Two trench chambers and a connecting tunnel |

The chamber and tunnel dimensions are first-pass gameplay geometry. The dedicated-server test confirms actual water blocks at representative points in all three chamber centers, all three connectors and all three access shafts. The geometry smoke test also confirms that the cave-cell enumerator finds cells at X=1007 and X=1008 on opposite sides of the chunk boundary between chunks 62 and 63.

This does not yet prove every generated cave block stays continuous across every chunk boundary, or that each route has correct visual headroom. A full client inspection of shaft mouths, passage continuity and overall appearance remains outstanding. The latest expansion adds side chambers and connecting tunnels in Jellyshroom Caves, Lost River and the Lava Zone, plus first-pass pockets in the Deep Grand Reef and Blood Kelp trench. Additional small cave pockets and access shafts are distributed around the Kelp Forest, Grassy Plateaus, Mushroom Forest, Bulb Zone, Underwater Islands, Dunes, Mountains, Crag Field and Sea Treader's Path regions. These first-pass cave regions now have separate registered biome IDs and cave-specific vegetation palettes. Their entrances and shapes are still approximations, not verified map-accurate routes. Branches beyond these volumes, pillars, mineral deposits, proper river channels, lava pools and map-accurate shapes remain future work.

## First-pass flora and landmark placement

`CraterWorldFeatures` runs after the AIR cave-carving pass. It uses absolute-coordinate hashing, and every placement is clipped to the current chunk so the result does not depend on chunk-generation order.

The current pass creates:

- Biome-dependent seabed palettes and 50 dedicated custom flora blocks. Every species has its own registered block and item, a 32×32 original texture, waterlogged blockstate, crossed block model, item model and loot table.
- Tall kelp/bloodvine-like columns and giant mushroom-tree silhouettes.
- Terrestrial tree and undergrowth silhouettes on Floating Island and Mountain Island.
- Sparse cave-floor accents selected from dedicated palettes for the named cave biomes.
- Coordinate-anchored block reconstructions for 10 lifepods, 37 wreck sites, 5 Degasi habitats and 35 alien structures/caches/vents.
- A large Aurora hull silhouette reconstructed from Minecraft blocks.
- A dedicated giant mushroom landmark at the north-western Mushroom Forest reference position.
- A small Sea Crown patch anchored to the Primary Containment Facility aquarium landmark.

The horizontal landmark catalogue follows the game-coordinate convention used by the Subnautica community map/wiki. The surface biome footprints and vertical terrain profile remain a deliberate reconstruction; the references provide biome maps and landmark coordinates, not an imported original terrain mesh. The Quarantine Enforcement Platform surface structure is anchored at X=375, Z=1106, with its separate underwater section at X=430, Z=1190; the Disease Research Facility at X=-380, Z=410; the north-western Mushroom Forest alien arch at X=-750, Z=435; and the Giant Tree Mushroom top landmark at X=-870, Z=580. These named reference points are individually corrected, while most other placement and all vertical anchoring remain first-pass approximations. The first-pass implementation anchors most structures to the generated local seabed or island surface because the current dimension compresses vertical scale. It does not yet reproduce every structure interior or original game mesh.

The flora catalogue is tracked in [FLORA_CATALOG.md](FLORA_CATALOG.md). All 50 catalogue species now have their own block IDs, item IDs, original 32×32 textures, waterlogged blockstates, models and loot tables. The current model is a simple crossed plant sprite, not a bespoke 3D Subnautica mesh. Knife harvesting, species-specific growth, seed/fruit behavior, animations and hazard effects remain future work.

## Biome resources

The datapack defines 37 distinct biome IDs and resources:

- Safe Shallows, Kelp Forest, Grassy Plateaus, Mushroom Forest, Northeastern Mushroom Forest
- Sparse Reef, Grand Reef, Dunes, Crash Zone, Crash Zone Mesas
- Bulb Zone, Mountains, Underwater Islands, Floating Island, Mountain Island, Crater Edge
- Sea Treader's Path, Crag Field, Northern Blood Kelp, Blood Kelp Trench, Deep Sparse Reef, Deep Grand Reef
- Jellyshroom Caves, Kelp Forest Caves, Mushroom Forest Caves, Safe Shallows Caves, Grassy Plateaus Caves
- Sea Treader's Tunnel Caves, Underwater Islands Caves, Mountains Caves, Bulb Zone Caves, Grand Reef Caves
- Dunes Caves, Blood Kelp Caves, Lost River, Inactive Lava Zone and Lava Lakes

Each of the 37 Subnautica map entries has its own registered biome resource and source selection: surface/land/edge regions, named cave systems and deep biomes. Distinct resource IDs use separate water/fog palettes. Cave selectors are tied to localized first-pass cave volumes where geometry exists; boundaries and depths remain approximate.

## Generated materials

- Bedrock at the bottom build limit.
- Stone as the main subsurface material.
- Sandstone below underwater sand.
- Sand at the exposed floor.
- Water above underwater terrain through Y=63.
- Water inside the initial cave chambers and tunnels.
- Air above the sea surface.

## Verification

The dedicated-server smoke test confirms registration of all 50 flora blocks and corresponding items, checks all 37 biome selections, and checks the Giant Tree Mushroom cap and Primary Containment Facility Sea Crown patch. The Python validator verifies that each flora block has its own waterlogged blockstate, model, unique 32×32 texture, item model and loot table.

The Gradle `check` task runs smoke tests for:
- The crater height profile and deterministic sampling.
- All 37 biome-region classifications.
- The representative Jellyshroom, Lost River and Lava cave volumes.
- Cave connector and access-shaft membership.
- Cave-cell enumeration in two adjacent chunks at X=1007 and X=1008.

The Python validator checks JSON syntax, dimension references, biome-source registry references, the 25-entry supplemental biome list, all 50 flora assets, the per-biome block/item flora tags against the active Java palettes, and the presence/shape of all 37 biome resources.

GitHub Actions run `47805762941` on `foundation/neoforge-1.21.1` completed successfully on 2026-12-07. Datapack validation, the Gradle build, dedicated-server verification and artifact upload all passed. It uploaded `sabnauticamod.zip` as artifact `16051949042`.

This verifies the server-side dimension registry, sampled biome selection and representative chamber/passage/shaft carving. It does **not** verify every tunnel voxel, actual block continuity at all chunk borders, client rendering, biome visuals, or exact Subnautica map fidelity.

## Next world-generation work

1. Inspect cave entrances and passages visually in a NeoForge client.
2. Add server-level block checks directly on both sides of cave chunk borders.
3. Continue expanding cave geometry into the remaining named cave systems, then add custom cave materials.
4. Replace approximate radii and cave coordinates with a documented map reference.
5. Add major islands, Aurora, wrecks and other landmarks after terrain and cave shapes are stable.


## Dedicated biome substrate blocks

Every one of the 37 registered regions now has its own full-cube floor block and inventory item. The block IDs are mapped one-to-one from `CraterBiomeLayout.Region` through `CraterWorldFeatures.substrateFor`; each has a unique original 32×32 pixel texture, blockstate, cube model, item model, loot table, English/Russian name, and block/item tags.

The generator replaces the exposed floor in underwater regions, island tops, and the floor surface of carved cave volumes with the region's matching material. These are separate decorative/gameplay materials, not a claim that the crater's geology is already a 1:1 copy of Subnautica. The server smoke test checks the complete substrate registry, while the datapack validator checks every resource and the region-to-block mapping.
