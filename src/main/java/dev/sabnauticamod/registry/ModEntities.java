package dev.sabnauticamod.registry;

import dev.sabnauticamod.SubnauticaMod;
import dev.sabnauticamod.fauna.AquaticFaunaEntity;
import dev.sabnauticamod.fauna.FaunaSpecies;
import dev.sabnauticamod.vehicle.SeamothEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.Map;

/**
 * Entity registry for the Subnautica fauna roster.
 *
 * <p>NeoForge's DeferredRegister is parameterized by EntityType<?> and
 * therefore erases the concrete entity type in its holder. Keep that holder
 * type at the registry boundary, then narrow it once when registering mob
 * attributes and spawn placements. Every registered factory below creates
 * AquaticFaunaEntity, a WaterAnimal/Mob.</p>
 */
public final class ModEntities {
    private static final DeferredRegister<EntityType<?>> TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, SubnauticaMod.MOD_ID);

    private static final Map<FaunaSpecies, DeferredHolder<EntityType<?>, EntityType<?>>> TYPES_BY_SPECIES =
            new EnumMap<>(FaunaSpecies.class);

    public static final DeferredHolder<EntityType<?>, EntityType<?>> SEAMOTH = TYPES.register(
            "seamoth",
            registryId -> EntityType.Builder.<SeamothEntity>of(SeamothEntity::new, MobCategory.MISC)
                    .sized(2.2F, 1.25F)
                    .clientTrackingRange(12)
                    .updateInterval(1)
                    .build(registryId.toString())
    );

    static {
        for (FaunaSpecies species : FaunaSpecies.values()) {
            DeferredHolder<EntityType<?>, EntityType<?>> holder = TYPES.register(
                    species.id(),
                    registryId -> EntityType.Builder.<AquaticFaunaEntity>of(
                                    (type, level) -> new AquaticFaunaEntity(type, level, species),
                                    MobCategory.WATER_CREATURE
                            )
                            .sized(species.width(), species.height())
                            .clientTrackingRange(species.width() > 5.0F ? 16 : 10)
                            .updateInterval(2)
                            .build(registryId.toString())
            );
            TYPES_BY_SPECIES.put(species, holder);
        }
    }

    private ModEntities() {
    }

    public static void register(IEventBus modEventBus) {
        TYPES.register(modEventBus);
        modEventBus.addListener(ModEntities::registerAttributes);
        modEventBus.addListener(ModEntities::registerSpawnPlacements);
    }

    public static DeferredHolder<EntityType<?>, EntityType<?>> get(FaunaSpecies species) {
        DeferredHolder<EntityType<?>, EntityType<?>> holder = TYPES_BY_SPECIES.get(species);
        if (holder == null) {
            throw new IllegalArgumentException("Unregistered fauna species: " + species);
        }
        return holder;
    }

    /**
     * All registered species use AquaticFaunaEntity factories. Restore that
     * concrete type at the API boundary after DeferredRegister erases it.
     */
    @SuppressWarnings("unchecked")
    public static EntityType<AquaticFaunaEntity> entityType(FaunaSpecies species) {
        return (EntityType<AquaticFaunaEntity>) (EntityType<?>) get(species).get();
    }

    @SuppressWarnings("unchecked")
    public static EntityType<SeamothEntity> seamothType() {
        return (EntityType<SeamothEntity>) (EntityType<?>) SEAMOTH.get();
    }

    private static void registerAttributes(EntityAttributeCreationEvent event) {
        for (FaunaSpecies species : FaunaSpecies.values()) {
            event.put(entityType(species), AquaticFaunaEntity.createAttributes(species).build());
        }
    }

    private static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        for (FaunaSpecies species : FaunaSpecies.values()) {
            event.register(
                    entityType(species),
                    SpawnPlacementTypes.IN_WATER,
                    Heightmap.Types.OCEAN_FLOOR,
                    (type, level, reason, pos, random) -> pos.getY() > -188
                            && pos.getY() < 62
                            && level.getFluidState(pos).is(Fluids.WATER)
                            && level.getFluidState(pos.above()).is(Fluids.WATER),
                    RegisterSpawnPlacementsEvent.Operation.REPLACE
            );
        }
    }
}
