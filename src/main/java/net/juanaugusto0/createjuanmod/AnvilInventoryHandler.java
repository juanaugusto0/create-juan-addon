package net.juanaugusto0.createjuanmod;

import net.minecraftforge.items.ItemStackHandler;

public class AnvilInventoryHandler extends ItemStackHandler {
    
    public AnvilInventoryHandler() {
        super(4); 
    }

    public int getFirstEmptySlot() {
        for (int i = 0; i < this.getSlots(); i++) {
            if (this.getStackInSlot(i).isEmpty()) {
                return i;
            }
        }
        return -1; 
    }

    public int getLastOccupiedSlot() {
        for (int i = this.getSlots() - 1; i >= 0; i--) {
            if (!this.getStackInSlot(i).isEmpty()) {
                return i;
            }
        }
        return -1;
    }
}