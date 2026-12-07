package dev.sabnauticamod.fauna;
import dev.sabnauticamod.SubnauticaMod;
import net.minecraft.resources.ResourceLocation;
import java.util.Arrays;
import java.util.List;
/** Registered 4546B creature roster. */
public enum FaunaSpecies {
    SKYRAY("skyray", "Небесный скат", Shape.RAY, 1.3F, 0.55F, 12F, 0F, 0.18D, false, 10, 1, 3, "safe_shallows"),
    PEEPER("peeper", "Пипер", Shape.FISH, 0.48F, 0.32F, 8F, 0F, 0.22D, false, 16, 2, 5, "safe_shallows", "bulb_zone"),
    BLADDERFISH("bladderfish", "Рыба-пузырь", Shape.FISH, 0.62F, 0.46F, 10F, 0F, 0.16D, false, 10, 1, 3, "safe_shallows"),
    BOOMERANG("boomerang", "Бумеранг", Shape.FISH, 0.74F, 0.28F, 10F, 0F, 0.24D, false, 12, 2, 4, "safe_shallows"),
    GARRYFISH("garryfish", "Гарри-рыба", Shape.FISH, 0.65F, 0.42F, 10F, 0F, 0.18D, false, 9, 1, 3, "safe_shallows", "dunes", "underwater_islands"),
    HOLEFISH("holefish", "Рыба-дырка", Shape.FISH, 0.6F, 0.38F, 8F, 0F, 0.19D, false, 8, 1, 3, "safe_shallows"),
    RABBIT_RAY("rabbit_ray", "Кроличий скат", Shape.RAY, 1.15F, 0.45F, 12F, 0F, 0.2D, false, 8, 1, 3, "safe_shallows"),
    FLOATER("floater", "Плавун", Shape.FLOATING, 0.9F, 0.9F, 16F, 0F, 0.11D, false, 6, 1, 2, "safe_shallows", "grassy_plateaus"),
    CRASHFISH("crashfish", "Рыба-бомба", Shape.FISH, 0.72F, 0.62F, 16F, 5F, 0.26D, true, 5, 1, 2, "safe_shallows", "crash_zone", "kelp_forest_caves", "safe_shallows_caves"),
    GASOPOD("gasopod", "Газопод", Shape.FISH, 1.2F, 1.05F, 32F, 2F, 0.1D, false, 4, 1, 2, "safe_shallows", "dunes"),
    STALKER("stalker", "Сталкер", Shape.SHARK, 1.7F, 1.15F, 42F, 6F, 0.2D, true, 5, 1, 2, "safe_shallows", "kelp_forest"),
    SAND_SHARK("sand_shark", "Песчаная акула", Shape.SHARK, 2.4F, 1.25F, 55F, 8F, 0.18D, true, 5, 1, 2, "grassy_plateaus", "dunes"),
    REAPER_LEVIATHAN("reaper_leviathan", "Абиссальный охотник", Shape.LEVIATHAN, 8.5F, 5.5F, 300F, 30F, 0.13D, true, 1, 1, 1, "crash_zone", "dunes", "mountains"),
    CAVE_CRAWLER("cave_crawler", "Пещерный ползун", Shape.CRAWLER, 0.75F, 0.48F, 18F, 4F, 0.2D, true, 5, 1, 3, "crash_zone", "underwater_islands"),
    BLEEDER("bleeder", "Кровосос", Shape.CRAWLER, 0.42F, 0.22F, 8F, 2F, 0.27D, true, 5, 1, 3, "crash_zone", "kelp_forest"),
    HOVERFISH("hoverfish", "Парящая рыба", Shape.FISH, 0.62F, 0.5F, 10F, 0F, 0.2D, false, 10, 1, 3, "kelp_forest"),
    EYEYE("eyeye", "Глазастик", Shape.FISH, 0.38F, 0.3F, 8F, 0F, 0.22D, false, 10, 2, 4, "kelp_forest", "sea_treaders_path"),
    HOOPFISH("hoopfish", "Рыба-обруч", Shape.FISH, 0.7F, 0.32F, 10F, 0F, 0.2D, false, 9, 1, 3, "kelp_forest", "mountains"),
    MESMER("mesmer", "Месмер", Shape.FISH, 0.95F, 0.62F, 28F, 5F, 0.16D, true, 3, 1, 2, "kelp_forest_caves", "mushroom_forest", "jellyshroom_caves", "bulb_zone", "grand_reef", "lost_river"),
    BITER("biter", "Кусака", Shape.FISH, 0.52F, 0.32F, 12F, 3F, 0.24D, true, 7, 1, 3, "grassy_plateaus", "mountains"),
    SPADEFISH("spadefish", "Рыба-лопата", Shape.FISH, 0.86F, 0.48F, 12F, 0F, 0.18D, false, 8, 1, 3, "grassy_plateaus", "dunes"),
    REGINALD("reginald", "Реджинальд", Shape.FISH, 0.75F, 0.48F, 12F, 0F, 0.2D, false, 8, 1, 3, "grassy_plateaus", "mountains"),
    REEFBACK_LEVIATHAN("reefback_leviathan", "Левиафан-рифбек", Shape.LEVIATHAN, 9.0F, 6.0F, 260F, 0F, 0.055D, false, 2, 1, 2, "grassy_plateaus", "dunes", "bulb_zone"),
    ROCKGRUB("rockgrub", "Каменная личинка", Shape.LARVA, 0.28F, 0.2F, 4F, 0F, 0.12D, false, 7, 1, 3, "grassy_plateaus_caves", "dunes", "mountains", "bulb_zone"),
    WARPER("warper", "Варпер", Shape.CRAWLER, 1.2F, 2.2F, 70F, 12F, 0.18D, true, 2, 1, 1, "dunes", "bulb_zone", "grand_reef", "northern_blood_kelp", "blood_kelp_trench"),
    SHUTTLEBUG("shuttlebug", "Челночный жук", Shape.FISH, 0.42F, 0.3F, 8F, 0F, 0.2D, false, 8, 1, 3, "dunes", "mountains"),
    BONESHARK("boneshark", "Костяная акула", Shape.SHARK, 2.2F, 1.35F, 60F, 8F, 0.22D, true, 5, 1, 2, "mushroom_forest", "bulb_zone", "underwater_islands", "grand_reef"),
    JELLYRAY("jellyray", "Медузоскат", Shape.JELLY, 1.65F, 1.2F, 28F, 0F, 0.12D, false, 6, 1, 2, "mushroom_forest", "grand_reef"),
    CRABSNAKE("crabsnake", "Крабозмей", Shape.SERPENT, 3.0F, 1.3F, 90F, 12F, 0.17D, true, 2, 1, 1, "jellyshroom_caves"),
    OCULUS("oculus", "Окулус", Shape.FISH, 0.78F, 0.5F, 12F, 0F, 0.22D, false, 10, 2, 4, "jellyshroom_caves"),
    AMPEEL("ampeel", "Электроугорь", Shape.SERPENT, 3.0F, 1.05F, 110F, 45F, 0.17D, true, 3, 1, 2, "bulb_zone", "northern_blood_kelp", "blood_kelp_trench"),
    ANCIENT_FLOATER("ancient_floater", "Древний плавун", Shape.FLOATING, 5.5F, 4.2F, 180F, 0F, 0.035D, false, 0, 1, 1, "underwater_islands", "northern_blood_kelp"),
    REEFBACK_JUVENILE("reefback_juvenile", "Молодой левиафан-рифбек", Shape.LEVIATHAN, 5.0F, 3.8F, 130F, 0F, 0.06D, false, 1, 1, 1, "underwater_islands"),
    SEA_TREADER("sea_treader", "Левиафан-морской ходок", Shape.LEVIATHAN, 4.4F, 5.8F, 180F, 0F, 0.075D, false, 2, 1, 2, "sea_treaders_path", "grand_reef"),
    CRABSQUID("crabsquid", "Крабокальмар", Shape.SQUID, 3.4F, 2.8F, 150F, 14F, 0.13D, true, 2, 1, 1, "deep_grand_reef", "northern_blood_kelp", "blood_kelp_trench", "lost_river"),
    GHOST_LEVIATHAN("ghost_leviathan", "Взрослый призрачный левиафан", Shape.LEVIATHAN, 9.5F, 6.2F, 340F, 26F, 0.12D, true, 1, 1, 1, "deep_grand_reef", "northern_blood_kelp", "crater_edge"),
    BLIGHTER("blighter", "Блайтер", Shape.FISH, 0.62F, 0.32F, 16F, 3F, 0.22D, true, 5, 1, 3, "northern_blood_kelp", "blood_kelp_trench"),
    BLOOD_CRAWLER("blood_crawler", "Кровавый ползун", Shape.CRAWLER, 0.8F, 0.48F, 22F, 5F, 0.24D, true, 4, 1, 3, "northern_blood_kelp", "blood_kelp_trench", "blood_kelp_caves", "lost_river"),
    SPINEFISH("spinefish", "Колючая рыба", Shape.FISH, 0.72F, 0.42F, 14F, 2F, 0.2D, false, 7, 1, 3, "northern_blood_kelp", "blood_kelp_trench"),
    GHOSTRAY("ghostray", "Призрачный скат", Shape.RAY, 2.2F, 0.7F, 32F, 0F, 0.16D, false, 7, 1, 2, "lost_river"),
    AMOEBOID("amoeboid", "Амёбоид", Shape.AMOEBOID, 0.82F, 0.62F, 500F, 0F, 0.06D, false, 5, 1, 2, "lost_river"),
    RIVER_PROWLER("river_prowler", "Речной охотник", Shape.SERPENT, 3.4F, 1.35F, 100F, 30F, 0.2D, true, 3, 1, 2, "lost_river"),
    GHOST_LEVIATHAN_JUVENILE("ghost_leviathan_juvenile", "Молодой призрачный левиафан", Shape.LEVIATHAN, 5.8F, 3.7F, 220F, 18F, 0.14D, true, 1, 1, 1, "lost_river"),
    LAVA_LARVA("lava_larva", "Лавовая личинка", Shape.LARVA, 0.42F, 0.25F, 16F, 2F, 0.08D, true, 5, 1, 3, "inactive_lava_zone", "lava_lakes"),
    CRIMSON_RAY("crimson_ray", "Багровый скат", Shape.RAY, 1.3F, 0.5F, 22F, 0F, 0.17D, false, 8, 1, 3, "inactive_lava_zone", "lava_lakes"),
    RED_EYEYE("red_eyeye", "Красный глазастик", Shape.FISH, 0.42F, 0.3F, 10F, 0F, 0.2D, false, 8, 1, 3, "inactive_lava_zone", "lava_lakes"),
    MAGMARANG("magmarang", "Магмаранг", Shape.FISH, 0.72F, 0.3F, 14F, 0F, 0.2D, false, 7, 1, 3, "inactive_lava_zone", "lava_lakes"),
    LAVA_LIZARD("lava_lizard", "Лавовая ящерица", Shape.LIZARD, 2.8F, 1.7F, 150F, 16F, 0.16D, true, 3, 1, 1, "inactive_lava_zone", "lava_lakes"),
    SEA_DRAGON_LEVIATHAN("sea_dragon_leviathan", "Морской дракон", Shape.DRAGON, 10.5F, 7.0F, 500F, 32F, 0.11D, true, 1, 1, 1, "inactive_lava_zone", "lava_lakes"),
    SEA_EMPEROR_LEVIATHAN("sea_emperor_leviathan", "Морской император", Shape.EMPEROR, 10.0F, 7.0F, 600F, 0F, 0.07D, false, 0, 1, 1, "lava_lakes"),
    SEA_EMPEROR_BABY("sea_emperor_baby", "Детёныш морского императора", Shape.EMPEROR, 1.2F, 0.9F, 40F, 0F, 0.12D, false, 0, 1, 1, "lava_lakes"),
    SEA_EMPEROR_JUVENILE("sea_emperor_juvenile", "Молодой морской император", Shape.EMPEROR, 4.0F, 3.0F, 220F, 0F, 0.09D, false, 1, 1, 1, "crag_field", "dunes", "grand_reef", "mountains", "northern_blood_kelp"),
    CUDDLEFISH("cuddlefish", "Кадлфиш", Shape.FISH, 0.82F, 0.66F, 35F, 0F, 0.17D, false, 0, 1, 2, "safe_shallows", "mushroom_forest", "grand_reef", "underwater_islands");
    public enum Shape { FISH,RAY,SHARK,LEVIATHAN,CRAWLER,JELLY,SERPENT,SQUID,FLOATING,DRAGON,EMPEROR,LIZARD,LARVA,AMOEBOID }
    private final String id,russianName; private final Shape shape;
    private final float width,height,maxHealth,damage; private final double movementSpeed; private final boolean aggressive;
    private final int spawnWeight,minGroup,maxGroup; private final List<String> biomes;
    FaunaSpecies(String id,String russianName,Shape shape,float width,float height,float maxHealth,float damage,double speed,
                 boolean aggressive,int spawnWeight,int minGroup,int maxGroup,String...biomes){
        this.id=id;this.russianName=russianName;this.shape=shape;this.width=width;this.height=height;this.maxHealth=maxHealth;
        this.damage=damage;this.movementSpeed=speed;this.aggressive=aggressive;this.spawnWeight=spawnWeight;
        this.minGroup=minGroup;this.maxGroup=maxGroup;this.biomes=List.copyOf(Arrays.asList(biomes));
    }
    public String id(){return id;} public String russianName(){return russianName;} public Shape shape(){return shape;}
    public float width(){return width;} public float height(){return height;} public float maxHealth(){return maxHealth;}
    public float damage(){return damage;} public double movementSpeed(){return movementSpeed;} public boolean aggressive(){return aggressive;}
    public int spawnWeight(){return spawnWeight;} public int minGroup(){return minGroup;} public int maxGroup(){return maxGroup;}
    public List<String> biomes(){return biomes;} public boolean naturallySpawns(){return spawnWeight>0;}
    public float renderScale(){float base=switch(shape){case FISH,LARVA->0.32F;case RAY,JELLY,AMOEBOID->0.62F;case SHARK,CRAWLER,LIZARD->0.48F;case SERPENT,SQUID,FLOATING->0.72F;case LEVIATHAN,DRAGON,EMPEROR->0.9F;};return Math.max(0.75F,Math.min(6.5F,width/base));}
    public ResourceLocation texture(){return ResourceLocation.fromNamespaceAndPath(SubnauticaMod.MOD_ID,"textures/entity/"+id+".png");}
}
