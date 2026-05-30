package net.juanaugusto0.createjuanmod;

import net.juanaugusto0.createjuanmod.register.ModBlocks;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import javax.annotation.Nonnull;

import com.tterrag.registrate.Registrate;

@Mod(CreateJuanMod.MOD_ID)
public class CreateJuanMod {

    public static final String MOD_ID = "create_juan";

    private static final ModRegistrate REGISTRATE = new ModRegistrate(MOD_ID);

    public CreateJuanMod(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        REGISTRATE.registerEventListeners(modEventBus);

        ModBlocks.register();

        net.juanaugusto0.createjuanmod.network.ModMessages.register();

        MinecraftForge.EVENT_BUS.register(this);
    }

    public static Registrate getRegistrate() {
        return REGISTRATE;
    }

    private static final class ModRegistrate extends Registrate {
        protected ModRegistrate(String modid) {
            super(modid);
        }

        @Override
        public ModRegistrate registerEventListeners(@Nonnull IEventBus bus) {
            return (ModRegistrate) super.registerEventListeners(bus);
        }
    }
}