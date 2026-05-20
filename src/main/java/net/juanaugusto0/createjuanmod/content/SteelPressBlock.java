package net.juanaugusto0.createjuanmod.content;

import com.simibubi.create.content.kinetics.press.MechanicalPressBlock;
import net.juanaugusto0.createjuanmod.register.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SteelPressBlock extends MechanicalPressBlock {

    public SteelPressBlock(Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        // Cria diretamente a sua SteelPressBlockEntity usando o tipo registrado
        return ModBlocks.STEEL_PRESS_BE.get().create(pos, state);
    }

    @Override
    public BlockEntityType<? extends SteelPressBlockEntity> getBlockEntityType() {
        return ModBlocks.STEEL_PRESS_BE.get();
    }
}