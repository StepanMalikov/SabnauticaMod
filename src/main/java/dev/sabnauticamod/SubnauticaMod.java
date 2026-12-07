package dev.sabnauticamod;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

/**
 * Main entry point for the Subnautica Mod.
 *
 * <p>Gameplay systems are registered by their own modules as they are implemented.</p>
 */
@Mod(SubnauticaMod.MOD_ID)
public final class SubnauticaMod {
    public static final String MOD_ID = "sabnauticamod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SubnauticaMod(IEventBus modEventBus) {
        LOGGER.info("Subnautica Mod foundation loaded for Minecraft 1.21.1.");
    }
}
