package net.juanaugusto0.createjuanmod.network;

import net.juanaugusto0.createjuanmod.AnvilInventoryHandler;
import net.juanaugusto0.createjuanmod.AnvilManager;
import net.juanaugusto0.createjuanmod.AnvilInteractionLogic;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.network.NetworkEvent;
import java.util.function.Supplier;

public class ServerboundHitAttemptPacket {
    private final boolean success;

    public ServerboundHitAttemptPacket(boolean success) {
        this.success = success;
    }

    public ServerboundHitAttemptPacket(FriendlyByteBuf buf) {
        this.success = buf.readBoolean();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeBoolean(this.success);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null) return;

            AnvilInteractionLogic.PLAYERS_IN_MINIGAME.remove(player.getUUID());

            BlockPos targetPos = player.blockPosition();
            
            HitResult hit = player.pick(5.0D, 0.0F, false);
            if (hit.getType() == HitResult.Type.BLOCK) {
                BlockPos hitPos = ((BlockHitResult) hit).getBlockPos();
                BlockState state = player.level().getBlockState(hitPos);
                if (state.is(Blocks.ANVIL) || state.is(Blocks.CHIPPED_ANVIL) || state.is(Blocks.DAMAGED_ANVIL)) {
                    targetPos = hitPos;
                }
            }

            AnvilInventoryHandler inventory = AnvilManager.getInventory(targetPos);
            ServerLevel serverLevel = (ServerLevel) player.level();

            ItemStack mainHandItem = player.getMainHandItem();
            if (mainHandItem.getTags().anyMatch(tag -> tag.location().toString().equals("forge:tools/hammers"))) {
                int damageToApply = this.success ? 1 : 2; 
                mainHandItem.hurtAndBreak(damageToApply, player, (p) -> p.broadcastBreakEvent(InteractionHand.MAIN_HAND));
            }

            if (this.success) {
                player.level().playSound(null, targetPos, SoundEvents.ANVIL_USE, SoundSource.BLOCKS, 0.6f, 1.5f);
                
                serverLevel.sendParticles(ParticleTypes.LAVA, 
                    targetPos.getX() + 0.5, targetPos.getY() + 1.05, targetPos.getZ() + 0.5, 
                    5, 0.2, 0.1, 0.2, 0.02);
                serverLevel.sendParticles(ParticleTypes.CRIT, 
                    targetPos.getX() + 0.5, targetPos.getY() + 1.05, targetPos.getZ() + 0.5, 
                    10, 0.25, 0.1, 0.25, 0.05);

                player.displayClientMessage(Component.literal("§aSuccess!"), true);
                
                net.juanaugusto0.createjuanmod.kubejs.CreateJuanModKubeJSPlugin.postAnvilForgeEvent(player, targetPos, serverLevel, inventory);

            } else {
                player.level().playSound(null, targetPos, SoundEvents.ANVIL_LAND, SoundSource.BLOCKS, 0.5f, 0.6f);
                
                serverLevel.sendParticles(ParticleTypes.LARGE_SMOKE, 
                    targetPos.getX() + 0.5, targetPos.getY() + 1.05, targetPos.getZ() + 0.5, 
                    5, 0.2, 0.1, 0.2, 0.02);

                player.displayClientMessage(Component.literal("§cFailure!"), true);
            }
        });
        context.setPacketHandled(true);
        return true;
    }
}