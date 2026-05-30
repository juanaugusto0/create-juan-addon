package net.juanaugusto0.createjuanmod.kubejs;

import dev.latvian.mods.kubejs.player.PlayerEventJS;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.juanaugusto0.createjuanmod.AnvilInventoryHandler;

import java.util.ArrayList;
import java.util.List;

public class AnvilForgeEventJS extends PlayerEventJS {
    private final Player player;
    private final BlockPos pos;
    private final Level level;
    private final AnvilInventoryHandler inventory;
    private final boolean checkOnly;
    private boolean recipeRecognized = false; 
    private boolean wasCrafted = false;

    public AnvilForgeEventJS(Player player, BlockPos pos, Level level, AnvilInventoryHandler inventory) {
        this(player, pos, level, inventory, false);
    }

    public AnvilForgeEventJS(Player player, BlockPos pos, Level level, AnvilInventoryHandler inventory, boolean checkOnly) {
        this.player = player;
        this.pos = pos;
        this.level = level;
        this.inventory = inventory;
        this.checkOnly = checkOnly;
    }

    @Override
    public Player getEntity() { return player; }
    public BlockPos getPos() { return pos; }
    
    public List<ItemStack> getItems() {
        List<ItemStack> items = new ArrayList<>();
        for (int i = 0; i < inventory.getSlots(); i++) {
            if (!inventory.getStackInSlot(i).isEmpty()) {
                items.add(inventory.getStackInSlot(i));
            }
        }
        return items;
    }

    public boolean isCheck() { return checkOnly; }
    public void accept() { this.recipeRecognized = true; }
    public boolean isRecipeRecognized() { return recipeRecognized; }

    public void clearAnvil() {
        if (this.checkOnly) return;
        for (int i = 0; i < inventory.getSlots(); i++) {
            inventory.extractItem(i, 64, false);
        }
        this.wasCrafted = true;
    }

    public void spawnResult(ItemStack resultItem) {
        if (this.checkOnly) return; 
        net.minecraft.world.entity.item.ItemEntity entity = new net.minecraft.world.entity.item.ItemEntity(
            level, pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, resultItem
        );
        entity.setDefaultPickUpDelay();
        entity.setDeltaMovement(0, 0.2, 0); 
        level.addFreshEntity(entity);
    }
    
    public boolean wasCrafted() { return this.wasCrafted; }
}