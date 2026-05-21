package net.juanaugusto0.createjuanmod;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CreateJuanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModClientEvents {
    
    @SubscribeEvent
    public static void onModelRegister(ModelEvent.RegisterAdditional event) {
        // CORRIGIDO: Agora estamos de fato dizendo ao evento para registrar o modelo!
        event.register(ModPartials.STEEL_PRESS_HEAD.modelLocation());
    }
}