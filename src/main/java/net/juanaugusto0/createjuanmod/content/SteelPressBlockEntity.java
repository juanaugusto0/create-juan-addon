package net.juanaugusto0.createjuanmod.content;

import com.simibubi.create.content.kinetics.press.MechanicalPressBlockEntity;


import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SteelPressBlockEntity extends MechanicalPressBlockEntity {
    // Construtor com a assinatura correta para o Registrate
    public SteelPressBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

}