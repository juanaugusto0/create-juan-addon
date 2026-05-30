package net.juanaugusto0.createjuanmod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.juanaugusto0.createjuanmod.AnvilInventoryHandler;
import net.juanaugusto0.createjuanmod.AnvilManager;
import net.juanaugusto0.createjuanmod.CreateJuanMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Map;

@Mod.EventBusSubscriber(modid = CreateJuanMod.MOD_ID, value = Dist.CLIENT)
public class VanillaAnvilRenderer {

    @SubscribeEvent
    public static void onRenderWorld(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_ENTITIES) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;

        PoseStack ms = event.getPoseStack();
        MultiBufferSource.BufferSource buffer = mc.renderBuffers().bufferSource();
        Vec3 cameraPos = mc.gameRenderer.getMainCamera().getPosition();

        for (Map.Entry<BlockPos, AnvilInventoryHandler> entry : AnvilManager.getAllInventories().entrySet()) {
            BlockPos pos = entry.getKey();
            AnvilInventoryHandler inventory = entry.getValue();

            if (pos.distToCenterSqr(cameraPos) > 64 * 64) continue;

            ms.pushPose();
            ms.translate(pos.getX() - cameraPos.x, pos.getY() - cameraPos.y, pos.getZ() - cameraPos.z);

            for (int i = 0; i < inventory.getSlots(); i++) {
                ItemStack stack = inventory.getStackInSlot(i);
                if (stack.isEmpty()) continue;

                ms.pushPose();
                float xOffset = (i == 0 || i == 2) ? 0.25f : 0.75f;
                float zOffset = (i == 0 || i == 1) ? 0.25f : 0.75f;
                ms.translate(xOffset, 1.015f, zOffset);
                ms.mulPose(Axis.XP.rotationDegrees(90f));
                ms.scale(0.5f, 0.5f, 0.5f);

                mc.getItemRenderer().renderStatic(stack, ItemDisplayContext.FIXED, 
                        15728880, net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY, 
                        ms, buffer, mc.level, 0);

                ms.popPose();
            }
            ms.popPose();
        }
        
        buffer.endBatch();
    }
}