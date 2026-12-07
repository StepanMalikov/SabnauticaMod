package dev.sabnauticamod.registry;
import dev.sabnauticamod.SubnauticaMod;
import dev.sabnauticamod.fauna.AquaticFaunaEntity;
import dev.sabnauticamod.fauna.FaunaSpecies;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.EnumMap;
import java.util.Map;
public final class ModEntities{
    private static final DeferredRegister<EntityType<?>> TYPES=DeferredRegister.create(Registries.ENTITY_TYPE,SubnauticaMod.MOD_ID);
    private static final Map<FaunaSpecies,DeferredHolder<EntityType<?>,EntityType<AquaticFaunaEntity>>> TYPES_BY_SPECIES=new EnumMap<>(FaunaSpecies.class);
    static{for(FaunaSpecies s:FaunaSpecies.values()){var holder=TYPES.register(s.id(),key->EntityType.Builder.<AquaticFaunaEntity>of((type,level)->new AquaticFaunaEntity(type,level,s),MobCategory.WATER_CREATURE).sized(s.width(),s.height()).clientTrackingRange(s.width()>5?16:10).updateInterval(2).build(ResourceKey.create(Registries.ENTITY_TYPE,key)));TYPES_BY_SPECIES.put(s,holder);}}
    private ModEntities(){}
    public static void register(IEventBus bus){TYPES.register(bus);bus.addListener(ModEntities::attributes);bus.addListener(ModEntities::spawnPlacements);}
    public static DeferredHolder<EntityType<?>,EntityType<AquaticFaunaEntity>> get(FaunaSpecies s){return TYPES_BY_SPECIES.get(s);}
    private static void attributes(EntityAttributeCreationEvent event){for(FaunaSpecies s:FaunaSpecies.values())event.put(get(s).get(),AquaticFaunaEntity.createAttributes(s).build());}
    private static void spawnPlacements(RegisterSpawnPlacementsEvent event){for(FaunaSpecies s:FaunaSpecies.values())event.register(get(s).get(),SpawnPlacementTypes.IN_WATER,Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,WaterAnimal::checkSurfaceWaterAnimalSpawnRules,RegisterSpawnPlacementsEvent.Operation.REPLACE);}
}
