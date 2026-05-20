package net.juanaugusto0.createjuanmod;

import net.juanaugusto0.createjuanmod.content.SteelPressRenderer;
import net.juanaugusto0.createjuanmod.register.ModBlocks;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import com.tterrag.registrate.Registrate;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(CreateJuanMod.MOD_ID)
public class CreateJuanMod {

    public static final String MOD_ID = "create_juan";
    private static final ModRegistrate REGISTRATE = new ModRegistrate(MOD_ID);

    private static final class ModRegistrate extends Registrate {
        private ModRegistrate(String modid) {
            super(modid);
        }

        public void registerEventListenersPublic(IEventBus eventBus) {
            registerEventListeners(eventBus);
        }
    }

    public CreateJuanMod(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        REGISTRATE.registerEventListenersPublic(modEventBus); // linha crucial
        ModBlocks.STEEL_PRESS.getClass(); // força o carregamento estático

        modEventBus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
    }

    public static Registrate getRegistrate() {
        return REGISTRATE;
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> {
                // Registra o renderizador para a SteelPressBlockEntity
                BlockEntityRenderers.register(ModBlocks.STEEL_PRESS_BE.get(), SteelPressRenderer::new);
            });
        }

        @SubscribeEvent
        public static void onModelRegister(ModelEvent.RegisterAdditional event) {
            // Força o carregamento dos partial models
            ModPartials.STEEL_PRESS_HEAD.modelLocation();
            // Se você mantiver o STEEL_PRESS_POLE, descomente a linha abaixo
            // ModPartials.STEEL_PRESS_POLE.modelLocation();
        }
    }
}
