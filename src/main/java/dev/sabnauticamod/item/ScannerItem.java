package dev.sabnauticamod.item;

import dev.sabnauticamod.scan.ScanLedger;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Server-authoritative scanner. Right-click a block or living creature to
 * add its registry ID to the player's persistent discovery ledger.
 */
public final class ScannerItem extends Item {
    public ScannerItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult interactLivingEntity(
            ItemStack stack,
            Player player,
            LivingEntity target,
            InteractionHand usedHand
    ) {
        if (player.level().isClientSide) {
            return InteractionResult.SUCCESS;
        }

        ResourceLocation targetId = BuiltInRegistries.ENTITY_TYPE.getKey(target.getType());
        recordDiscovery(player, "entity", targetId, target.getType().getDescription());
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null) {
            return InteractionResult.PASS;
        }

        Level level = context.getLevel();
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }

        BlockState state = level.getBlockState(context.getClickedPos());
        ResourceLocation targetId = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        recordDiscovery(player, "block", targetId, state.getBlock().getName());
        return InteractionResult.SUCCESS;
    }

    private static void recordDiscovery(
            Player player,
            String category,
            ResourceLocation targetId,
            Component displayName
    ) {
        boolean isNew = ScanLedger.record(player.getPersistentData(), category, targetId);
        int discoveredCount = ScanLedger.count(player.getPersistentData());

        Component message = Component.translatable(
                isNew ? "message.sabnauticamod.scan.new" : "message.sabnauticamod.scan.repeat",
                displayName,
                discoveredCount
        );
        player.displayClientMessage(message, true);
    }
}
