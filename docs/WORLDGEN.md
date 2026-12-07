# 4546B world-generation checkpoint

## Current implementation

The dimension `sabnauticamod:4546b` uses the registered `sabnauticamod:crater` chunk generator.

The generator creates each column from a deterministic function of world X/Z coordinates. The same coordinate always has the same floor height, so neighboring chunks share exact edge heights.

The current vertical build range is Y=-192 through Y=255 (448 blocks). Sea level is Y=63. Low terrain is filled with water; elevated rim terrain remains above the waterline. The additional headroom allows Mountain Island to reach its mapped 155 m peak above sea level without being clipped by the dimension ceiling.

## Biome-aware procedural terrain

The floor height is selected from the named surface region, not from concentric rings. The current base elevations are approximate Minecraft Y values before local relief and noise:

| Region | Base floor Y |
|---|---:|
| Safe Shallows | 43 |
| Kelp Forest | 8 |
| Grassy Plateaus | -19 |
| Mushroom Forest | -24 |
| Northeastern Mushroom Forest | -31 |
| Sparse Reef | -34 |
| Grand Reef | -70 |
| Dunes | -52 |
| Crash Zone | -48 |
| Crash Zone Mesas | -37 |
| Bulb Zone | -68 |
| Mountains | -57 |
| Underwater Islands | -56 |
| Sea Treader's Path | -65 |
| Crag Field | -51 |
| Northern Blood Kelp | -73 |
| Blood Kelp Trench | -88 |
| Crater Edge | -150 |

The two surface islands use dedicated raised profiles. Floating Island is centered at X=-732, Z=-1096 and reaches 85 m above sea level; Mountain Island is centered at X=359, Z=1037 and reaches 155 m above sea level. The underwater QEP bay is cut into the east side of Mountain Island.

Multi-scale deterministic value noise adds seabed detail. Local relief functions create mesa ridges, mountain ridges, dunes depressions, trench cuts and reef undulations. A jagged crater wall is calculated from angle-dependent radial bands instead of a perfect circle. The nearest biome boundary is blended over a short transition zone so two neighboring base-height values do not create an abrupt vertical step.

The map remains a procedural reconstruction. Its horizontal biome footprints use community-map anchor coordinates and elliptical regions; those footprints are not a surveyed original heightmap, and the generated terrain is not a block-for-block copy of the game.

## Map-aligned biome regions

The biome source selects among 37 separate registered regions. The coordinate convention follows the Subnautica community map: X/Z are horizontal map coordinates, with Lifepod 5 at (0,0); the source game's depth axis is converted to the mod's Minecraft Y scale.

Surface regions are placed as distinct geographic patches around named landmarks rather than as an artificial set of rings:

| Region group | Map anchors / placement |
|---|---|
| Central biomes | Safe Shallows around Lifepod 5; several Kelp Forest and Grassy Plateaus patches around the central basin |
| Mushroom Forests | Northwestern Mushroom Forest near (-870,580); Northeastern Mushroom Forest near (650,480) |
| Western reefs | Sparse Reef near (-800,-710); Grand Reef around (-270,-780) and (-800,-1270) |
| Eastern and southern zones | Bulb Zone near (1180,760); Mountains near (1050,1330); Crash Zone around (1100,80); Crash Zone Mesas near (650,-1000) |
| Outer and trench zones | Dunes near (-1400,100); Sea Treader's Path near (-1400,-780); Crag Field near (-50,-1300); Blood Kelp Trench near (-1100,-470); Northern Blood Kelp near (-570,1390) |
| Islands | Floating Island (-732,-1096); Mountain Island (359,1037) |
| Deep zones and caves | Lost River, Inactive Lava Zone, Lava Lakes, Deep Grand Reef, Deep Sparse Reef and named regional cave biomes use depth-aware selectors and local cave volumes |

Each region has its own biome resource, fog/water palette, flora palette and dedicated substrate block. The biome boundaries are still ellipse-based first-pass approximations; they have not been compared voxel-by-voxel against an imported original map image or game heightmap.

## Mapped cave volumes

Cave geometry is defined in `CraterCaveGeometry` using deterministic ellipsoids and capsule-shaped tunnels in absolute block coordinates. `CraterCaveProfile` adapts that geometry to Minecraft chunks. The custom chunk generator applies this adapter during the AIR carver stage after base terrain has been generated.

For each chunk, the cave adapter clips cave primitives to the chunk's X/Z bounds and local seabed height, then visits only matching cave cells. This keeps placement deterministic across neighboring chunk borders. Carved cells are replaced with source water; bedrock is preserved. The X/Z values below are horizontal community-map coordinates. The Y values inside the geometry are compressed Minecraft coordinates, not the original game's depth values.

| Cave system | Main horizontal anchors (X,Z) | Implemented geometry |
|---|---|---|
| Jellyshroom Caves | (110,-370), (-725,0), (-495,15), (-360,-225) | Main chamber, three secondary chamber/entrance pockets, branching connectors and vertical shafts |
| Lost River | Junction (-625,285); Tree Cove (-920,425); Bone Fields (-705,-260); Ancient Skeleton (-1070,-568); Laboratory Cache (-1111,-655); Ghost Forest (-931,991); Mountains Corridor (712,965) | Multiple chambers and connecting tunnel branches, with access routes from the Blood Kelp, Ghost Canyon, Bulb Zone and northern approaches |
| Inactive Lava Zone | Thermal Plant region near (-75,5), with a secondary cavern near (110,-90) | Main caverns, perimeter connectors and access shafts |
| Lava Lakes | (162,-159), (65,-190), (200,-222) | Lower chambers, a connecting tunnel and an access shaft beneath the Inactive Lava Zone |
| Deep Grand Reef | (-680,-950), (-830,-1180), (-840,-1335) | Deep pockets, side chambers and connecting tunnels |
| Deep Sparse Reef | (-900,-760), (-1020,-865), (-929,-760) | Trench chambers and a lower side branch |
| Blood Kelp trench | (-1050,-470), (-1145,-620), plus Ghost Canyon approaches near (-1137,-446) | Lower cave pockets, connecting passages and vertical entrances |
| Sea Treader's Tunnel Caves | (-1230,-755), (-1550,-780) | Tunnel chambers and access shafts |
| Regional small caves | Kelp Forest, Grassy Plateaus, Mushroom Forest, Bulb Zone, Underwater Islands, Mountains, Dunes, Crag Field and Grand Reef patches | Smaller ellipsoid pockets and short access shafts, each using its own cave biome and flora palette |

The current smoke tests check all 37 biome-region classifications, representative chamber volumes, several connectors and shafts, chunk-boundary cell enumeration, and actual water blocks in the dedicated-server test. These checks cover named samples, not every cave voxel or every possible surface entrance. The chamber radii, floor height, vertical headroom and branching geometry remain gameplay-scale approximations; a full client inspection of all entrances and route continuity is still outstanding.

## First-pass flora and landmark placement

`CraterWorldFeatures` runs after the AIR cave-carving pass. It uses absolute-coordinate hashing, and every placement is clipped to the current chunk so the result does not depend on chunk-generation order.

The current pass creates:

- Biome-dependent seabed palettes and 50 dedicated custom flora blocks. Every species has its own registered block and item, a 32×32 original texture, waterlogged blockstate, individual 3D voxel block model, item model and loot table.
- Dense Kelp Forest stands made from 14–30-block Creepvine stalks, alternating side fronds, occasional glowing seed clusters and mossy/sandy seabed patches; taller Blood Kelp columns and more prominent mushroom-tree silhouettes.
- A dedicated Safe Shallows starting area around Lifepod 5: a shallow sand basin, raised reef shelves, broken arch-like coral ridges, scattered coral heads/fans and clear channels between formations.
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

GitHub Actions run [47825584588](https://github.com/StepanMalikov/SabnauticaMod/actions/runs/47825584588) on commit `f41183e` completed successfully on 2026-12-07. Datapack validation, the Gradle build, the dedicated-server dimension smoke test and artifact upload all passed. The server verified all 37 biome selections and substrate blocks, water in four cave chambers, four passages and three access shafts, 50 flora blocks/items, 53 fauna entity types and attributes, the representative lifepod/wreck/alien-structure/plant/Aurora checks, and scanner-ledger persistence. The uploaded archive is artifact `16061289123`.

This verifies the server-side dimension registry, sampled biome selection and representative chamber/passage/shaft carving. It does **not** verify every tunnel voxel, actual block continuity at all chunk borders, client rendering, biome visuals, or exact Subnautica map fidelity.

## Next world-generation work

1. Inspect cave entrances, passages, biome boundaries and landmark silhouettes visually in a NeoForge client.
2. Add server-level block checks directly on both sides of more cave chunk borders.
3. Expand cave geometry into the remaining named cave systems and refine their floor/ceiling profiles.
4. Replace approximate radii and cave coordinates with a documented surveyed map reference.
5. Refine first-pass islands, Aurora, wrecks, alien facilities and Degasi habitats into detailed original structures.


## Dedicated biome substrate blocks

Every one of the 37 registered regions now has its own full-cube floor block and inventory item. The block IDs are mapped one-to-one from `CraterBiomeLayout.Region` through `CraterWorldFeatures.substrateFor`; each has a unique original 32×32 pixel texture, blockstate, cube model, item model, loot table, English/Russian name, and block/item tags.

The generator replaces the exposed floor in underwater regions, island tops, and the floor surface of carved cave volumes with the region's matching material. These are separate decorative/gameplay materials, not a claim that the crater's geology is already a 1:1 copy of Subnautica. The server smoke test checks the complete substrate registry, while the datapack validator checks every resource and the region-to-block mapping.
