package net.juanaugusto0.createjuanmod.kubejs;

import dev.latvian.mods.kubejs.KubeJSPlugin;
import dev.latvian.mods.kubejs.event.EventGroup;
import dev.latvian.mods.kubejs.event.EventHandler;

public class CreateJuanModKubeJSPlugin extends KubeJSPlugin {
    public static final EventGroup GROUP = EventGroup.of("CreateJuan");
    public static final EventHandler ANVIL_FORGED = GROUP.server("anvilForged", () -> AnvilForgeEventJS.class);

    @Override
    public void registerEvents() {
        GROUP.register();
    }
    
    public static boolean checkRecipeValid(net.minecraft.world.entity.player.Player player, net.minecraft.core.BlockPos pos, net.minecraft.world.level.Level level, net.juanaugusto0.createjuanmod.AnvilInventoryHandler inventory) {
        AnvilForgeEventJS event = new AnvilForgeEventJS(player, pos, level, inventory, true); // true = checkOnly
        ANVIL_FORGED.post(event);
        return event.isRecipeRecognized();
    }
    
    public static void postAnvilForgeEvent(net.minecraft.world.entity.player.Player player, net.minecraft.core.BlockPos pos, net.minecraft.world.level.Level level, net.juanaugusto0.createjuanmod.AnvilInventoryHandler inventory) {
        AnvilForgeEventJS event = new AnvilForgeEventJS(player, pos, level, inventory, false); // false = realiza o craft real
        ANVIL_FORGED.post(event);
        
        if(event.wasCrafted()) {
             if (!level.isClientSide() && level instanceof net.minecraft.server.level.ServerLevel serverLevel) {
                 java.util.List<net.minecraft.world.item.ItemStack> currentItems = new java.util.ArrayList<>();
                 for (int i = 0; i < 4; i++) {
                     currentItems.add(inventory.getStackInSlot(i).copy());
                 }
                 net.juanaugusto0.createjuanmod.network.ModMessages.sendToClientsTrackingBlock(
                     new net.juanaugusto0.createjuanmod.network.ClientboundAnvilUpdatePacket(pos, currentItems), 
                     serverLevel, pos
                 );
             }
        }
    }
}