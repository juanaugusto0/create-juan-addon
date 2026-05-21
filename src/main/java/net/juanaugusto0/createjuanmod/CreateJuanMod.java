package net.juanaugusto0.createjuanmod;

import net.juanaugusto0.createjuanmod.register.ModBlocks;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import com.tterrag.registrate.Registrate;

@Mod(CreateJuanMod.MOD_ID)
public class CreateJuanMod {

    public static final String MOD_ID = "create_juan";
    
    // Instanciamos usando a nossa classe auxiliar para ter acesso aos métodos
    private static final ModRegistrate REGISTRATE = new ModRegistrate(MOD_ID);

    public CreateJuanMod(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        
        // Agora isso vai funcionar perfeitamente!
        REGISTRATE.registerEventListeners(modEventBus);
        
        // Inicia nossos registros (vazios por enquanto)
        ModBlocks.register();

        MinecraftForge.EVENT_BUS.register(this);
    }

    public static Registrate getRegistrate() {
        return REGISTRATE;
    }

    // --- CLASSE AUXILIAR ---
    // Ela serve apenas para tornar o registerEventListeners visível (público)
    private static final class ModRegistrate extends Registrate {
        protected ModRegistrate(String modid) {
            super(modid);
        }

        @Override
        public ModRegistrate registerEventListeners(IEventBus bus) {
            return (ModRegistrate) super.registerEventListeners(bus);
        }
    }
}