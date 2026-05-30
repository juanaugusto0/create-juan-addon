package net.juanaugusto0.createjuanmod;

import net.minecraft.core.BlockPos;
import net.minecraft.world.Containers;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CreateJuanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AnvilBreakLogic {

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        Level level = (Level) event.getLevel();
        if (level.isClientSide())
            return;

        BlockPos pos = event.getPos();
        BlockState state = event.getState();

        if (state.is(Blocks.ANVIL) || state.is(Blocks.CHIPPED_ANVIL) || state.is(Blocks.DAMAGED_ANVIL)) {

            AnvilInventoryHandler inventory = AnvilManager.getInventory(pos);

            if (inventory.getLastOccupiedSlot() != -1) {
                for (int i = 0; i < 4; i++) {
                    net.minecraft.world.item.ItemStack stack = inventory.getStackInSlot(i);
                    if (!stack.isEmpty()) {
                        // O método do Minecraft para dropar itens de forma orgânica
                        Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(), stack);
                    }
                }
            }

            AnvilManager.removeInventory(pos);
        }
    }
}