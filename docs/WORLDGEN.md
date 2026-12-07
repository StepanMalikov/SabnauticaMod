# 4546B world-generation checkpoint

## Current implementation

The dimension `sabnauticamod:4546b` uses the registered `sabnauticamod:crater` chunk generator.

The generator creates each column from a deterministic function of world X/Z coordinates. The same coordinate always has the same floor height, so neighboring chunks share exact edge heights.

The current vertical range is Y=-192 through Y=191. Sea level is Y=63. Low terrain is filled with water; elevated rim terrain remains above the waterline.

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

Minecraft quart coordinates are converted to block coordinates by `CraterBiomeSource`, which delegates region selection to `CraterBiomeLayout`.

The first-pass layout uses these deterministic rules:

| Region | Coordinate rule | Biome |
|---|---|---|
| Central shelf | Radius below 520 | Safe Shallows |
| Inner ring | Radius 520-950 | Kelp Forest |
| Mid basin | Radius 950-1,320 | Grassy Plateaus |
| Northwest mid ring | Radius 1,320-1,720, X negative, Z negative | Mushroom Forest |
| Western mid ring | Radius 1,320-1,720, X negative, Z nonnegative | Sparse Reef |
| Remaining mid ring | Radius 1,320-1,720 | Grassy Plateaus |
| Outer quadrant X negative, Z nonnegative | Radius 1,720-2,200 | Grand Reef |
| Outer quadrant X negative, Z negative | Radius 1,720-2,200 | Blood Kelp |
| Outer quadrant X nonnegative, Z negative | Radius 1,720-2,200 | Dunes |
| Outer quadrant X nonnegative, Z nonnegative | Radius 1,720-2,200 | Crash Zone |
| Deep cave volume | Y below -100 and radius below 1,300, except the deeper lava core | Lost River |
| Deep inner cave volume | Y below -150 and radius below 700 | Lava Zone |

Outside the 2,200-block radius, the current selector falls back to Crash Zone in the nonnegative-X/nonnegative-Z quadrant and Dunes elsewhere. The region boundaries are a first layout, not a surveyed recreation of the original map.

Lost River and Lava Zone are selected by depth and horizontal radius. Their biome assignment does not mean the cave tunnels have already been carved; the current terrain is still solid below the main seabed.

## Biome resources

The data pack defines 11 biomes:
- Safe Shallows
- Kelp Forest
- Grassy Plateaus
- Mushroom Forest
- Sparse Reef
- Grand Reef
- Blood Kelp
- Dunes
- Crash Zone
- Lost River
- Lava Zone

The current definitions reuse vanilla underwater feature references and ambient cave sound, with region-specific fog, sky and water color values. They do not yet include custom flora, fauna, cave geometry, lava materials, structures or landmark placement.

## Generated materials

- Bedrock at the bottom build limit.
- Stone as the main subsurface material.
- Sandstone below underwater sand.
- Sand at the exposed floor.
- Water above underwater terrain through Y=63.
- Air above the sea surface.

## Verification

The Gradle `check` task runs smoke tests for the crater height profile and all 11 pure coordinate-region classifications. The Python validator checks JSON syntax, dimension references, biome-source registry references and the presence/shape of all 11 biome resources.

GitHub Actions run `47782103476` launched a real NeoForge 1.21.1 dedicated server. It loaded `sabnauticamod:4546b`, generated the center chunk and verified sand at Y=27, water at Y=40 and air at Y=70. It then queried the actual biome returned by Minecraft at one representative position for each of the 11 biome IDs. All 11 runtime checks passed.

This validates dynamic dimension/biome registry loading and sampled biome selection. It does **not** validate the visual look of the regions, every biome border, cave geometry or exact Subnautica map fidelity.

## Next world-generation work

1. Inspect biome boundaries visually in a NeoForge client.
2. Implement connected underwater cave networks so Lost River and Lava Zone occupy real open space.
3. Add biome-specific seabed materials and decoration.
4. Replace approximate radii and quadrants with a documented reference-coordinate map.
5. Add large landmarks, wrecks and Aurora placement after the terrain foundation is stable.
