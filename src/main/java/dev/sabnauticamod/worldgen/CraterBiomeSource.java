package dev.sabnauticamod.worldgen;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate;
import java.util.stream.Stream;

/** Deterministic coordinate-based biome source for all 37 4546B regions. */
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
                    Biome.CODEC.fieldOf("northeastern_mushroom_forest").forGetter(CraterBiomeSource::northeasternMushroomForest),
                    Biome.CODEC.fieldOf("dunes").forGetter(CraterBiomeSource::dunes),
                    Biome.CODEC.fieldOf("crash_zone").forGetter(CraterBiomeSource::crashZone),
                    Biome.CODEC.fieldOf("lost_river").forGetter(CraterBiomeSource::lostRiver),
                    Biome.CODEC.fieldOf("inactive_lava_zone").forGetter(CraterBiomeSource::inactiveLavaZone),
                    Biome.CODEC.listOf().fieldOf("additional_biomes").forGetter(CraterBiomeSource::additionalBiomes)
            ).apply(instance, CraterBiomeSource::new));

    private final Holder<Biome> safeShallows, kelpForest, grassyPlateaus, jellyshroomCaves,
            mushroomForest, sparseReef, grandReef, northeasternMushroomForest, dunes,
            crashZone, lostRiver, inactiveLavaZone;
    private final java.util.List<Holder<Biome>> additionalBiomes;

    public CraterBiomeSource(Holder<Biome> safeShallows, Holder<Biome> kelpForest,
            Holder<Biome> grassyPlateaus, Holder<Biome> jellyshroomCaves,
            Holder<Biome> mushroomForest, Holder<Biome> sparseReef, Holder<Biome> grandReef,
            Holder<Biome> northeasternMushroomForest, Holder<Biome> dunes, Holder<Biome> crashZone,
            Holder<Biome> lostRiver, Holder<Biome> inactiveLavaZone,
            java.util.List<Holder<Biome>> additionalBiomes) {
        this.safeShallows=safeShallows; this.kelpForest=kelpForest; this.grassyPlateaus=grassyPlateaus;
        this.jellyshroomCaves=jellyshroomCaves; this.mushroomForest=mushroomForest;
        this.sparseReef=sparseReef; this.grandReef=grandReef;
        this.northeasternMushroomForest=northeasternMushroomForest; this.dunes=dunes;
        this.crashZone=crashZone; this.lostRiver=lostRiver; this.inactiveLavaZone=inactiveLavaZone;
        if (additionalBiomes.size()!=25) throw new IllegalArgumentException("Expected 25 additional 4546B biome holders");
        this.additionalBiomes=java.util.List.copyOf(additionalBiomes);
    }
    public Holder<Biome> safeShallows(){return safeShallows;}
    public Holder<Biome> kelpForest(){return kelpForest;}
    public Holder<Biome> grassyPlateaus(){return grassyPlateaus;}
    public Holder<Biome> jellyshroomCaves(){return jellyshroomCaves;}
    public Holder<Biome> mushroomForest(){return mushroomForest;}
    public Holder<Biome> sparseReef(){return sparseReef;}
    public Holder<Biome> grandReef(){return grandReef;}
    public Holder<Biome> northeasternMushroomForest(){return northeasternMushroomForest;}
    public Holder<Biome> dunes(){return dunes;}
    public Holder<Biome> crashZone(){return crashZone;}
    public Holder<Biome> lostRiver(){return lostRiver;}
    public Holder<Biome> inactiveLavaZone(){return inactiveLavaZone;}
    public java.util.List<Holder<Biome>> additionalBiomes(){return additionalBiomes;}
    @Override protected MapCodec<? extends BiomeSource> codec(){return CODEC;}
    @Override protected Stream<Holder<Biome>> collectPossibleBiomes(){
        return Stream.concat(Stream.of(safeShallows,kelpForest,grassyPlateaus,jellyshroomCaves,
                mushroomForest,sparseReef,grandReef,northeasternMushroomForest,dunes,crashZone,
                lostRiver,inactiveLavaZone),additionalBiomes.stream());
    }
    @Override public Holder<Biome> getNoiseBiome(int quartX,int quartY,int quartZ,Climate.Sampler sampler){
        return switch(CraterBiomeLayout.at(quartX<<2,quartY<<2,quartZ<<2)){
            case SAFE_SHALLOWS -> safeShallows;
            case KELP_FOREST -> kelpForest;
            case GRASSY_PLATEAUS -> grassyPlateaus;
            case JELLYSHROOM_CAVES -> jellyshroomCaves;
            case MUSHROOM_FOREST -> mushroomForest;
            case NORTHEASTERN_MUSHROOM_FOREST -> northeasternMushroomForest;
            case SPARSE_REEF -> sparseReef;
            case GRAND_REEF -> grandReef;
            case DUNES -> dunes;
            case CRASH_ZONE -> crashZone;
            case LOST_RIVER -> lostRiver;
            case INACTIVE_LAVA_ZONE -> inactiveLavaZone;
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
            case FLOATING_ISLAND -> additionalBiomes.get(10);
            case MOUNTAIN_ISLAND -> additionalBiomes.get(11);
            case CRATER_EDGE -> additionalBiomes.get(12);
            case KELP_FOREST_CAVES -> additionalBiomes.get(13);
            case MUSHROOM_FOREST_CAVES -> additionalBiomes.get(14);
            case SAFE_SHALLOWS_CAVES -> additionalBiomes.get(15);
            case GRASSY_PLATEAUS_CAVES -> additionalBiomes.get(16);
            case SEA_TREADERS_TUNNEL_CAVES -> additionalBiomes.get(17);
            case UNDERWATER_ISLANDS_CAVES -> additionalBiomes.get(18);
            case MOUNTAINS_CAVES -> additionalBiomes.get(19);
            case BULB_ZONE_CAVES -> additionalBiomes.get(20);
            case GRAND_REEF_CAVES -> additionalBiomes.get(21);
            case DUNES_CAVES -> additionalBiomes.get(22);
            case BLOOD_KELP_CAVES -> additionalBiomes.get(23);
            case LAVA_LAKES -> additionalBiomes.get(24);
        };
    }
}