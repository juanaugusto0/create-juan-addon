package net.juanaugusto0.createjuanmod.client;

import net.juanaugusto0.createjuanmod.CreateJuanMod;
import net.juanaugusto0.createjuanmod.network.ModMessages;
import net.juanaugusto0.createjuanmod.network.ServerboundHitAttemptPacket;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.MovementInputUpdateEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CreateJuanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientInputEvents {

    private static boolean wasMinigameActive = false;
    private static float savedYaw = 0.0F;
    private static float savedPitch = 0.0F;

    @SubscribeEvent
    public static void onMovementInput(MovementInputUpdateEvent event) {
        if (AnvilMinigameHUD.isMinigameActive) {
            Minecraft mc = Minecraft.getInstance();
            
            if (!wasMinigameActive && mc.player != null) {
                savedYaw = mc.player.getYRot();
                savedPitch = mc.player.getXRot();
                wasMinigameActive = true;
            }

            net.minecraft.client.player.Input input = event.getInput();
            input.forwardImpulse = 0.0F;
            input.leftImpulse = 0.0F;
            input.up = false;
            input.down = false;
            input.left = false;
            input.right = false;
            input.jumping = false;
            input.shiftKeyDown = false;

            if (mc.player != null) {
                mc.player.setYRot(savedYaw);
                mc.player.setXRot(savedPitch);
                mc.player.yRotO = savedYaw;
                mc.player.xRotO = savedPitch;
            }
        } else {
            wasMinigameActive = false;
        }
    }

    @SubscribeEvent
    public static void onComputeCameraAngles(ViewportEvent.ComputeCameraAngles event) {
        if (AnvilMinigameHUD.isMinigameActive && wasMinigameActive) {
            event.setYaw(savedYaw);
            event.setPitch(savedPitch);
        }
    }

    @SubscribeEvent
    public static void onInteractionTriggered(InputEvent.InteractionKeyMappingTriggered event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;

        if (AnvilMinigameHUD.isMinigameActive) {
            
            event.setCanceled(true);
            event.setSwingHand(false);

            float timeElapsed = (System.currentTimeMillis() - AnvilMinigameHUD.minigameStartTime) / 1000f;
            float cycle = (timeElapsed * AnvilMinigameHUD.CURSOR_SPEED) % 2.0f;
            float position = Math.abs(cycle - 1.0f);

            int cursorX = (int) (position * (AnvilMinigameHUD.BAR_WIDTH - AnvilMinigameHUD.CURSOR_WIDTH));
            
            int targetX = AnvilMinigameHUD.currentTargetXOffset;

            boolean hitSuccess = (cursorX + AnvilMinigameHUD.CURSOR_WIDTH >= targetX) && 
                                 (cursorX <= targetX + AnvilMinigameHUD.TARGET_WIDTH);

            AnvilMinigameHUD.isMinigameActive = false;
            wasMinigameActive = false;

            ModMessages.sendToServer(new ServerboundHitAttemptPacket(hitSuccess));
        }
    }

    @SubscribeEvent
    public static void onScreenOpening(ScreenEvent.Opening event) {
        if (AnvilMinigameHUD.isMinigameActive) {
            AnvilMinigameHUD.isMinigameActive = false;
            wasMinigameActive = false;
            ModMessages.sendToServer(new ServerboundHitAttemptPacket(false));
        }
    }
}