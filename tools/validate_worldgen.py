#!/usr/bin/env python3
"""Validate the Subnautica 1.21.1 datapack JSON and key registry references."""

from __future__ import annotations

import json
import struct
import zlib
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
DATA_ROOT = ROOT / "src" / "main" / "resources" / "data"
NAMESPACE = "sabnauticamod"
DIMENSION_ID = "4546b"
DIMENSION_TYPE_ID = "subnautica"
GENERATOR_ID = f"{NAMESPACE}:crater"
BIOME_SOURCE_ID = f"{NAMESPACE}:crater"
BIOME_IDS = (
    "safe_shallows", "kelp_forest", "grassy_plateaus", "jellyshroom_caves",
    "mushroom_forest", "sparse_reef", "grand_reef", "northeastern_mushroom_forest",
    "dunes", "crash_zone", "lost_river", "inactive_lava_zone",
)
ADDITIONAL_BIOME_IDS = (
    "bulb_zone", "mountains", "underwater_islands", "sea_treaders_path", "crag_field",
    "deep_grand_reef", "northern_blood_kelp", "blood_kelp_trench", "deep_sparse_reef",
    "crash_zone_mesas", "floating_island", "mountain_island", "crater_edge",
    "kelp_forest_caves", "mushroom_forest_caves", "safe_shallows_caves",
    "grassy_plateaus_caves", "sea_treaders_tunnel_caves", "underwater_islands_caves",
    "mountains_caves", "bulb_zone_caves", "grand_reef_caves", "dunes_caves",
    "blood_kelp_caves", "lava_lakes",
)
FLORA_IDS = (
    "creepvine",
    "acid_mushroom",
    "jellyshroom",
    "bulb_bush",
    "bloodvine",
    "gel_sack",
    "ghost_weed",
    "sea_crown",
    "purple_pinecone",
    "deep_shroom",
    "bloodroot",
    "eye_stalk",
    "membrain_tree",
    "writhing_weed",
    "pygmy_fan",
    "blue_palm",
    "bulbo_tree",
    "cave_bush",
    "chinese_potato_plant",
    "fern_palm",
    "furled_papyrus",
    "gabes_feather",
    "grub_basket",
    "jaffa_cup",
    "lantern_tree",
    "marblemelon_plant",
    "ming_plant",
    "pink_cap",
    "redwort",
    "regress_shell",
    "rouge_cradle",
    "speckled_rattler",
    "spiked_horn_grass",
    "spotted_dockleaf",
    "sulfur_plant",
    "veined_nettle",
    "violet_beau",
    "voxel_shrub",
    "anchor_pods",
    "blood_grass",
    "brine_lily",
    "crab_claw_kelp",
    "giant_cove_tree",
    "tree_leech",
    "drooping_stingers",
    "tiger_plant",
    "grue_cluster",
    "jordis_tung",
    "spotted_reeds",
    "treespawn",
)
FAUNA_IDS = (
    "skyray",
    "peeper",
    "bladderfish",
    "boomerang",
    "garryfish",
    "holefish",
    "rabbit_ray",
    "floater",
    "crashfish",
    "gasopod",
    "stalker",
    "sand_shark",
    "reaper_leviathan",
    "cave_crawler",
    "bleeder",
    "hoverfish",
    "eyeye",
    "hoopfish",
    "mesmer",
    "biter",
    "spadefish",
    "reginald",
    "reefback_leviathan",
    "rockgrub",
    "warper",
    "shuttlebug",
    "boneshark",
    "jellyray",
    "crabsnake",
    "oculus",
    "ampeel",
    "ancient_floater",
    "reefback_juvenile",
    "sea_treader",
    "crabsquid",
    "ghost_leviathan",
    "blighter",
    "blood_crawler",
    "spinefish",
    "ghostray",
    "amoeboid",
    "river_prowler",
    "ghost_leviathan_juvenile",
    "lava_larva",
    "crimson_ray",
    "red_eyeye",
    "magmarang",
    "lava_lizard",
    "sea_dragon_leviathan",
    "sea_emperor_leviathan",
    "sea_emperor_baby",
    "sea_emperor_juvenile",
    "cuddlefish",
)

CUSTOM_TEXTURE_FLORA_IDS = frozenset(FLORA_IDS)
AUXILIARY_KELP_BLOCK_IDS = ("creepvine_frond", "creepvine_seed_cluster")

BIOME_SUBSTRATE_IDS = (
    "safe_shallows_floor",
    "kelp_forest_floor",
    "grassy_plateaus_floor",
    "mushroom_forest_floor",
    "northeastern_mushroom_forest_floor",
    "sparse_reef_floor",
    "grand_reef_floor",
    "dunes_floor",
    "crash_zone_floor",
    "jellyshroom_caves_floor",
    "lost_river_floor",
    "inactive_lava_zone_floor",
    "bulb_zone_floor",
    "mountains_floor",
    "underwater_islands_floor",
    "sea_treaders_path_floor",
    "crag_field_floor",
    "deep_grand_reef_floor",
    "northern_blood_kelp_floor",
    "blood_kelp_trench_floor",
    "deep_sparse_reef_floor",
    "crash_zone_mesas_floor",
    "floating_island_soil",
    "mountain_island_soil",
    "crater_edge_floor",
    "kelp_forest_caves_floor",
    "mushroom_forest_caves_floor",
    "safe_shallows_caves_floor",
    "grassy_plateaus_caves_floor",
    "sea_treaders_tunnel_caves_floor",
    "underwater_islands_caves_floor",
    "mountains_caves_floor",
    "bulb_zone_caves_floor",
    "grand_reef_caves_floor",
    "dunes_caves_floor",
    "blood_kelp_caves_floor",
    "lava_lakes_floor",
)

HARVESTABLE_FLORA_IDS = (
    "bloodroot", "bloodvine", "blue_palm", "bulb_bush",
    "bulbo_tree", "cave_bush", "chinese_potato_plant", "creepvine", "eye_stalk", "fern_palm", "furled_papyrus", "gabes_feather", "gel_sack",
    "ghost_weed", "grub_basket", "jaffa_cup", "jellyshroom", "lantern_tree",
    "marblemelon_plant", "membrain_tree", "ming_plant", "pink_cap", "purple_pinecone",
    "pygmy_fan", "redwort", "regress_shell", "rouge_cradle", "sea_crown",
    "speckled_rattler", "spiked_horn_grass", "spotted_dockleaf", "sulfur_plant",
    "veined_nettle", "violet_beau", "voxel_shrub", "writhing_weed",
)
NON_HARVESTABLE_FLORA_IDS = (
    "anchor_pods", "blood_grass", "brine_lily", "crab_claw_kelp",
    "giant_cove_tree", "tree_leech",
)
HAZARDOUS_FLORA_IDS = ("acid_mushroom", "deep_shroom", "drooping_stingers", "tiger_plant")
MINOR_FLORA_IDS = ("grue_cluster", "jordis_tung", "spotted_reeds", "treespawn")
FLORA_TAG_GROUPS = {
    "all_flora": FLORA_IDS,
    "harvestable_flora": HARVESTABLE_FLORA_IDS,
    "non_harvestable_flora": NON_HARVESTABLE_FLORA_IDS,
    "hazardous_flora": HAZARDOUS_FLORA_IDS,
    "minor_flora": MINOR_FLORA_IDS,
}



BIOME_REGION_MAP = {
    "safe_shallows": "SAFE_SHALLOWS",
    "kelp_forest": "KELP_FOREST",
    "grassy_plateaus": "GRASSY_PLATEAUS",
    "jellyshroom_caves": "JELLYSHROOM_CAVES",
    "mushroom_forest": "MUSHROOM_FOREST",
    "sparse_reef": "SPARSE_REEF",
    "grand_reef": "GRAND_REEF",
    "northeastern_mushroom_forest": "NORTHEASTERN_MUSHROOM_FOREST",
    "dunes": "DUNES",
    "crash_zone": "CRASH_ZONE",
    "lost_river": "LOST_RIVER",
    "inactive_lava_zone": "INACTIVE_LAVA_ZONE",
    "bulb_zone": "BULB_ZONE",
    "mountains": "MOUNTAINS",
    "underwater_islands": "UNDERWATER_ISLANDS",
    "sea_treaders_path": "SEA_TREADERS_PATH",
    "crag_field": "CRAG_FIELD",
    "deep_grand_reef": "DEEP_GRAND_REEF",
    "northern_blood_kelp": "NORTHERN_BLOOD_KELP",
    "blood_kelp_trench": "BLOOD_KELP_TRENCH",
    "deep_sparse_reef": "DEEP_SPARSE_REEF",
    "crash_zone_mesas": "CRASH_ZONE_MESAS",
    "floating_island": "FLOATING_ISLAND",
    "mountain_island": "MOUNTAIN_ISLAND",
    "crater_edge": "CRATER_EDGE",
    "kelp_forest_caves": "KELP_FOREST_CAVES",
    "mushroom_forest_caves": "MUSHROOM_FOREST_CAVES",
    "safe_shallows_caves": "SAFE_SHALLOWS_CAVES",
    "grassy_plateaus_caves": "GRASSY_PLATEAUS_CAVES",
    "sea_treaders_tunnel_caves": "SEA_TREADERS_TUNNEL_CAVES",
    "underwater_islands_caves": "UNDERWATER_ISLANDS_CAVES",
    "mountains_caves": "MOUNTAINS_CAVES",
    "bulb_zone_caves": "BULB_ZONE_CAVES",
    "grand_reef_caves": "GRAND_REEF_CAVES",
    "dunes_caves": "DUNES_CAVES",
    "blood_kelp_caves": "BLOOD_KELP_CAVES",
    "lava_lakes": "LAVA_LAKES",
}

SUBSTRATE_BY_REGION = {
    "SAFE_SHALLOWS": "safe_shallows_floor",
    "KELP_FOREST": "kelp_forest_floor",
    "GRASSY_PLATEAUS": "grassy_plateaus_floor",
    "MUSHROOM_FOREST": "mushroom_forest_floor",
    "NORTHEASTERN_MUSHROOM_FOREST": "northeastern_mushroom_forest_floor",
    "SPARSE_REEF": "sparse_reef_floor",
    "GRAND_REEF": "grand_reef_floor",
    "DUNES": "dunes_floor",
    "CRASH_ZONE": "crash_zone_floor",
    "JELLYSHROOM_CAVES": "jellyshroom_caves_floor",
    "LOST_RIVER": "lost_river_floor",
    "INACTIVE_LAVA_ZONE": "inactive_lava_zone_floor",
    "BULB_ZONE": "bulb_zone_floor",
    "MOUNTAINS": "mountains_floor",
    "UNDERWATER_ISLANDS": "underwater_islands_floor",
    "SEA_TREADERS_PATH": "sea_treaders_path_floor",
    "CRAG_FIELD": "crag_field_floor",
    "DEEP_GRAND_REEF": "deep_grand_reef_floor",
    "NORTHERN_BLOOD_KELP": "northern_blood_kelp_floor",
    "BLOOD_KELP_TRENCH": "blood_kelp_trench_floor",
    "DEEP_SPARSE_REEF": "deep_sparse_reef_floor",
    "CRASH_ZONE_MESAS": "crash_zone_mesas_floor",
    "FLOATING_ISLAND": "floating_island_soil",
    "MOUNTAIN_ISLAND": "mountain_island_soil",
    "CRATER_EDGE": "crater_edge_floor",
    "KELP_FOREST_CAVES": "kelp_forest_caves_floor",
    "MUSHROOM_FOREST_CAVES": "mushroom_forest_caves_floor",
    "SAFE_SHALLOWS_CAVES": "safe_shallows_caves_floor",
    "GRASSY_PLATEAUS_CAVES": "grassy_plateaus_caves_floor",
    "SEA_TREADERS_TUNNEL_CAVES": "sea_treaders_tunnel_caves_floor",
    "UNDERWATER_ISLANDS_CAVES": "underwater_islands_caves_floor",
    "MOUNTAINS_CAVES": "mountains_caves_floor",
    "BULB_ZONE_CAVES": "bulb_zone_caves_floor",
    "GRAND_REEF_CAVES": "grand_reef_caves_floor",
    "DUNES_CAVES": "dunes_caves_floor",
    "BLOOD_KELP_CAVES": "blood_kelp_caves_floor",
    "LAVA_LAKES": "lava_lakes_floor",
}



def fail(message: str) -> None:
    print(f"ERROR: {message}", file=sys.stderr)
    raise SystemExit(1)


def load_json(path: Path):
    try:
        with path.open("r", encoding="utf-8") as file:
            return json.load(file)
    except (OSError, json.JSONDecodeError) as exc:
        fail(f"{path.relative_to(ROOT)}: {exc}")



def validate_texture(path: Path, expected_size: int, require_transparency: bool = False, require_opaque: bool = False) -> None:
    data = path.read_bytes()
    if len(data) < 33 or data[:8] != b"\x89PNG\r\n\x1a\n":
        fail(f"{path.name}: texture is not a valid PNG file")

    width, height, bit_depth, color_type = struct.unpack(">IIBB", data[16:26])
    if (width, height) != (expected_size, expected_size):
        fail(f"{path.name}: texture must be {expected_size}x{expected_size} pixels")
    if bit_depth != 8 or color_type != 6:
        fail(f"{path.name}: texture must use 8-bit RGBA colour")

    image_data = []
    offset = 8
    while offset + 12 <= len(data):
        length = struct.unpack(">I", data[offset:offset + 4])[0]
        kind = data[offset + 4:offset + 8]
        start = offset + 8
        end = start + length
        if end + 4 > len(data):
            fail(f"{path.name}: PNG chunk extends beyond the file")
        if kind == b"IDAT":
            image_data.append(data[start:end])
        offset = end + 4
        if kind == b"IEND":
            break

    try:
        decoded = zlib.decompress(b"".join(image_data))
    except zlib.error as exc:
        fail(f"{path.name}: PNG image data cannot be decompressed: {exc}")

    stride = 1 + width * 4
    if len(decoded) != height * stride:
        fail(f"{path.name}: decoded pixel data has an unexpected length")
    alpha_values = set()
    for y in range(height):
        row = decoded[y * stride:(y + 1) * stride]
        if row[0] != 0:
            fail(f"{path.name}: unsupported PNG row filter {row[0]}")
        alpha_values.update(row[4::4])

    if require_transparency and not ({0, 255} <= alpha_values):
        fail(f"{path.name}: flora sprite must have transparent background and opaque pixels")
    if require_opaque and alpha_values != {255}:
        fail(f"{path.name}: texture must be fully opaque")

def validate_feature_steps(path: Path, biome: dict) -> None:
    features = biome.get("features")
    if not isinstance(features, list) or len(features) != 11:
        fail(f"{path.name}: biome features must contain exactly 11 generation-step lists")

    for index, feature_step in enumerate(features):
        if not isinstance(feature_step, list):
            fail(f"{path.name}: feature generation step {index} must be a list")
        if not all(isinstance(feature, str) and ":" in feature for feature in feature_step):
            fail(f"{path.name}: feature generation step {index} contains an invalid feature ID")

    spawners = biome.get("spawners")
    if not isinstance(spawners, dict):
        fail(f"{path.name}: spawners must be an object")
    if not all(isinstance(entries, list) for entries in spawners.values()):
        fail(f"{path.name}: each spawner category must be a list")


def main() -> None:
    if not DATA_ROOT.is_dir():
        fail(f"Missing datapack data directory: {DATA_ROOT}")

    json_files = sorted(DATA_ROOT.rglob("*.json"))
    if not json_files:
        fail("No datapack JSON files found")

    parsed = {path: load_json(path) for path in json_files}

    dimension_path = DATA_ROOT / NAMESPACE / "dimension" / f"{DIMENSION_ID}.json"
    type_path = DATA_ROOT / NAMESPACE / "dimension_type" / f"{DIMENSION_TYPE_ID}.json"

    for required in (dimension_path, type_path):
        if required not in parsed:
            fail(f"Missing required worldgen file: {required.relative_to(ROOT)}")

    dimension = parsed[dimension_path]
    dimension_type = parsed[type_path]

    expected_type = f"{NAMESPACE}:{DIMENSION_TYPE_ID}"
    if dimension.get("type") != expected_type:
        fail(f"{dimension_path.name} must reference {expected_type}")

    generator = dimension.get("generator", {})
    if generator.get("type") != GENERATOR_ID:
        fail(f"4546B must use the registered generator {GENERATOR_ID}")

    biome_source = generator.get("biome_source", {})
    if biome_source.get("type") != BIOME_SOURCE_ID:
        fail(f"4546B must use the registered biome source {BIOME_SOURCE_ID}")

    additional = biome_source.get("additional_biomes")
    if not isinstance(additional, list) or len(additional) != len(ADDITIONAL_BIOME_IDS):
        fail("Biome source additional_biomes must contain exactly 25 biome IDs")

    for index, biome_id in enumerate(BIOME_IDS + ADDITIONAL_BIOME_IDS):
        expected_biome = f"{NAMESPACE}:{biome_id}"
        actual_biome = biome_source.get(biome_id) if index < len(BIOME_IDS) else additional[index - len(BIOME_IDS)]
        if actual_biome != expected_biome:
            fail(f"Biome source entry {biome_id} must reference {expected_biome}")

        biome_path = DATA_ROOT / NAMESPACE / "worldgen" / "biome" / f"{biome_id}.json"
        if biome_path not in parsed:
            fail(f"Missing biome resource: {biome_path.relative_to(ROOT)}")
        validate_feature_steps(biome_path, parsed[biome_path])
        inherited_flora = {
            "minecraft:seagrass_normal",
            "minecraft:seagrass_simple",
            "minecraft:kelp_cold",
        }
        generic_flora = inherited_flora.intersection(
            parsed[biome_path]["features"][9]
        )
        if generic_flora:
            fail(
                f"{biome_path.name}: generic vanilla flora {', '.join(sorted(generic_flora))} "
                "must be disabled; use the biome-specific Subnautica palette instead"
            )

    asset_root = ROOT / "src" / "main" / "resources" / "assets" / NAMESPACE
    loot_root = DATA_ROOT / NAMESPACE / "loot_table" / "blocks"
    fauna_source = ROOT / "src" / "main" / "java" / "dev" / "sabnauticamod" / "fauna" / "FaunaSpecies.java"
    if not fauna_source.is_file():
        fail("Missing FaunaSpecies.java")
    source_text = fauna_source.read_text(encoding="utf-8")
    source_fauna_ids = tuple(re.findall(r'^\s*[A-Z][A-Z0-9_]*\("([a-z0-9_]+)"', source_text, re.MULTILINE))
    if source_fauna_ids != FAUNA_IDS:
        fail("FAUNA_IDS must exactly match the FaunaSpecies enum order and IDs")

    fauna_model_path = ROOT / "src" / "main" / "java" / "dev" / "sabnauticamod" / "client" / "AquaticFaunaModel.java"
    model_text = fauna_model_path.read_text(encoding="utf-8").replace(" ", "")
    if "textures/entity/" not in source_text or "LayerDefinition.create(mesh,128,128)" not in model_text:
        fail("Fauna texture path or 128x128 model layer is not configured")

    entity_texture_root = asset_root / "textures" / "entity"
    for species_id in FAUNA_IDS:
        texture_path = entity_texture_root / f"{species_id}.png"
        if not texture_path.is_file():
            fail(f"Missing fauna skin: {texture_path.relative_to(ROOT)}")
        validate_texture(texture_path, 128, require_opaque=True)

    for plant_id in FLORA_IDS:
        blockstate_path = asset_root / "blockstates" / f"{plant_id}.json"
        block_model_path = asset_root / "models" / "block" / f"{plant_id}.json"
        item_model_path = asset_root / "models" / "item" / f"{plant_id}.json"
        texture_path = asset_root / "textures" / "block" / f"{plant_id}.png"
        loot_path = loot_root / f"{plant_id}.json"
        for required in (blockstate_path, block_model_path, item_model_path, texture_path, loot_path):
            if not required.is_file():
                fail(f"Missing flora resource: {required.relative_to(ROOT)}")

        blockstate = load_json(blockstate_path)
        model = load_json(block_model_path)
        item_model = load_json(item_model_path)
        loot = load_json(loot_path)
        variants = blockstate.get("variants", {})
        expected_model = f"{NAMESPACE}:block/{plant_id}"
        for state_name in ("waterlogged=false", "waterlogged=true"):
            if variants.get(state_name, {}).get("model") != expected_model:
                fail(f"{blockstate_path.name}: missing {state_name} model mapping")
        if model.get("parent") != "minecraft:block/block":
            fail(f"{block_model_path.name}: flora model must use the vanilla block base")
        if model.get("render_type") != "minecraft:cutout":
            fail(f"{block_model_path.name}: transparent flora model must use minecraft:cutout")
        elements = model.get("elements", [])
        if len(elements) < 5:
            fail(f"{block_model_path.name}: flora must have at least five 3D model elements")
        for element in elements:
            faces = element.get("faces", {})
            if set(faces) != {"north", "south", "east", "west", "up", "down"}:
                fail(f"{block_model_path.name}: every flora cuboid must define six faces")
            if any(face.get("texture") != "#plant" for face in faces.values()):
                fail(f"{block_model_path.name}: flora faces must use the plant texture")

        validate_texture(texture_path, 32, require_transparency=True)
        plant_texture = model.get("textures", {}).get("plant")
        if plant_texture != f"{NAMESPACE}:block/{plant_id}":
            fail(f"{block_model_path.name}: unique flora texture reference is invalid")

        if item_model.get("parent") != f"{NAMESPACE}:block/{plant_id}":
            fail(f"{item_model_path.name}: item model must inherit its block model")
        if loot.get("type") != "minecraft:block" or not loot.get("pools"):
            fail(f"{loot_path.name}: block loot table is missing its pool")



    for part_id in AUXILIARY_KELP_BLOCK_IDS:
        blockstate_path = asset_root / "blockstates" / f"{part_id}.json"
        block_model_path = asset_root / "models" / "block" / f"{part_id}.json"
        texture_path = asset_root / "textures" / "block" / f"{part_id}.png"
        for required in (blockstate_path, block_model_path, texture_path):
            if not required.is_file():
                fail(f"Missing Kelp Forest component resource: {required.relative_to(ROOT)}")
        blockstate = load_json(blockstate_path)
        model = load_json(block_model_path)
        expected_model = f"{NAMESPACE}:block/{part_id}"
        variants = blockstate.get("variants", {})
        for state_name in ("waterlogged=false", "waterlogged=true"):
            if variants.get(state_name, {}).get("model") != expected_model:
                fail(f"{blockstate_path.name}: missing {state_name} model mapping")
        if model.get("parent") != "minecraft:block/block" or model.get("render_type") != "minecraft:cutout":
            fail(f"{block_model_path.name}: Kelp component must use the cutout block model")
        if model.get("textures", {}).get("plant") != f"{NAMESPACE}:block/{part_id}":
            fail(f"{block_model_path.name}: Kelp component texture reference is invalid")
        elements = model.get("elements", [])
        if len(elements) < 6:
            fail(f"{block_model_path.name}: Kelp component requires layered 3D geometry")
        for element in elements:
            faces = element.get("faces", {})
            if set(faces) != {"north", "south", "east", "west", "up", "down"}:
                fail(f"{block_model_path.name}: each cuboid must define six faces")
            if any(face.get("texture") != "#plant" for face in faces.values()):
                fail(f"{block_model_path.name}: each face must reference #plant")
        validate_texture(texture_path, 32, require_transparency=True)

    for substrate_id in BIOME_SUBSTRATE_IDS:
        blockstate_path = asset_root / "blockstates" / f"{substrate_id}.json"
        block_model_path = asset_root / "models" / "block" / f"{substrate_id}.json"
        item_model_path = asset_root / "models" / "item" / f"{substrate_id}.json"
        texture_path = asset_root / "textures" / "block" / f"{substrate_id}.png"
        loot_path = loot_root / f"{substrate_id}.json"
        for required in (blockstate_path, block_model_path, item_model_path, texture_path, loot_path):
            if not required.is_file():
                fail(f"Missing biome substrate resource: {required.relative_to(ROOT)}")

        blockstate = load_json(blockstate_path)
        model = load_json(block_model_path)
        item_model = load_json(item_model_path)
        loot = load_json(loot_path)
        variants = blockstate.get("variants", {})
        expected_model = f"{NAMESPACE}:block/{substrate_id}"
        if variants.get("", {}).get("model") != expected_model:
            fail(f"{blockstate_path.name}: missing full-block model mapping")
        if model.get("parent") != "minecraft:block/cube_all":
            fail(f"{block_model_path.name}: biome substrate must use a cube_all model")
        if model.get("textures", {}).get("all") != f"{NAMESPACE}:block/{substrate_id}":
            fail(f"{block_model_path.name}: unique substrate texture reference is invalid")
        if item_model.get("parent") != expected_model:
            fail(f"{item_model_path.name}: item model must inherit its block model")
        if loot.get("type") != "minecraft:block" or not loot.get("pools"):
            fail(f"{loot_path.name}: biome substrate block loot table is missing its pool")

        validate_texture(texture_path, 32, require_opaque=True)

    language_root = asset_root / "lang"
    expected_translation_keys = {f"block.{NAMESPACE}.{plant_id}" for plant_id in FLORA_IDS}
    expected_translation_keys.update(
        f"biome.{NAMESPACE}.{biome_id}" for biome_id in BIOME_IDS + ADDITIONAL_BIOME_IDS
    )
    expected_translation_keys.update(
        f"block.{NAMESPACE}.{substrate_id}" for substrate_id in BIOME_SUBSTRATE_IDS
    )
    expected_translation_keys.update(
        f"entity.{NAMESPACE}.{species_id}" for species_id in FAUNA_IDS
    )
    for locale in ("en_us", "ru_ru"):
        language_path = language_root / f"{locale}.json"
        if not language_path.is_file():
            fail(f"Missing flora language file: {language_path.relative_to(ROOT)}")
        language = load_json(language_path)
        missing_translations = expected_translation_keys - set(language)
        if missing_translations:
            fail(f"{locale}.json is missing block/biome translations: {', '.join(sorted(missing_translations))}")

    tag_root = DATA_ROOT / NAMESPACE / "tags"
    for tag_name, plant_ids in FLORA_TAG_GROUPS.items():
        expected_values = {f"{NAMESPACE}:{plant_id}" for plant_id in plant_ids}
        for tag_kind in ("block", "item"):
            tag_path = tag_root / tag_kind / f"{tag_name}.json"
            if tag_path not in parsed:
                fail(f"Missing {tag_kind} flora tag: {tag_path.relative_to(ROOT)}")
            tag = parsed[tag_path]
            actual_values = set(tag.get("values", []))
            if tag.get("replace") is not False or actual_values != expected_values:
                fail(f"{tag_path.relative_to(ROOT)}: tag values do not match {tag_name}")


    expected_substrate_values = {f"{NAMESPACE}:{substrate_id}" for substrate_id in BIOME_SUBSTRATE_IDS}
    for tag_kind in ("block", "item"):
        tag_path = tag_root / tag_kind / "biome_substrates.json"
        if tag_path not in parsed:
            fail(f"Missing {tag_kind} biome substrate tag: {tag_path.relative_to(ROOT)}")
        tag = parsed[tag_path]
        if tag.get("replace") is not False or set(tag.get("values", [])) != expected_substrate_values:
            fail(f"{tag_path.relative_to(ROOT)} does not match the complete biome substrate catalogue")

    known_flora = set(FLORA_IDS)
    features_source_path = ROOT / "src" / "main" / "java" / "dev" / "sabnauticamod" / "worldgen" / "CraterWorldFeatures.java"
    blocks_source_path = ROOT / "src" / "main" / "java" / "dev" / "sabnauticamod" / "registry" / "ModBlocks.java"
    features_source = features_source_path.read_text(encoding="utf-8")
    blocks_source = blocks_source_path.read_text(encoding="utf-8")
    registered_block_ids = {
        constant.lower()
        for constant in re.findall(r"DeferredBlock<Block>\s+([A-Z_]+)\s*=", blocks_source)
    }
    if registered_block_ids != set(FLORA_IDS) | set(AUXILIARY_KELP_BLOCK_IDS) | set(BIOME_SUBSTRATE_IDS):
        fail("Registered blocks must exactly match the 50 flora and 37 biome substrate IDs")

    palette_arrays = {}
    for match in re.finditer(
        r"private static final BlockState\[\]\s+([A-Z_]+)\s*=\s*states\((.*?)\);",
        features_source,
        re.DOTALL,
    ):
        palette_arrays[match.group(1)] = {
            constant.lower()
            for constant in re.findall(r"ModBlocks\.([A-Z_]+)\.get\(\)", match.group(2))
        }

    flora_switch_match = re.search(
        r"private static BlockState\[\]\s+floraFor\([\s\S]*?return switch\s*\(region\)\s*\{([\s\S]*?)\n\s*\};",
        features_source,
    )
    if flora_switch_match is None:
        fail("CraterWorldFeatures.floraFor switch is missing")

    selected_palette_names = set(re.findall(r"->\s*([A-Z_]+)\s*;", flora_switch_match.group(1)))
    selected_palettes = selected_palette_names & set(palette_arrays)
    placed_block_ids = set().union(*(palette_arrays[name] for name in selected_palettes))
    if set(FLORA_IDS) != placed_block_ids:
        missing_placements = set(FLORA_IDS) - placed_block_ids
        fail(f"Flora blocks are missing from active biome palettes: {', '.join(sorted(missing_placements))}")

    layout_source = (
        ROOT / "src" / "main" / "java" / "dev" / "sabnauticamod" / "worldgen" / "CraterBiomeLayout.java"
    ).read_text(encoding="utf-8")
    region_match = re.search(r"public enum Region\s*\{([^}]*)\}", layout_source, re.DOTALL)
    if region_match is None:
        fail("CraterBiomeLayout.Region enum is missing")
    region_names = set(re.findall(r"\b[A-Z][A-Z_]+\b", region_match.group(1)))

    def switch_cases(source: str) -> set[str]:
        return {
            name.strip()
            for group in re.findall(r"case ([A-Z_,\s]+) ->", source)
            for name in group.split(",")
        }

    biome_source_path = (
        ROOT / "src" / "main" / "java" / "dev" / "sabnauticamod" / "worldgen" / "CraterBiomeSource.java"
    )
    biome_source_text = biome_source_path.read_text(encoding="utf-8")
    if switch_cases(biome_source_text) != region_names:
        fail("CraterBiomeSource does not map every declared biome region exactly once")

    additional_index_pairs = re.findall(
        r"case\s+([A-Z_]+)\s*->\s*additionalBiomes\.get\((\d+)\)",
        biome_source_text,
    )
    if len(additional_index_pairs) != len(ADDITIONAL_BIOME_IDS):
        fail("CraterBiomeSource must map exactly 25 additional biome holders")
    parsed_additional_map = {
        int(index): region for region, index in additional_index_pairs
    }
    expected_additional_map = {
        index: biome_id.upper()
        for index, biome_id in enumerate(ADDITIONAL_BIOME_IDS)
    }
    if len(parsed_additional_map) != len(additional_index_pairs):
        fail("CraterBiomeSource additional_biomes switch contains duplicate indices")
    if parsed_additional_map != expected_additional_map:
        mismatches = [
            f"index {index}: expected {expected_additional_map[index]}, "
            f"found {parsed_additional_map.get(index, '<missing>')}"
            for index in range(len(ADDITIONAL_BIOME_IDS))
            if parsed_additional_map.get(index) != expected_additional_map[index]
        ]
        fail("dimension/4546b.json additional_biomes order does not match CraterBiomeSource: "
             + "; ".join(mismatches))
    if switch_cases(flora_switch_match.group(1)) != region_names:
        fail("CraterWorldFeatures.floraFor does not map every declared biome region exactly once")
    substrate_switch_match = re.search(
        r"private static BlockState\s+substrateFor\([\s\S]*?return switch\s*\(region\)\s*\{([\s\S]*?)\n\s*\};",
        features_source,
    )
    if substrate_switch_match is None:
        fail("CraterWorldFeatures.substrateFor switch is missing")
    if switch_cases(substrate_switch_match.group(1)) != region_names:
        fail("CraterWorldFeatures.substrateFor does not map every declared biome region exactly once")
    if set(SUBSTRATE_BY_REGION) != region_names or set(SUBSTRATE_BY_REGION.values()) != set(BIOME_SUBSTRATE_IDS):
        fail("Biome substrate map must cover all 37 regions with 37 unique blocks")
    region_to_substrate = {}
    for region_group, block_constant in re.findall(
        r"case ([A-Z_,\s]+) -> ModBlocks\.([A-Z_]+)\.get\(\)\.defaultBlockState\(\);",
        substrate_switch_match.group(1),
    ):
        for region_name in region_group.split(","):
            region_to_substrate[region_name.strip()] = block_constant.lower()
    for region_name, substrate_id in SUBSTRATE_BY_REGION.items():
        if region_to_substrate.get(region_name) != substrate_id:
            fail(f"Biome region {region_name} is not connected to its dedicated substrate block")


    flora_region_to_palette = {}
    for region_group, palette_name in re.findall(
        r"case ([A-Z_,\s]+) -> ([A-Z_]+);", flora_switch_match.group(1)
    ):
        for region_name in region_group.split(","):
            flora_region_to_palette[region_name.strip()] = palette_name

    if set(BIOME_REGION_MAP) != set(BIOME_IDS + ADDITIONAL_BIOME_IDS):
        fail("Biome-to-region flora map does not cover all 37 registered biomes")
    for biome_id, region_name in BIOME_REGION_MAP.items():
        palette_name = flora_region_to_palette.get(region_name)
        if palette_name is None:
            fail(f"Biome {biome_id} has no flora palette mapping for {region_name}")
        expected_flora = sorted(
            f"{NAMESPACE}:{plant_id}" for plant_id in palette_arrays.get(palette_name, [])
        )
        if palette_name == "EMPTY_FLORA":
            expected_flora = []
        for tag_kind in ("block", "item"):
            tag_path = tag_root / tag_kind / "biomes" / f"{biome_id}_flora.json"
            if tag_path not in parsed:
                fail(f"Missing per-biome {tag_kind} flora tag: {tag_path.relative_to(ROOT)}")
            tag = parsed[tag_path]
            if tag.get("replace") is not False or sorted(tag.get("values", [])) != expected_flora:
                fail(f"{tag_path.relative_to(ROOT)} does not match the active {palette_name} palette")


    for biome_id, region_name in BIOME_REGION_MAP.items():
        substrate_id = SUBSTRATE_BY_REGION.get(region_name)
        if substrate_id is None:
            fail(f"Biome {biome_id} has no dedicated substrate mapping")
        expected_values = [f"{NAMESPACE}:{substrate_id}"]
        for tag_kind in ("block", "item"):
            tag_path = tag_root / tag_kind / "biomes" / f"{biome_id}_substrate.json"
            if tag_path not in parsed:
                fail(f"Missing per-biome {tag_kind} substrate tag: {tag_path.relative_to(ROOT)}")
            tag = parsed[tag_path]
            if tag.get("replace") is not False or tag.get("values", []) != expected_values:
                fail(f"{tag_path.relative_to(ROOT)} does not contain its one dedicated substrate block")

    categorized_flora = (
        set(HARVESTABLE_FLORA_IDS)
        | set(NON_HARVESTABLE_FLORA_IDS)
        | set(HAZARDOUS_FLORA_IDS)
        | set(MINOR_FLORA_IDS)
    )
    if known_flora != categorized_flora:
        fail("Flora catalogue categories do not cover the complete 50-species registry")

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
    terrain_source_path = (
        ROOT / "src" / "main" / "java" / "dev" / "sabnauticamod" / "worldgen" / "CraterTerrain.java"
    )
    terrain_source = terrain_source_path.read_text(encoding="utf-8")
    min_y_match = re.search(r"public static final int MIN_Y = (-?\d+);", terrain_source)
    max_y_match = re.search(r"public static final int MAX_Y = (-?\d+);", terrain_source)
    if min_y_match is None or max_y_match is None:
        fail("CraterTerrain MIN_Y/MAX_Y constants are missing or invalid")
    generator_min_y = int(min_y_match.group(1))
    generator_max_y = int(max_y_match.group(1))
    if min_y != generator_min_y or height != generator_max_y - generator_min_y:
        fail(
            "Dimension type height must match the crater generator bounds "
            f"({generator_min_y}..{generator_max_y - 1})"
        )

    print(f"Validated {len(json_files)} datapack JSON file(s).")
    print(f"Dimension: {NAMESPACE}:{DIMENSION_ID}")
    print(f"Generator: {GENERATOR_ID}")
    print(f"Biome source: {BIOME_SOURCE_ID}")
    print(f"Biome definitions: {len(BIOME_IDS) + len(ADDITIONAL_BIOME_IDS)}")
    print(f"Dedicated flora blocks: {len(FLORA_IDS)} with individual 3D models, textures, item models and loot tables.")
    print("Validated 5 global block/item flora tag groups.")
    print("Validated per-biome block/item flora tags against the active palettes for all 37 biomes.")
    print("Validated all 37 dedicated substrate blocks, models, textures, loot tables and per-biome tags.")
    print("Validated English and Russian names for all 53 fauna, 50 flora blocks, 37 biome substrate blocks and 37 biomes.")
    print("Validated that generic vanilla seagrass/kelp generation is disabled in all 37 biomes.")
    print("Validated that every registered flora block is assigned to at least one biome palette.")
    print("JSON syntax and dimension/generator/biome/flora references are valid.")
    print("Minecraft runtime registry loading is checked separately by the dedicated-server CI run.")


if __name__ == "__main__":
    main()
