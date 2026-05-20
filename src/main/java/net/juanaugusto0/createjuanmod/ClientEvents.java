package net.juanaugusto0.createjuanmod;

import net.juanaugusto0.createjuanmod.content.SteelPressRenderer;
import net.juanaugusto0.createjuanmod.register.ModBlocks;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.client.event.ModelEvent;

@Mod.EventBusSubscriber(modid = CreateJuanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            BlockEntityRenderers.register(ModBlocks.STEEL_PRESS_BE.get(), SteelPressRenderer::new);
        });
    }

    @SubscribeEvent
    public static void onModelRegister(ModelEvent.RegisterAdditional event) {
        // Força o carregamento dos partial models
        ModPartials.STEEL_PRESS_HEAD.modelLocation();
        ModPartials.STEEL_PRESS_POLE.modelLocation();
    }

}