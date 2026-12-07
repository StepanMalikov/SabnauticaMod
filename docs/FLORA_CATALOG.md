# 4546B crater flora catalogue

This catalogue uses the Subnautica community Flora reference and its habitat notes. The world-generation palettes are a first-pass translation of those habitats into the 37 registered Minecraft biome regions. The coordinates and density are approximate; the mod does not claim that every individual plant spawn is an exact copy of the original game.

## Flora species and primary habitats

| Species | Main habitat / biome placement |
|---|---|
| Acid Mushroom | Safe Shallows, Grassy Plateaus, Mushroom Forest, Dunes, Crash Zone and selected caves |
| Bloodroot | Blood Kelp Zone and Blood Kelp Caves |
| Bloodvine | Northern Blood Kelp and Blood Kelp Trench |
| Blue Palm | Safe Shallows, Mushroom Forest, Mountains Caves and the Primary Containment Facility aquarium |
| Bulb Bush | Bulb Zone and Bulb Zone Caves |
| Bulbo Tree | Floating Island and Mountain Island |
| Cave Bush | Bulb Zone, Jellyshroom Cave, Lost River Mountains Corridor, Mountains Caves, Sea Treader's Path and Sea Treader's Tunnel Caves |
| Chinese Potato Plant | Floating Island |
| Creepvine | Kelp Forest |
| Deep Shroom | Blood Kelp Zone, Inactive Lava Zone, Lost River Tree Cove, Sea Treader's Path and Sea Treader's Tunnel Caves |
| Eye Stalk | Kelp Forest Caves, Sparse Reef, Crag Field, Bulb Zone Caves and Mountains Caves |
| Membrain Tree | Grand Reef, Deep Grand Reef and Sea Treader's Path |
| Writhing Weed | Safe Shallows, Grassy Plateaus and Mushroom Forest |
| Pygmy Fan | Bulb Zone and Mushroom Forest |
| Fern Palm | Island and mountain biomes |
| Furled Papyrus | Island and mountain biomes |
| Gabe's Feather | Blood Kelp Zones and Caves, Sparse Reef, Sea Treader's Path and Caves, and Lost River |
| Gel Sack | Blood Kelp, Deep Grand Reef, Deep Sparse Reef, Dunes, Grand Reef, Lost River, Mountains and Northwestern Mushroom Forest |
| Ghost Weed | Blood Kelp Zone, Bulb Zone, Lost River and Mountains |
| Grub Basket | Floating Island |
| Jaffa Cup | Floating Island |
| Jellyshroom | Jellyshroom Caves |
| Lantern Tree | Floating Island |
| Marblemelon Plant | Floating Island |
| Ming Plant | Floating Island |
| Pink Cap | Floating Island, Mountain Island and Crag Field |
| Purple Pinecone | Northwestern Mushroom Forest |
| Redwort | Safe Shallows, Grassy Plateaus, reefs and rocky areas |
| Regress Shell | Crater environments, reefs and outer regions |
| Rouge Cradle | Crater environments, reefs and outer regions |
| Sea Crown | Bulb Zone, Dunes and Primary Containment Facility aquarium |
| Speckled Rattler | Bulb Zone, rocky reefs and other crater regions |
| Spiked Horn Grass | Bulb Zone Caves, Crash Zone Mesas, Mountains Caves, Sea Treader's Path and Sparse Reef |
| Spotted Dockleaf | Bulb Zone, Bulb Zone Caves, Mountains Caves, Lost River Mountains Corridor and Underwater Islands Caves |
| Sulfur Plant | Kelp Forest Caves and Safe Shallows Caves |
| Veined Nettle | Safe Shallows, Grassy Plateaus, Blood Kelp and outer regions |
| Violet Beau | Safe Shallows, Bulb Zone, Crag Field and reefs |
| Voxel Shrub | Floating Island, Mountain Island and alien-cache areas |
| Anchor Pods | Grand Reef, Deep Grand Reef and underwater-island regions |
| Blood Grass | Grassy Plateaus and Reefback Leviathans |
| Brine Lily | Lost River Corridor |
| Crab Claw Kelp | Lost River Bone Fields and Ghost Canyon |
| Giant Cove Tree | Lost River |
| Tree Leech | Bulb Zone Caves, Crash Zone Mesas, Grassy Plateaus, Kelp Forest Caves, Mountains Caves, Mushroom Forest and Mushroom Forest Caves |
| Drooping Stingers | Jellyshroom, Bulb Zone caves and deep lava caves |
| Tiger Plant | Crag Field, Deep Sparse Reef, Grassy Plateaus and Grassy Plateaus Caves |
| Grue Cluster | Mushroom Forest and Mushroom Forest Caves |
| Jordi's Tung | Mushroom Forest and Mushroom Forest Caves |
| Spotted Reeds | Kelp Forest and Sea Treader's Path |
| Treespawn | Floating Island and Lost River regions |

## Non-harvestable, hazardous and minor flora

The list includes plants that are not normally harvested, plus species with hazards or minor decorative roles:

- **Non-harvestable:** Anchor Pods, Blood Grass, Brine Lily, Crab Claw Kelp, Giant Cove Tree and Tree Leech.
- **Hazardous:** Acid Mushroom, Deep Shroom, Drooping Stingers and Tiger Plant. Drooping Stingers are placed in Jellyshroom Degasi Base area, Dunes Caves, Grassy Plateaus Caves, Kelp Forest Caves, Mountains Caves and Underwater Islands Caves.
- **Minor flora:** Grue Cluster, Jordi's Tung, Spotted Reeds and Treespawn.

These categories overlap with habitat groups above. They are all represented as separately registered blocks so the world generator and future interaction systems can distinguish each species.

## Implemented block assets

There are now **50 separately registered flora blocks and matching inventory items**. Every species has its own resource ID, blockstate with waterlogged variants, block model, 16×16 PNG texture, item model and loot table. All flora items are included in the Natural Blocks creative tab. Each of the 37 biomes also has its own block tag and item tag listing exactly the custom flora selected by that biome's active generation palette. Empty lists are intentional for Crater Edge and Lava Lakes.

The first 15 textures were made in the earlier custom-flora pass. The additional 35 species now also have unique original pixel textures. All 50 currently use a simple crossed plant block model; these are distinct textured blocks, not detailed Subnautica meshes. Tree-like flora are still decorative single-block plants rather than multi-block trees.

## Biome placement

The generator selects species from habitat-specific palettes. Cave biomes have their own cave palettes rather than sharing a single generic cave list.

| Biome | Main custom flora placed by the first-pass generator |
|---|---|
| Safe Shallows | Acid Mushroom, Redwort, Regress Shell, Rouge Cradle, Speckled Rattler, Spotted Dockleaf, Veined Nettle, Violet Beau |
| Kelp Forest | Creepvine, Eye Stalk, Blue Palm, Crab Claw Kelp, Blood Grass, Spotted Reeds |
| Grassy Plateaus | Acid Mushroom, Writhing Weed, Redwort, Tiger Plant and crater grasses |
| Mushroom Forests | Acid Mushroom, Purple Pinecone, Pygmy Fan, Blue Palm, Pink Cap, Cave Bush and minor flora |
| Sparse Reef / Grand Reef | Gel Sack, Membrain Tree, Eye Stalk, Anchor Pods, Crab Claw Kelp and reef species |
| Dunes | Acid Mushroom, Sea Crown, Spiked Horn Grass, Redwort, Spotted Dockleaf and shell flora |
| Crash Zone / Mesas | Eye Stalk, Acid Mushroom, Tiger Plant and rocky flora |
| Jellyshroom Caves | Jellyshroom, Cave Bush, Sulfur Plant, Drooping Stingers and Acid Mushroom |
| Kelp Forest Caves | Eye Stalk, Cave Bush, Blue Palm, Sulfur Plant and Tree Leech |
| Mushroom Forest Caves | Cave Bush, Pygmy Fan, Blue Palm, Grue Cluster and Jordi's Tung |
| Safe Shallows Caves | Cave Bush, Sulfur Plant, Blue Palm, Acid Mushroom and Writhing Weed |
| Grassy Plateaus Caves | Acid Mushroom, Writhing Weed, Eye Stalk, Cave Bush, Sulfur Plant and Tiger Plant |
| Sea Treader's Path / Tunnel | Deep Shroom, Membrain Tree, Gabe's Feather, Brine Lily, Cave Bush and Spotted Reeds |
| Underwater Islands / Caves | Cave Bush, Gel Sack, Eye Stalk, Anchor Pods and reef species |
| Mountains / Caves | Blue Palm, Pink Cap, Fern Palm, Furled Papyrus, Sulfur Plant and Voxel Shrub |
| Bulb Zone / Caves | Bulb Bush, Pygmy Fan, Cave Bush, Drooping Stingers and Speckled Rattler |
| Grand Reef Caves | Membrain Tree, Anchor Pods, Gel Sack, Brine Lily, Crab Claw Kelp and Ghost Weed |
| Dunes Caves | Acid Mushroom, Sea Crown, Speckled Rattler, Cave Bush and Spiked Horn Grass |
| Blood Kelp / Caves | Bloodroot, Bloodvine, Deep Shroom, Ghost Weed, Gel Sack, Blood Grass and Tree Leech |
| Lost River | Ghost Weed, Deep Shroom, Membrain Tree, Gel Sack, Brine Lily, Cave Bush, Sulfur Plant, Giant Cove Tree and Tree Leech |
| Inactive Lava Zone / Lava Lakes | Deep Shroom, Bloodroot, Bloodvine, Sulfur Plant, Drooping Stingers and Tree Leech |
| Deep Grand Reef / Deep Sparse Reef | Ghost Weed, Membrain Tree, Bloodroot, Gel Sack, Anchor Pods, Crab Claw Kelp and Brine Lily |
| Floating Island / Mountain Island | Bulbo Tree, Chinese Potato Plant, Fern Palm, Furled Papyrus, Gabe's Feather, Grub Basket, Jaffa Cup, Lantern Tree, Marblemelon, Ming Plant, Pink Cap and Voxel Shrub |
| Crater Edge | Regress Shell, Rouge Cradle, Speckled Rattler, Spotted Dockleaf, Veined Nettle, Violet Beau and Anchor Pods |

The table shows the placement palettes, not a guarantee that every listed species appears in every chunk. Some flora is intentionally sparse, and the Sea Crown also has a landmark-specific patch in the Primary Containment Facility aquarium.

## Not implemented yet

The blocks are decorative first-pass assets. Knife harvesting, seed and fruit drops, planting, growth stages, planters, species-specific use, moving or animated meshes, and hazard effects are not implemented. Multi-block tree structures and accurate original game models remain future work.

## References

- [Subnautica Wiki: Flora](https://subnautica.fandom.com/wiki/Flora)
- [Subnautica Wiki: Seeds](https://subnautica.fandom.com/wiki/Seeds)
- [Subnautica Interactive Map](https://subnauticainteractivemap.com/locations/)

Species and habitat names follow the reference sources. All mod block textures and models are original assets and are not extracted from Subnautica.
