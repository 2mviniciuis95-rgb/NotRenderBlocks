package com.notrenderblocks.mixin;

import com.notrenderblocks.CullingEngine;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.chunk.CompiledSectionMesh;
import net.minecraft.client.renderer.chunk.SectionMesh;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LevelRenderer.class)
public abstract class DynamicRadiusMixin {
    @Redirect(
        method = "prepareChunkRenders",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/chunk/SectionRenderDispatcher$RenderSection;getSectionMesh()Lnet/minecraft/client/renderer/chunk/SectionMesh;"
        )
    )
    private SectionMesh notrenderblocks$filterByMiningRadius(SectionRenderDispatcher.RenderSection section) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!CullingEngine.shouldRenderSection(section.getBoundingBox(), minecraft.player)) {
            return CompiledSectionMesh.UNCOMPILED;
        }
        return section.getSectionMesh();
    }
}
