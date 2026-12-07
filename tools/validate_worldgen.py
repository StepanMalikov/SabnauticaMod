#!/usr/bin/env python3
"""Validate the mod's Minecraft 1.21.1 datapack JSON and key worldgen links."""

from __future__ import annotations

import json
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
DATA_ROOT = ROOT / "src" / "main" / "resources" / "data"
NAMESPACE = "sabnauticamod"
DIMENSION_ID = "4546b"
DIMENSION_TYPE_ID = "subnautica"
BIOME_ID = "safe_shallows"
GENERATOR_ID = f"{NAMESPACE}:crater"


def fail(message: str) -> None:
    print(f"ERROR: {message}", file=sys.stderr)
    raise SystemExit(1)


def load_json(path: Path):
    try:
        with path.open("r", encoding="utf-8") as file:
            return json.load(file)
    except (OSError, json.JSONDecodeError) as exc:
        fail(f"{path.relative_to(ROOT)}: {exc}")


def main() -> None:
    if not DATA_ROOT.is_dir():
        fail(f"Missing datapack data directory: {DATA_ROOT}")

    json_files = sorted(DATA_ROOT.rglob("*.json"))
    if not json_files:
        fail("No datapack JSON files found")

    parsed = {path: load_json(path) for path in json_files}

    dimension_path = DATA_ROOT / NAMESPACE / "dimension" / f"{DIMENSION_ID}.json"
    type_path = DATA_ROOT / NAMESPACE / "dimension_type" / f"{DIMENSION_TYPE_ID}.json"
    biome_path = DATA_ROOT / NAMESPACE / "worldgen" / "biome" / f"{BIOME_ID}.json"

    for required in (dimension_path, type_path, biome_path):
        if required not in parsed:
            fail(f"Missing required worldgen file: {required.relative_to(ROOT)}")

    dimension = parsed[dimension_path]
    dimension_type = parsed[type_path]
    biome = parsed[biome_path]

    expected_type = f"{NAMESPACE}:{DIMENSION_TYPE_ID}"
    expected_biome = f"{NAMESPACE}:{BIOME_ID}"

    if dimension.get("type") != expected_type:
        fail(f"{dimension_path.name} must reference {expected_type}")

    generator = dimension.get("generator", {})
    if generator.get("type") != GENERATOR_ID:
        fail(f"4546B must use the registered generator {GENERATOR_ID}")

    biome_source = generator.get("biome_source", {})
    if biome_source.get("type") != "minecraft:fixed":
        fail("Initial 4546B checkpoint expects a fixed biome source")
    if biome_source.get("biome") != expected_biome:
        fail(f"4546B must reference biome {expected_biome}")

    height = dimension_type.get("height")
    min_y = dimension_type.get("min_y")
    logical_height = dimension_type.get("logical_height")
    if not all(isinstance(value, int) for value in (height, min_y, logical_height)):
        fail("Dimension type height fields must be integers")
    if height <= 0 or height % 16 != 0:
        fail("Dimension type height must be positive and divisible by 16")
    if min_y % 16 != 0:
        fail("Dimension type min_y must be divisible by 16")
    if logical_height <= 0 or logical_height > height:
        fail("Dimension type logical_height must be in the range 1..height")
    if min_y != -192 or height != 384:
        fail("Dimension type height must match the crater generator bounds (-192..191)")

    features = biome.get("features")
    if not isinstance(features, list) or len(features) != 11:
        fail("Biome features must contain exactly 11 generation-step lists")

    for index, feature_step in enumerate(features):
        if not isinstance(feature_step, list):
            fail(f"Biome feature generation step {index} must be a list")
        if not all(isinstance(feature, str) and ":" in feature for feature in feature_step):
            fail(f"Biome feature generation step {index} contains an invalid feature ID")

    print(f"Validated {len(json_files)} datapack JSON file(s).")
    print(f"Dimension: {NAMESPACE}:{DIMENSION_ID}")
    print(f"Generator: {GENERATOR_ID}")
    print(f"Dimension type: {expected_type}")
    print(f"Initial biome: {expected_biome}")
    print("JSON syntax and dimension/biome/generator references are valid.")
    print("Minecraft runtime registry loading still requires a game launch test.")


if __name__ == "__main__":
    main()
