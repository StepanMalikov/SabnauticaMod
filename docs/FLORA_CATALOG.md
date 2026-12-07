# Crater flora catalogue

This catalogue follows the flora entries in the Subnautica community wiki. It is the reference list for the 4546B world-generation pass; it is not a claim that every species already has a unique model, texture, harvesting rule or growth cycle in this mod.

## Harvestable flora

| Species | Main habitat noted by the wiki |
|---|---|
| Acid Mushroom | Safe Shallows, Grassy Plateaus, Mushroom Forest, Dunes and wreck/cave areas |
| Bloodroot | Blood Kelp Caves |
| Bloodvine | Blood Kelp Zone |
| Blue Palm | Safe Shallows, Mushroom Forest and Mountains Caves |
| Bulb Bush | Bulb Zone |
| Bulbo Tree | Floating Island, Mountain Island |
| Cave Bush | Bulb Zone, Jellyshroom Cave, Lost River and cave systems |
| Chinese Potato Plant | Floating Island |
| Creepvine | Kelp Forest |
| Deep Shroom | Blood Kelp Zone, Lost River, Sea Treader's Path and Inactive Lava Zone |
| Eye Stalk | Kelp Forest Caves, Sparse Reef, Crag Field and selected caves |
| Fern Palm | Land/island environments |
| Furled Papyrus | Land/island environments |
| Gabe's Feather | Land/island environments |
| Gel Sack | Several deep-water biomes |
| Ghost Weed | Lost River and deep biomes |
| Grub Basket | Floating Island |
| Jaffa Cup | Floating Island |
| Jellyshroom | Jellyshroom Cave |
| Lantern Tree | Floating Island |
| Marblemelon Plant | Floating Island |
| Membrain Tree | Grand Reef, Grand Reef Caves and Sea Treader's Path |
| Ming Plant | Floating Island |
| Pink Cap | Floating Island, Mountain Island and Crag Field Cache |
| Purple Pinecone | Northwestern Mushroom Forest |
| Pygmy Fan | Bulb Zone and Mushroom Forest |
| Redwort | Multiple crater environments |
| Regress Shell | Crater environments |
| Rouge Cradle | Crater environments |
| Sea Crown | Primary Containment Facility Aquarium and related deep areas |
| Speckled Rattler | Crater environments |
| Spiked Horn Grass | Crater environments |
| Spotted Dockleaf | Crater environments |
| Sulfur Plant | Cave environments |
| Veined Nettle | Crater environments |
| Violet Beau | Crater environments |
| Voxel Shrub | Floating Island and alien cache areas |
| Writhing Weed | Safe Shallows, Grassy Plateaus, Mushroom Forest and caves |

## Non-harvestable flora

- Anchor Pods
- Blood Grass
- Brine Lily
- Crab Claw Kelp
- Giant Cove Tree
- Tree Leech

## Hazardous flora

- Acid Mushroom
- Deep Shroom
- Drooping Stingers
- Tiger Plant

## Minor flora

- Grue Cluster
- Jordi's Tung
- Spotted Reeds
- Treespawn

## Current implementation status

The current world-generation pass selects biome-themed vanilla block palettes for underwater vegetation, adds kelp-like vertical growths, mushroom-tree silhouettes, island trees and sparse cave-floor growths. This gives the first map pass visible biome differentiation without bundling extracted Subnautica assets.

The following work is still required before the catalogue can be called fully implemented:

1. Register a distinct mod block or plant entity for every listed species.
2. Create original species-specific block models, textures and animations.
3. Add correct placement rules, harvesting, seeds, growth stages and planter support.
4. Add hazard behavior to Acid Mushroom, Deep Shroom, Drooping Stingers and Tiger Plant.
5. Verify the full habitat distribution in a generated client world.

## References

- [Subnautica Wiki: Flora](https://subnautica.fandom.com/wiki/Flora)
- [Subnautica Wiki: Seeds](https://subnautica.fandom.com/wiki/Seeds)
- [Subnautica Interactive Map](https://subnauticainteractivemap.com/locations/)

Species and habitat names are factual reference data. The mod's block art and behavior are original implementations.
