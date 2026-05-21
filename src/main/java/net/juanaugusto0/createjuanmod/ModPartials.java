package net.juanaugusto0.createjuanmod;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.minecraft.resources.ResourceLocation;

public class ModPartials {
    // Aponta exatamente para o seu arquivo head.json na subpasta steel_press
    public static final PartialModel STEEL_PRESS_HEAD = 
        PartialModel.of(new ResourceLocation(CreateJuanMod.MOD_ID, "block/steel_press/head"));
}