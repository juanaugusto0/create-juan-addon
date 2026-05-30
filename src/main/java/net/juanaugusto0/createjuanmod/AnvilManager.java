package net.juanaugusto0.createjuanmod;

import net.minecraft.core.BlockPos;
import java.util.HashMap;
import java.util.Map;

public class AnvilManager {
    private static final Map<BlockPos, AnvilInventoryHandler> anvils = new HashMap<>();

    public static AnvilInventoryHandler getInventory(BlockPos pos) {
        return anvils.computeIfAbsent(pos, p -> new AnvilInventoryHandler());
    }

    public static Map<BlockPos, AnvilInventoryHandler> getAllInventories() {
        return anvils;
    }

    public static void removeInventory(BlockPos pos) {
        anvils.remove(pos);
    }
}