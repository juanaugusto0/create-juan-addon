package net.juanaugusto0.createjuanmod;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.List;
import java.util.ArrayList;

import net.juanaugusto0.createjuanmod.network.ClientboundStartMinigamePacket;
import net.juanaugusto0.createjuanmod.network.ClientboundAnvilUpdatePacket;
import net.juanaugusto0.createjuanmod.network.ModMessages;

public class AnvilInteractionLogic {

    public static final Set<UUID> PLAYERS_IN_MINIGAME = new HashSet<>();

    public static void handlePhysicalInteraction(Player player, InteractionHand hand, BlockPos pos,
            AnvilInventoryHandler inventory) {
        ItemStack itemInHand = player.getItemInHand(hand);

        boolean isHammer = itemInHand.getTags()
                .anyMatch(tag -> tag.location().toString().equals("forge:tools/hammers"));

        if (itemInHand.isEmpty() || player.isShiftKeyDown()) {

            if (!player.level().isClientSide()) {
                int lastOccupied = inventory.getLastOccupiedSlot();
                if (lastOccupied != -1) {
                    ItemStack extracted = inventory.extractItem(lastOccupied, 1, false);

                    if (itemInHand.isEmpty()) {
                        player.setItemInHand(hand, extracted);
                    } else {
                        if (!player.getInventory().add(extracted)) {
                            player.drop(extracted, false);
                        }
                    }

                    syncInventoryToClients((ServerLevel) player.level(), player, inventory);
                }
            }

        } else if (isHammer) {

            if (inventory.getLastOccupiedSlot() == -1) {
                if (!player.level().isClientSide()) {
                    player.displayClientMessage(
                            net.minecraft.network.chat.Component.literal("§cThere's no ingredients on the anvil"),
                            true);
                }
            } else {

                if (!net.juanaugusto0.createjuanmod.kubejs.CreateJuanModKubeJSPlugin.checkRecipeValid(player, pos,
                        player.level(), inventory)) {
                    if (!player.level().isClientSide()) {
                        player.displayClientMessage(net.minecraft.network.chat.Component.literal("§cInvalid recipe"),
                                true);
                    }
                    return;
                }

                triggerForgingMinigame(player, inventory);
            }

        } else {

            if (!player.level().isClientSide()) {
                int firstEmpty = inventory.getFirstEmptySlot();
                if (firstEmpty != -1) {
                    ItemStack itemToInsert = itemInHand.copy();
                    itemToInsert.setCount(1);

                    inventory.insertItem(firstEmpty, itemToInsert, false);
                    itemInHand.shrink(1);

                    syncInventoryToClients((ServerLevel) player.level(), player, inventory);
                }
            }
        }
    }

    private static void syncInventoryToClients(ServerLevel level, Player player, AnvilInventoryHandler inventory) {
        BlockPos targetPos = player.blockPosition();

        HitResult hit = player.pick(5.0D, 0.0F, false);
        if (hit.getType() == HitResult.Type.BLOCK) {
            BlockPos hitPos = ((BlockHitResult) hit).getBlockPos();
            BlockState state = level.getBlockState(hitPos);
            if (state.is(Blocks.ANVIL) || state.is(Blocks.CHIPPED_ANVIL) || state.is(Blocks.DAMAGED_ANVIL)) {
                targetPos = hitPos;
            }
        }

        List<ItemStack> currentItems = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            currentItems.add(inventory.getStackInSlot(i).copy());
        }

        ModMessages.sendToClientsTrackingBlock(new ClientboundAnvilUpdatePacket(targetPos, currentItems), level,
                targetPos);
    }

    private static void triggerForgingMinigame(Player player, AnvilInventoryHandler inventory) {
        if (player instanceof ServerPlayer serverPlayer) {
            if (PLAYERS_IN_MINIGAME.contains(player.getUUID()))
                return;
            PLAYERS_IN_MINIGAME.add(player.getUUID());
            ModMessages.sendToPlayer(new ClientboundStartMinigamePacket(), serverPlayer);
        }
    }
}