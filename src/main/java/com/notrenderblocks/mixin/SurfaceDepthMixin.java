package com.notrenderblocks.mixin;

import com.notrenderblocks.NotRenderBlocksConfig;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.BlockQuadOutput;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ModelBlockRenderer.class)
public abstract class SurfaceDepthMixin {
    @Unique private static final ThreadLocal<BlockPos.MutableBlockPos> notrenderblocks$probe = ThreadLocal.withInitial(BlockPos.MutableBlockPos::new);

    @Inject(method = "tesselateBlock", at = @At("HEAD"), cancellable = true)
    private void notrenderblocks$skipBuriedBlock(
        BlockQuadOutput output,
        float x,
        float y,
        float z,
        BlockAndTintGetter level,
        BlockPos pos,
        BlockState state,
        BlockStateModel model,
        long seed,
        CallbackInfo ci
    ) {
        NotRenderBlocksConfig config = NotRenderBlocksConfig.get();
        if (!config.enabled || !state.isSolidRender() || state.hasBlockEntity()) {
            return;
        }

        int depth = config.layerDepth;
        BlockPos.MutableBlockPos probe = notrenderblocks$probe.get();
        for (Direction direction : Direction.values()) {
            for (int distance = 1; distance <= depth; distance++) {
                probe.set(pos.getX() + direction.getStepX() * distance,
                    pos.getY() + direction.getStepY() * distance,
                    pos.getZ() + direction.getStepZ() * distance);
                if (!level.getBlockState(probe).isSolidRender()) {
                    return;
                }
            }
        }

        ci.cancel();
    }
}
