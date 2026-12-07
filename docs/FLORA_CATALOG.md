# Crater flora catalogue

This catalogue follows the flora entries in the Subnautica community wiki. It is the reference list for the 4546B world-generation pass; implementation status is tracked separately from the reference catalogue.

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
| Bloodroot | Blood Kelp Caves |
| Eye Stalk | Kelp Forest Caves, Sparse Reef, Crag Field and selected caves |
| Membrain Tree | Grand Reef, Grand Reef Caves and Sea Treader's Path |
| Writhing Weed | Safe Shallows, Grassy Plateaus, Mushroom Forest and caves |
| Pygmy Fan | Bulb Zone and Mushroom Forest |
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
| Sea Crown | Bulb Zone, Dunes and Primary Containment Facility Aquarium; also documented in nearby cave systems |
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

## Implemented in this branch

The first dedicated custom-flora batches now contain fifteen registered Minecraft blocks, each with an original 16×16 pixel texture, crossed plant model, blockstate, item model, drop table and matching inventory item in the Natural Blocks creative tab:

| Mod block | Intended habitat / placement |
|---|---|
| Creepvine | Kelp Forest, including vertical frond-like growth |
| Acid Mushroom | Safe Shallows, Grassy Plateaus and Mushroom Forest |
| Jellyshroom | Jellyshroom Caves |
| Bulb Bush | Bulb Zone |
| Bloodvine | Blood Kelp Zone, including vertical growth |
| Gel Sack | Reef and deep-water areas |
| Ghost Weed | Lost River and Deep Grand Reef |
| Sea Crown | Dedicated patch in the Primary Containment Facility aquarium |
| Purple Pinecone | Mushroom Forest |
| Deep Shroom | Blood Kelp, Lost River, Lava Zone and deep caves |
| Bloodroot | Blood Kelp trench and cave floors |
| Eye Stalk | Kelp Forest, Sparse Reef and selected rocky reefs |
| Membrain Tree | Grand Reef, Deep Grand Reef and Sea Treader's Path |
| Writhing Weed | Safe Shallows, Grassy Plateaus and Mushroom Forest |
| Pygmy Fan | Bulb Zone and Mushroom Forest |

The textures and models are original pixel art made for this mod. They are not extracted from Subnautica. These are first-pass decorative blocks: harvesting with a knife, species-specific growth, seed clusters, planter behavior, animations and hazard effects are not implemented yet.

## Remaining catalogue work

The full reference list above is not yet implemented. The next flora batches still need dedicated blocks/models/textures and placement rules, including island crops and trees, deep cave plants, aquatic shrubs, coral-like flora and hazardous species. Placement coverage and density also need to be checked in a rendered client world.

## References

- [Subnautica Wiki: Flora](https://subnautica.fandom.com/wiki/Flora)
- [Subnautica Wiki: Seeds](https://subnautica.fandom.com/wiki/Seeds)
- [Subnautica Interactive Map](https://subnauticainteractivemap.com/locations/)

Species and habitat names are factual reference data. The mod's block art and behavior are original implementations.
