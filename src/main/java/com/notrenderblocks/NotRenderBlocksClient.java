package com.notrenderblocks;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class NotRenderBlocksClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
        Identifier.fromNamespaceAndPath("notrenderblocks", "controls")
    );
    private static KeyMapping toggleKey;

    @Override
    public void onInitializeClient() {
        NotRenderBlocksConfig.load();
        toggleKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            "key.notrenderblocks.toggle",
            InputConstants.Type.KEYSYM,
            InputConstants.KEY_K,
            CATEGORY
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.consumeClick()) {
                NotRenderBlocksConfig.setEnabled(!NotRenderBlocksConfig.get().enabled);
                Minecraft.getInstance().gui.hud.setOverlayMessage(
                    Component.literal("NotRenderBlocks: " + (NotRenderBlocksConfig.get().enabled ? "ON" : "OFF")),
                    false
                );
            }
            CullingEngine.tick(client.player);
        });
    }
}
