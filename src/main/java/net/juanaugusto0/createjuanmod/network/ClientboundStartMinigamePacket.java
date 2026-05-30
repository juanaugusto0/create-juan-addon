package net.juanaugusto0.createjuanmod.network;

import net.juanaugusto0.createjuanmod.client.AnvilMinigameHUD;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import java.util.function.Supplier;

public class ClientboundStartMinigamePacket {

    public ClientboundStartMinigamePacket() {
    }

    public ClientboundStartMinigamePacket(FriendlyByteBuf buf) {
    }

    public void toBytes(FriendlyByteBuf buf) {
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            AnvilMinigameHUD.isMinigameActive = true;
            AnvilMinigameHUD.minigameStartTime = System.currentTimeMillis();


            int maxOffset = AnvilMinigameHUD.BAR_WIDTH - AnvilMinigameHUD.TARGET_WIDTH;
            
            AnvilMinigameHUD.currentTargetXOffset = (int) (Math.random() * (maxOffset + 1));
        });
        context.setPacketHandled(true);
        return true;
    }
}