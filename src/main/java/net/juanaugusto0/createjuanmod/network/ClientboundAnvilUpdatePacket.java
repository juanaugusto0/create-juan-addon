package net.juanaugusto0.createjuanmod.network;

import net.juanaugusto0.createjuanmod.AnvilInventoryHandler;
import net.juanaugusto0.createjuanmod.AnvilManager;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class ClientboundAnvilUpdatePacket {
    private final BlockPos pos;
    private final List<ItemStack> items;

    public ClientboundAnvilUpdatePacket(BlockPos pos, List<ItemStack> items) {
        this.pos = pos;
        this.items = items;
    }

    public ClientboundAnvilUpdatePacket(FriendlyByteBuf buf) {
        this.pos = buf.readBlockPos();
        this.items = new ArrayList<>();
        for (int i = 0; i < 4; i++) { // Lê exatamente 4 slots
            this.items.add(buf.readItem());
        }
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeBlockPos(this.pos);
        for (int i = 0; i < 4; i++) {
            buf.writeItem(i < items.size() ? items.get(i) : ItemStack.EMPTY);
        }
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            
            AnvilInventoryHandler inventory = AnvilManager.getInventory(this.pos);
            
            for (int i = 0; i < 4; i++) {
                inventory.extractItem(i, 64, false); // Limpa o slot
                ItemStack incomingItem = this.items.get(i);
                if (!incomingItem.isEmpty()) {
                    inventory.insertItem(i, incomingItem, false); // Coloca o item sincronizado
                }
            }
            
        });
        context.setPacketHandled(true);
        return true;
    }
}