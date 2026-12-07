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
| Creepvine | Kelp Forest; multi-block stalks, leaf fronds and occasional glowing seed clusters |
| Deep Shroom | Blood Kelp Zone, Inactive Lava Zone, Lost River Tree Cove, Sea Treader's Path and Sea Treader's Tunnel Caves |
| Eye Stalk | Kelp Forest Caves, Sparse Reef, Crag Field, Bulb Zone Caves and Mountains Caves |
| Membrain Tree | Grand Reef, Deep Grand Reef and Sea Treader's Path |
| Writhing Weed | Safe Shallows, Grassy Plateaus and Mushroom Forest |
| Pygmy Fan | Bulb Zone and Mushroom Forest |
| Fern Palm | Island and mountain biomes |
| Furled Papyrus | Dunes, Dunes Caves, Grassy Plateaus Caves, Deep Sparse Reef and Mountains Caves |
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
| Drooping Stingers | Jellyshroom Caves, Kelp Forest Caves, Grassy Plateaus Caves, Dunes Caves, Mountains Caves, Bulb Zone Caves and Underwater Islands Caves |
| Tiger Plant | Crag Field, Deep Sparse Reef, Grassy Plateaus and Grassy Plateaus Caves |
| Grue Cluster | Mushroom Forest and Mushroom Forest Caves |
| Jordi's Tung | Mushroom Forest and Mushroom Forest Caves |
| Spotted Reeds | Safe Shallows, Mushroom Forest, Bulb Zone, Mountains, Mountains Caves and Crash Zone Mesas |
| Treespawn | Grassy Plateaus, Mushroom Forest, Bulb Zone, Northern Blood Kelp Zone, Mountains and Lost River |

## Non-harvestable, hazardous and minor flora

The list includes plants that are not normally harvested, plus species with hazards or minor decorative roles:

- **Non-harvestable:** Anchor Pods, Blood Grass, Brine Lily, Crab Claw Kelp, Giant Cove Tree and Tree Leech.
- **Hazardous:** Acid Mushroom, Deep Shroom, Drooping Stingers and Tiger Plant. Drooping Stingers are placed in Jellyshroom Degasi Base area, Dunes Caves, Grassy Plateaus Caves, Kelp Forest Caves, Mountains Caves and Underwater Islands Caves.
- **Minor flora:** Grue Cluster, Jordi's Tung, Spotted Reeds and Treespawn.

The catalogue contains 36 harvestable species, 6 non-harvestable species, 4 hazardous species and 4 minor-flora species. These groups are mutually exclusive in the category tags. All 50 species are separately registered so the generator and future interaction systems can distinguish them.

## Implemented block assets

There are now **50 separately registered flora blocks and matching inventory items**. Every species has its own resource ID, blockstate with waterlogged variants, block model, 32×32 PNG texture, item model and loot table. All flora items are included in the Natural Blocks creative tab. Each of the 37 biomes also has its own block tag and item tag listing exactly the custom flora selected by that biome's active generation palette. Empty lists are intentional for Crater Edge and Lava Lakes.

All 50 species now have their own custom 32×32 pixel-art sprite textures with transparent backgrounds. The flora use original voxel block models rather than copied game meshes. Kelp Forest combines tall Creepvine stalk columns, separate layered frond blocks and occasional light-emitting seven-pod seed clusters. The two auxiliary Creepvine parts are world-generation components, not extra species in the 50-entry PDA catalogue. Other large plant families still use simplified block-scale silhouettes.

## Biome placement

This table mirrors the current `CraterWorldFeatures.floraFor` mapping. Placement uses deterministic palettes and density rolls, so each list defines eligible species rather than guaranteeing every plant in every chunk. Crater Edge and Lava Lakes intentionally have no flora.

| Biome | Flora palette |
|---|---|
| Safe Shallows | Acid Mushroom, Blue Palm, Redwort, Veined Nettle, Violet Beau, Spotted Reeds, Writhing Weed |
| Kelp Forest | Creepvine, Spotted Reeds, Jordi's Tung, Redwort, Veined Nettle |
| Grassy Plateaus | Acid Mushroom, Blood Grass, Tiger Plant, Veined Nettle, Furled Papyrus, Jordi's Tung, Treespawn, Tree Leech, Redwort, Violet Beau |
| Northwestern Mushroom Forest | Acid Mushroom, Blue Palm, Gel Sack, Purple Pinecone, Pygmy Fan, Writhing Weed, Tree Leech, Grue Cluster, Jordi's Tung, Spotted Reeds, Treespawn |
| Northeastern Mushroom Forest | Acid Mushroom, Blue Palm, Pygmy Fan, Writhing Weed, Tree Leech, Grue Cluster, Jordi's Tung, Spotted Reeds, Treespawn |
| Sparse Reef | Eye Stalk, Gabe's Feather, Spiked Horn Grass, Redwort |
| Grand Reef | Anchor Pods, Gel Sack, Membrain Tree |
| Dunes | Acid Mushroom, Furled Papyrus, Gel Sack, Redwort, Regress Shell, Rouge Cradle, Sea Crown, Writhing Weed, Violet Beau |
| Crash Zone | Acid Mushroom |
| Crash Zone Mesas | Spotted Reeds, Tree Leech, Spiked Horn Grass |
| Bulb Zone | Bulb Bush, Cave Bush, Ghost Weed, Pygmy Fan, Redwort, Rouge Cradle, Sea Crown, Spotted Dockleaf, Violet Beau, Writhing Weed, Spotted Reeds, Voxel Shrub, Treespawn |
| Mountains | Gel Sack, Ghost Weed, Treespawn, Spotted Reeds |
| Underwater Islands | Redwort, Violet Beau |
| Sea Treader's Path | Cave Bush, Deep Shroom, Gabe's Feather, Membrain Tree, Spiked Horn Grass |
| Crag Field | Eye Stalk, Pink Cap, Voxel Shrub, Tiger Plant |
| Northern Blood Kelp Zone | Bloodroot, Bloodvine, Deep Shroom, Gel Sack, Ghost Weed, Gabe's Feather, Treespawn |
| Blood Kelp Trench | Bloodroot, Bloodvine, Deep Shroom, Gel Sack, Ghost Weed, Gabe's Feather |
| Deep Grand Reef | Anchor Pods, Gel Sack, Membrain Tree |
| Deep Sparse Reef | Eye Stalk, Furled Papyrus, Gabe's Feather, Gel Sack, Tiger Plant |
| Floating Island | Bulbo Tree, Chinese Potato Plant, Fern Palm, Grub Basket, Jaffa Cup, Lantern Tree, Marblemelon Plant, Ming Plant, Pink Cap, Speckled Rattler, Voxel Shrub |
| Mountain Island | Bulbo Tree, Pink Cap, Speckled Rattler |
| Jellyshroom Caves | Acid Mushroom, Cave Bush, Jellyshroom, Drooping Stingers |
| Kelp Forest Caves | Eye Stalk, Drooping Stingers, Sulfur Plant, Tree Leech |
| Mushroom Forest Caves | Cave Bush, Writhing Weed, Tree Leech, Grue Cluster |
| Safe Shallows Caves | Acid Mushroom, Writhing Weed, Sulfur Plant |
| Grassy Plateaus Caves | Acid Mushroom, Furled Papyrus, Sea Crown, Drooping Stingers, Writhing Weed, Tiger Plant, Redwort |
| Sea Treader's Tunnel Caves | Cave Bush, Deep Shroom, Gabe's Feather, Grue Cluster |
| Underwater Islands Caves | Drooping Stingers, Spotted Dockleaf |
| Mountains Caves | Blue Palm, Cave Bush, Eye Stalk, Furled Papyrus, Regress Shell, Spiked Horn Grass, Spotted Dockleaf, Spotted Reeds, Tree Leech, Violet Beau, Drooping Stingers |
| Bulb Zone Caves | Cave Bush, Eye Stalk, Drooping Stingers, Tree Leech, Spotted Dockleaf, Spiked Horn Grass |
| Grand Reef Caves | Membrain Tree |
| Dunes Caves | Acid Mushroom, Drooping Stingers, Furled Papyrus, Sea Crown, Writhing Weed |
| Blood Kelp Caves | Bloodroot, Bloodvine, Deep Shroom, Gabe's Feather |
| Lost River | Acid Mushroom, Cave Bush, Deep Shroom, Gel Sack, Ghost Weed, Brine Lily, Crab Claw Kelp, Giant Cove Tree, Gabe's Feather, Jordi's Tung, Treespawn, Spotted Dockleaf |
| Inactive Lava Zone | Deep Shroom |
| Lava Lakes | No flora |
| Crater Edge | No flora |

A separate Primary Containment Facility landmark patch adds Sea Crown and Spotted Dockleaf to the aquarium site.

## Not implemented yet

The blocks are decorative first-pass assets. Knife harvesting, seed and fruit drops, planting, growth stages, planters, species-specific use, moving or animated meshes, and hazard effects are not implemented. Multi-block tree structures and accurate original game models remain future work.

## References

- [Subnautica Wiki: Flora](https://subnautica.fandom.com/wiki/Flora)
- [Subnautica Wiki: Seeds](https://subnautica.fandom.com/wiki/Seeds)
- [Subnautica Interactive Map](https://subnauticainteractivemap.com/locations/)

Species and habitat names follow the reference sources. All mod block textures and models are original assets and are not extracted from Subnautica.


## Dedicated biome floor blocks

In addition to the 50 custom flora blocks, the mod now registers 37 distinct biome substrate blocks: one for each surface, island, deep-water, and cave region. They have separate textures and inventory items, and are placed by the terrain pass on seabeds, island surfaces, and cave floors. Global and per-biome block/item tags expose the material catalogue.
