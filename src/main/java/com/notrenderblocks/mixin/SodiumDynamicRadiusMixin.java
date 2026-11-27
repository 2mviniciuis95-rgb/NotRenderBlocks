package com.notrenderblocks.mixin;

import com.notrenderblocks.CullingEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.render.chunk.RenderSectionManager", remap = false)
public abstract class SodiumDynamicRadiusMixin {
    @Inject(method = "getSearchDistance", at = @At("RETURN"), cancellable = true, remap = false, require = 0)
    private void notrenderblocks$limitSodiumSearchDistance(CallbackInfoReturnable<Float> cir) {
        if (com.notrenderblocks.NotRenderBlocksConfig.get().enabled) {
            cir.setReturnValue(Math.min(cir.getReturnValueF(), CullingEngine.getCurrentRadius()));
        }
    }
}
