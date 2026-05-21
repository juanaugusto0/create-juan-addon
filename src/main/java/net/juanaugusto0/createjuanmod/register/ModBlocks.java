package net.juanaugusto0.createjuanmod.register;

import net.juanaugusto0.createjuanmod.CreateJuanMod;
import net.juanaugusto0.createjuanmod.content.SteelPressBlock;
import net.juanaugusto0.createjuanmod.content.SteelPressBlockEntity;
import net.juanaugusto0.createjuanmod.content.SteelPressRenderer;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.world.level.block.Blocks;

public class ModBlocks {
    
    // Registra o bloco principal
    public static final BlockEntry<SteelPressBlock> STEEL_PRESS = CreateJuanMod.getRegistrate()
            .block("steel_press", SteelPressBlock::new)
            .initialProperties(() -> Blocks.IRON_BLOCK) // Herda sons e durabilidade do ferro
            .properties(p -> p.noOcclusion()) // Importante para não deixar blocos ao redor invisíveis
            .item() // Informa ao jogo para gerar um item (e ele vai achar nosso item.json!)
            .build()
            .register();

    // Registra a Entidade e liga o Renderizador nela automaticamente!
    public static final BlockEntityEntry<SteelPressBlockEntity> STEEL_PRESS_BE = CreateJuanMod.getRegistrate()
            .blockEntity("steel_press", SteelPressBlockEntity::new)
            .validBlocks(STEEL_PRESS)
            .renderer(() -> SteelPressRenderer::new) // Essa linha resolve todos os seus crashs antigos
            .register();

    public static void register() {
        // Carrega as classes no Forge
        STEEL_PRESS.getClass();
        STEEL_PRESS_BE.getClass();
    }
}