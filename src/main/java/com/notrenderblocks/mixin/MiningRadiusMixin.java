package com.notrenderblocks.mixin;

import com.notrenderblocks.CullingEngine;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public abstract class MiningRadiusMixin {
    @Inject(method = "destroyBlock", at = @At("RETURN"))
    private void notrenderblocks$growRadiusWhenMining(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ()) {
            CullingEngine.onBlockMined();
        }
    }
}
