package net.juanaugusto0.createjuanmod.content;

import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;
import com.simibubi.create.content.kinetics.press.PressingBehaviour;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.juanaugusto0.createjuanmod.ModPartials;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class SteelPressRenderer extends KineticBlockEntityRenderer<SteelPressBlockEntity> {

    public SteelPressRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public boolean shouldRenderOffScreen(SteelPressBlockEntity be) {
        return true; 
    }

    @Override
    protected void renderSafe(SteelPressBlockEntity be, float partialTicks, PoseStack ms, MultiBufferSource buffer, int light, int overlay) {

        BlockState blockState = be.getBlockState();

        // 1. RENDERIZAR O EIXO (SHAFT) MANUALMENTE
        // Pegamos o modelo do eixo padrão do Create
        BlockState shaftState = shaft(getRotationAxisOf(be));
        SuperByteBuffer shaftRender = CachedBuffers.block(shaftState);
        
        // CORREÇÃO: Usamos o método nativo do Create que rotaciona o eixo automaticamente
        // baseado na força cinética recebida e aplica a iluminação correta
        standardKineticRotationTransform(shaftRender, be, light)
                   .renderInto(ms, buffer.getBuffer(RenderType.solid()));

        // 2. RENDERIZAR A CABEÇA DA PRENSA ANIMADA
        PressingBehaviour pressingBehaviour = be.getPressingBehaviour();
        float renderedHeadOffset = pressingBehaviour.getRenderedHeadOffset(partialTicks) * pressingBehaviour.mode.headOffset;

        SuperByteBuffer headRender = CachedBuffers.partialFacing(
            ModPartials.STEEL_PRESS_HEAD,
            blockState,
            blockState.getValue(BlockStateProperties.HORIZONTAL_FACING)
        );
        
        headRender.translate(0, -renderedHeadOffset, 0)
                  .light(light)
                  .renderInto(ms, buffer.getBuffer(RenderType.solid()));
    }

    @Override
    protected BlockState getRenderedBlockState(SteelPressBlockEntity be) {
        return shaft(getRotationAxisOf(be)); 
    }
}