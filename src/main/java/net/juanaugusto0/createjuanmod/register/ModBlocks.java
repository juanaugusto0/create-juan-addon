package net.juanaugusto0.createjuanmod.register;

import net.juanaugusto0.createjuanmod.CreateJuanMod;
import net.juanaugusto0.createjuanmod.content.SteelPressBlock;
import net.juanaugusto0.createjuanmod.content.SteelPressBlockEntity;
import net.juanaugusto0.createjuanmod.content.SteelPressRenderer;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.world.level.block.Blocks;

public class ModBlocks {
    
    public static final BlockEntry<SteelPressBlock> STEEL_PRESS = CreateJuanMod.getRegistrate()
            .block("steel_press", SteelPressBlock::new)
            .initialProperties(() -> Blocks.IRON_BLOCK)
            .properties(p -> p.noOcclusion())
            .item() 
            .build()
            .register();

    public static final BlockEntityEntry<SteelPressBlockEntity> STEEL_PRESS_BE = CreateJuanMod.getRegistrate()
            .blockEntity("steel_press", SteelPressBlockEntity::new)
            .validBlocks(STEEL_PRESS)
            .renderer(() -> SteelPressRenderer::new)
            .register();

    public static void register() {
        STEEL_PRESS.getClass();
        STEEL_PRESS_BE.getClass();
    }
}