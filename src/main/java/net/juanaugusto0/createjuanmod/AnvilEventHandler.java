package net.juanaugusto0.createjuanmod;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CreateJuanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AnvilEventHandler {

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != net.minecraft.world.InteractionHand.MAIN_HAND) return;

        BlockState state = event.getLevel().getBlockState(event.getPos());

        if (state.is(Blocks.ANVIL) || state.is(Blocks.CHIPPED_ANVIL) || state.is(Blocks.DAMAGED_ANVIL)) {
            
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS);

            if (!event.getLevel().isClientSide) {
                BlockPos pos = event.getPos();
                AnvilInventoryHandler inventory = AnvilManager.getInventory(pos);
                
                AnvilInteractionLogic.handlePhysicalInteraction(event.getEntity(), event.getHand(), pos, inventory);
            }
        }
    }
}