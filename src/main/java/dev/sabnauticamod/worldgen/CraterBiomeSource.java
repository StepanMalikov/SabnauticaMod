package dev.sabnauticamod.worldgen;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate;

import java.util.stream.Stream;

/**
 * Deterministic coordinate-based biome source for the 4546B crater.
 * Biome entries are datapack holders so biome definitions remain data-driven.
 */
public final class CraterBiomeSource extends BiomeSource {
    public static final MapCodec<CraterBiomeSource> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Biome.CODEC.fieldOf("safe_shallows").forGetter(CraterBiomeSource::safeShallows),
                    Biome.CODEC.fieldOf("kelp_forest").forGetter(CraterBiomeSource::kelpForest),
                    Biome.CODEC.fieldOf("grassy_plateaus").forGetter(CraterBiomeSource::grassyPlateaus),
                    Biome.CODEC.fieldOf("jellyshroom_caves").forGetter(CraterBiomeSource::jellyshroomCaves),
                    Biome.CODEC.fieldOf("mushroom_forest").forGetter(CraterBiomeSource::mushroomForest),
                    Biome.CODEC.fieldOf("sparse_reef").forGetter(CraterBiomeSource::sparseReef),
                    Biome.CODEC.fieldOf("grand_reef").forGetter(CraterBiomeSource::grandReef),
                    Biome.CODEC.fieldOf("blood_kelp").forGetter(CraterBiomeSource::bloodKelp),
                    Biome.CODEC.fieldOf("dunes").forGetter(CraterBiomeSource::dunes),
                    Biome.CODEC.fieldOf("crash_zone").forGetter(CraterBiomeSource::crashZone),
                    Biome.CODEC.fieldOf("lost_river").forGetter(CraterBiomeSource::lostRiver),
                    Biome.CODEC.fieldOf("lava_zone").forGetter(CraterBiomeSource::lavaZone),
                    Biome.CODEC.listOf().fieldOf("additional_biomes").forGetter(CraterBiomeSource::additionalBiomes)
            ).apply(instance, CraterBiomeSource::new)
    );

    private final Holder<Biome> safeShallows;
    private final Holder<Biome> kelpForest;
    private final Holder<Biome> grassyPlateaus;
    private final Holder<Biome> jellyshroomCaves;
    private final Holder<Biome> mushroomForest;
    private final Holder<Biome> sparseReef;
    private final Holder<Biome> grandReef;
    private final Holder<Biome> bloodKelp;
    private final Holder<Biome> dunes;
    private final Holder<Biome> crashZone;
    private final Holder<Biome> lostRiver;
    private final Holder<Biome> lavaZone;
    private final java.util.List<Holder<Biome>> additionalBiomes;

    public CraterBiomeSource(
            Holder<Biome> safeShallows,
            Holder<Biome> kelpForest,
            Holder<Biome> grassyPlateaus,
            Holder<Biome> jellyshroomCaves,
            Holder<Biome> mushroomForest,
            Holder<Biome> sparseReef,
            Holder<Biome> grandReef,
            Holder<Biome> bloodKelp,
            Holder<Biome> dunes,
            Holder<Biome> crashZone,
            Holder<Biome> lostRiver,
            Holder<Biome> lavaZone,
            java.util.List<Holder<Biome>> additionalBiomes
    ) {
        this.safeShallows = safeShallows;
        this.kelpForest = kelpForest;
        this.grassyPlateaus = grassyPlateaus;
        this.jellyshroomCaves = jellyshroomCaves;
        this.mushroomForest = mushroomForest;
        this.sparseReef = sparseReef;
        this.grandReef = grandReef;
        this.bloodKelp = bloodKelp;
        this.dunes = dunes;
        this.crashZone = crashZone;
        this.lostRiver = lostRiver;
        this.lavaZone = lavaZone;
        if (additionalBiomes.size() != 10) {
            throw new IllegalArgumentException("Expected ten additional 4546B biome holders");
        }
        this.additionalBiomes = java.util.List.copyOf(additionalBiomes);
    }

    public Holder<Biome> safeShallows() { return safeShallows; }
    public Holder<Biome> kelpForest() { return kelpForest; }
    public Holder<Biome> grassyPlateaus() { return grassyPlateaus; }
    public Holder<Biome> jellyshroomCaves() { return jellyshroomCaves; }
    public Holder<Biome> mushroomForest() { return mushroomForest; }
    public Holder<Biome> sparseReef() { return sparseReef; }
    public Holder<Biome> grandReef() { return grandReef; }
    public Holder<Biome> bloodKelp() { return bloodKelp; }
    public Holder<Biome> dunes() { return dunes; }
    public Holder<Biome> crashZone() { return crashZone; }
    public Holder<Biome> lostRiver() { return lostRiver; }
    public Holder<Biome> lavaZone() { return lavaZone; }
    public java.util.List<Holder<Biome>> additionalBiomes() { return additionalBiomes; }

    @Override
    protected MapCodec<? extends BiomeSource> codec() {
        return CODEC;
    }

    @Override
    protected Stream<Holder<Biome>> collectPossibleBiomes() {
        return Stream.concat(
                Stream.of(
                        safeShallows, kelpForest, grassyPlateaus, jellyshroomCaves, mushroomForest,
                        sparseReef, grandReef, bloodKelp, dunes, crashZone, lostRiver, lavaZone
                ),
                additionalBiomes.stream()
        );
    }

    @Override
    public Holder<Biome> getNoiseBiome(int quartX, int quartY, int quartZ, Climate.Sampler sampler) {
        int blockX = quartX << 2;
        int blockY = quartY << 2;
        int blockZ = quartZ << 2;

        return switch (CraterBiomeLayout.at(blockX, blockY, blockZ)) {
            case SAFE_SHALLOWS -> safeShallows;
            case KELP_FOREST -> kelpForest;
            case GRASSY_PLATEAUS -> grassyPlateaus;
            case JELLYSHROOM_CAVES -> jellyshroomCaves;
            case MUSHROOM_FOREST -> mushroomForest;
            case SPARSE_REEF -> sparseReef;
            case GRAND_REEF -> grandReef;
            case BLOOD_KELP -> bloodKelp;
            case DUNES -> dunes;
            case CRASH_ZONE -> crashZone;
            case LOST_RIVER -> lostRiver;
            case LAVA_ZONE -> lavaZone;
            case BULB_ZONE -> additionalBiomes.get(0);
            case MOUNTAINS -> additionalBiomes.get(1);
            case UNDERWATER_ISLANDS -> additionalBiomes.get(2);
            case SEA_TREADERS_PATH -> additionalBiomes.get(3);
            case CRAG_FIELD -> additionalBiomes.get(4);
            case DEEP_GRAND_REEF -> additionalBiomes.get(5);
            case NORTHERN_BLOOD_KELP -> additionalBiomes.get(6);
            case BLOOD_KELP_TRENCH -> additionalBiomes.get(7);
            case DEEP_SPARSE_REEF -> additionalBiomes.get(8);
            case CRASH_ZONE_MESAS -> additionalBiomes.get(9);
        };
    }
}
