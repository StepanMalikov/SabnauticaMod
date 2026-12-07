package dev.sabnauticamod.scan;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;

/**
 * Persistent per-player discovery ledger stored in NeoForge entity persistent NBT.
 *
 * <p>Keys include both the scan category and registry ID so a block and an
 * entity can never collide even if their textual identifiers match.</p>
 */
public final class ScanLedger {
    private static final String DATA_KEY = "sabnauticamod_scans";

    private ScanLedger() {
    }

    /**
     * Records a discovery. Returns true only the first time this target is seen.
     */
    public static boolean record(CompoundTag playerData, String category, ResourceLocation targetId) {
        String key = category + ":" + targetId;
        CompoundTag scans = playerData.getCompound(DATA_KEY);

        if (scans.getBoolean(key)) {
            return false;
        }

        scans.putBoolean(key, true);
        playerData.put(DATA_KEY, scans);
        return true;
    }

    public static boolean contains(CompoundTag playerData, String category, ResourceLocation targetId) {
        String key = category + ":" + targetId;
        return playerData.getCompound(DATA_KEY).getBoolean(key);
    }

    public static int count(CompoundTag playerData) {
        return playerData.getCompound(DATA_KEY).getAllKeys().size();
    }
}
