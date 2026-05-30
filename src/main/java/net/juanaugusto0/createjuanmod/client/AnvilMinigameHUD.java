package net.juanaugusto0.createjuanmod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.juanaugusto0.createjuanmod.CreateJuanMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CreateJuanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class AnvilMinigameHUD {
    
    public static boolean isMinigameActive = false;
    public static long minigameStartTime = 0;
    
    public static int currentTargetXOffset = 48; 

    public static final int BAR_WIDTH = 120;
    public static final int BAR_HEIGHT = 10;
    public static final int TARGET_WIDTH = 24;
    public static final int CURSOR_WIDTH = 4;
    public static final float CURSOR_SPEED = 1.8f;

    @SubscribeEvent
    public static void onRenderGuiPost(RenderGuiEvent.Post event) {
        if (!isMinigameActive) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        GuiGraphics guiGraphics = event.getGuiGraphics();
        int screenWidth = event.getWindow().getGuiScaledWidth();
        int screenHeight = event.getWindow().getGuiScaledHeight();

        int x = (screenWidth - BAR_WIDTH) / 2;
        int y = screenHeight / 2 + 40; 

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        guiGraphics.fill(x, y, x + BAR_WIDTH, y + BAR_HEIGHT, 0xFF555555);
        

        int targetX = x + currentTargetXOffset;
        guiGraphics.fill(targetX, y, targetX + TARGET_WIDTH, y + BAR_HEIGHT, 0xFF00FF00);

        float timeElapsed = (System.currentTimeMillis() - minigameStartTime) / 1000f; 
        float cycle = (timeElapsed * CURSOR_SPEED) % 2.0f;
        float position = Math.abs(cycle - 1.0f);

        int cursorX = x + (int) (position * (BAR_WIDTH - CURSOR_WIDTH));

        guiGraphics.fill(cursorX, y - 2, cursorX + CURSOR_WIDTH, y + BAR_HEIGHT + 2, 0xFFFF0000);

        RenderSystem.disableBlend();
    }
}