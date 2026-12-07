package dev.sabnauticamod.item;

import dev.sabnauticamod.registry.ModEntities;
import dev.sabnauticamod.vehicle.SeamothEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Deploys a portable, one-seat Seamoth and boards its pilot automatically. */
public final class SeamothItem extends Item {
    public SeamothItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide && !player.isPassenger()) {
            Vec3 look = player.getLookAngle();
            Vec3 spawn = player.position().add(look.scale(2.8D)).add(0.0D, 0.15D, 0.0D);
            SeamothEntity seamoth = ModEntities.seamothType().create(level);

            if (seamoth != null) {
                seamoth.moveTo(spawn.x, spawn.y, spawn.z, player.getYRot(), player.getXRot());
                if (level.addFreshEntity(seamoth)) {
                    player.startRiding(seamoth, true);
                    if (!player.getAbilities().instabuild) {
                        stack.shrink(1);
                    }
                }
            }
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
