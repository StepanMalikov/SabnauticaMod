# Implemented functionality

This file records verified functionality only. A planned feature is not an implemented feature.

## Build foundation

| Component | Status | Evidence |
|---|---|---|
| Minecraft target | Configured | Minecraft 1.21.1 |
| Java target | Configured | Gradle Java toolchain 21 |
| NeoForge dependency | Configured | NeoForge 21.1.268 |
| Mod entry point | Added | `SubnauticaMod.java` |
| Mod metadata | Added | Generated from the template TOML |
| Custom dimension | Runtime-loaded | `sabnauticamod:4546b` |
| Custom chunk generator | Runtime-loaded | `sabnauticamod:crater` |
| Datapack JSON validation | Passed | GitHub Actions run `47825584588` |
| Gradle build | Passed | Commit `f41183e`, GitHub Actions run `47825584588` |
| Dedicated-server smoke test | Passed | Same CI run |
| JAR artifact | Uploaded | `sabnauticamod.zip`, artifact ID `16061289123` |

## World checkpoint

| Component | Status | Notes |
|---|---|---|
| Dimension vertical range | Implemented | Minecraft Y=-192 through Y=255; sea level Y=63 |
| Crater terrain | First pass implemented | Biome-aware seabed heights, noise detail, ridges, shelves, crater rim and deep drop-off |
| Water fill | Implemented | Low terrain filled to sea level |
| Deterministic terrain sampling | Smoke-tested | Height is a pure function of world X/Z |
| Biome source | Runtime-loaded | Coordinate-based custom biome source |
| Biome definitions | Runtime-loaded | 37 registered biome-region resources |
| Biome classification | Server-tested | All 37 coordinate classifications |
| Dedicated seabed materials | Server-tested | 37 separate substrate blocks and item resources |
| Per-biome flora palettes | Validated | 50 flora blocks assigned through biome-specific palettes and tags |
| Flora models and textures | Validated | 50 original 32×32 textures, cutout crossed models, waterlogged block states |
| Cave geometry | First pass implemented | Ellipsoid chambers and capsule-shaped connecting passages |
| Cave water | Server-tested | Four cave chambers, four connecting passages and three access shafts |
| Chunk-edge cave enumeration | Smoke-tested | Geometry cells found on both sides of adjacent chunk boundaries |
| Floating Island and Mountain Island | First pass implemented | Fixed-coordinate elevated landforms |
| Underwater Islands | First pass implemented | Fixed-coordinate submerged seamounts |
| QEP underwater bay | First pass implemented | Terrain depression and underwater facility reconstruction |
| Landmark placement catalogue | First pass implemented | 10 lifepods, 37 wreck sites, 5 Degasi habitats and 35 alien sites |
| Aurora hull | First pass implemented | Deterministic block reconstruction, representative server block check passed |
| Cave entrance visuals | Pending | Needs inspection in a running NeoForge client |
| Complete cave networks | Not implemented | Current routes are hand-authored approximations |
| Exact original map fidelity | Not implemented | No surveyed original heightmap or block-for-block map import |

## Flora

| Component | Status | Notes |
|---|---|---|
| Flora block registry | Implemented | 50 custom placeable blocks and item entries |
| Flora textures | Validated | 50 original 32×32 PNGs |
| Transparent rendering | Validated | Cutout crossed models |
| Waterlogged placement | Implemented | Waterlogged plant block state |
| Biome palette assignment | Validated | Per-region palette mapping and block/item tags |
| Species-specific 3D plant meshes | Not implemented | Current plant silhouettes use crossed block models |
| Harvesting, growth stages and resource drops | Partial | Basic placement/loot resources only; gameplay growth and harvesting still need work |

## Fauna

| Component | Status | Notes |
|---|---|---|
| Fauna roster | Implemented | 53 species IDs in `FaunaSpecies` |
| Entity registry | Server-tested | 53 NeoForge water-creature entity types |
| Attributes | Server-tested | Per-species health, speed and attack attributes registered |
| Spawn placement predicates | Registered | Water-animal placement check registered for all species |
| Weighted biome spawn tables | Not implemented | Species carry biome/weight metadata, but natural population injection and balancing remain future work |
| Fauna skins | Validated | 53 unique 64×64 PNG textures |
| Client renderer registration | Implemented | Concrete `AquaticFaunaEntity` renderer for every species |
| Model rigs | First pass implemented | 14 shared voxel shape families |
| Animation | First pass implemented | Procedural tail, fin, limb, tentacle and segment movement |
| Basic AI | First pass implemented | Floating, random swimming, player look-at and simple melee targeting for aggressive species |
| Individual original species meshes | Not implemented | Most species still use shared family geometry |
| Full Subnautica behavior ecosystem | Not implemented | No complete territorial, feeding, predator/prey or school simulation |

## Items and scanning

| Component | Status | Notes |
|---|---|---|
| Scanner item registration | Implemented | `sabnauticamod:scanner` |
| Scanner icon and model | Added | Original 32×32 pixel-art texture |
| Scanner crafting recipe | Added | Copper, iron, redstone and glass |
| Block scanning | Server-tested | Right-click records the block registry ID |
| Living entity scanning | Server-tested | Right-click records the entity-type registry ID |
| Duplicate prevention | Tested | Existing ID does not increase discovery count |
| Discovery count | Tested | Ledger reports unique discoveries |
| Per-player persistent NBT ledger | Tested | Scan entries survive an NBT copy/reload check |
| PDA journal UI and scan animation | Not implemented | The current scanner records IDs and displays an action-bar message |
| Blueprint unlock progression | Not implemented | Scan entries do not unlock recipes yet |

## Gameplay systems

| System | Status |
|---|---|
| Oxygen consumption and equipment capacity | Not implemented |
| Depth and pressure limits | Not implemented |
| Temperature and environmental damage | Not implemented |
| Seamoth, Prawn Suit, Cyclops and rocket | Not implemented |
| Habitat construction and power | Not implemented |
| Full crafting progression | Not implemented |
| Multiplayer synchronization | Not implemented |

## Verification policy

A component is marked complete only after:
1. Its code and required resources exist.
2. The project compiles.
3. Relevant client and dedicated-server behavior has been tested.
4. Save/load behavior is checked when the feature persists world or player data.
5. The corresponding roadmap entry and test notes are updated.

Latest verified run: [GitHub Actions 47825584588](https://github.com/StepanMalikov/SabnauticaMod/actions/runs/47825584588), commit `f41183e`. It passed datapack validation, Gradle, dedicated-server verification and artifact upload.
