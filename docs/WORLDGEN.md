# 4546B world-generation checkpoint

## Current implementation

The dimension `sabnauticamod:4546b` uses the registered `sabnauticamod:crater` chunk generator.

The generator creates each column from a deterministic function of world X/Z coordinates. This means a chunk does not need to inspect neighboring chunks to calculate its edge, so the same coordinate always has the same floor height.

The current vertical range is Y=-192 through Y=191. Sea level is Y=63. Low terrain is filled with water; elevated rim terrain remains above the waterline.

## First-pass radial profile

The center of the map is at (0, 0). The current profile is intentionally simple and serves as a procedural foundation:

| Region | Approximate radius from center | Intended result |
|---|---:|---|
| Central shelf | 0-250 blocks | Shallow central seabed around Y=24 |
| Main basin slope | 250-1,680 blocks | Seabed descends toward roughly Y=-54 |
| Outer basin shelf | 1,450-1,750 blocks | Deeper floor, around Y=-78 |
| Raised crater rim | Centered near 1,840 blocks | High circular ridge, with peak near Y=150 |
| Outer drop-off | 1,980-2,450 blocks | Rapid descent into deep water, clamped near Y=-190 |

Three scales of deterministic value noise add small surface variation. The current noise amplitudes are intentionally modest so they do not erase the large-scale crater shape.

These values are a first gameplay-oriented approximation. They are **not measured coordinates from the original Subnautica world** and should not be treated as map-accurate.

## Generated materials

- Bedrock at the bottom build limit.
- Stone as the main subsurface material.
- Sandstone below underwater sand.
- Sand at the exposed floor.
- Water above underwater terrain through Y=63.
- Air above the sea surface.

Custom caves, lava materials, islands with distinctive geology, biome-based materials, structures and resource deposits have not been added yet.

## Tests

`CraterTerrainSmokeTest` verifies that the profile produces:
- A shallow center.
- A deeper outer basin.
- A rim that rises above sea level.
- A much deeper outer abyss.
- Deterministic output for repeated coordinate samples.

The Gradle `check` task runs this smoke test.

The GitHub Actions run for commit `4a3c767` also launched a real NeoForge 1.21.1 dedicated server. The server loaded `sabnauticamod:4546b`, generated the center chunk, and verified:
- Sand at the generated center floor (Y=27).
- Water in the central water column (Y=40).
- Air above sea level (Y=70).

This validates server-side dimension registry loading and a first generated chunk. It does **not** validate visual appearance, all chunk positions, or map fidelity.

## Next world-generation work

1. Inspect the dimension visually in a NeoForge client.
2. Replace approximate radii with a documented coordinate reference map.
3. Add region-specific biome selection and terrain modifiers.
4. Add caves, large landmarks and wreck placement after the terrain foundation is stable.
