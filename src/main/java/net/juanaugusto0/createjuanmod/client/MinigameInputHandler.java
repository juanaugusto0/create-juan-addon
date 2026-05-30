package net.juanaugusto0.createjuanmod.client;

import net.juanaugusto0.createjuanmod.CreateJuanMod;
import net.juanaugusto0.createjuanmod.network.ModMessages;
import net.juanaugusto0.createjuanmod.network.ServerboundHitAttemptPacket;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CreateJuanMod.MOD_ID, value = Dist.CLIENT)
public class MinigameInputHandler {

    @SubscribeEvent
    public static void onMouseClick(InputEvent.MouseButton event) {
        if (!AnvilMinigameHUD.isMinigameActive) return;


        if (event.getAction() == 1 && event.getButton() == 0) { 
            
            AnvilMinigameHUD.isMinigameActive = false;

            float timeElapsed = (System.currentTimeMillis() - AnvilMinigameHUD.minigameStartTime) / 1000f;
            float speed = 1.8f; // Tem de ser igual à velocidade da HUD
            float cycle = (timeElapsed * speed) % 2.0f;
            float position = Math.abs(cycle - 1.0f);

            boolean success = (position >= 0.4f && position <= 0.6f);

            ModMessages.sendToServer(new ServerboundHitAttemptPacket(success));
            
            event.setCanceled(true);
        }
    }
}