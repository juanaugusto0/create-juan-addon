package net.juanaugusto0.createjuanmod.register;

import net.juanaugusto0.createjuanmod.CreateJuanMod;
import net.juanaugusto0.createjuanmod.content.SteelPressBlock;
import net.juanaugusto0.createjuanmod.content.SteelPressBlockEntity;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import com.tterrag.registrate.util.entry.BlockEntry;

public class ModBlocks {
    public static final BlockEntry<SteelPressBlock> STEEL_PRESS = CreateJuanMod.getRegistrate()
            .block("steel_press", SteelPressBlock::new)
            .defaultLang()
            .properties(p -> p.strength(2.0f))
            .simpleItem()
            .register();

    public static final BlockEntityEntry<SteelPressBlockEntity> STEEL_PRESS_BE = CreateJuanMod.getRegistrate()
            .blockEntity("steel_press", SteelPressBlockEntity::new)
            .validBlocks(STEEL_PRESS)
            .register();

    public static void register() {
        // força o carregamento estático
        STEEL_PRESS.getClass();
        STEEL_PRESS_BE.getClass();
    }
}