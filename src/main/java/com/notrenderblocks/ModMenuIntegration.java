package com.notrenderblocks;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;

public final class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        if (!FabricLoader.getInstance().isModLoaded("cloth-config")) {
            return parent -> null;
        }
        return parent -> {
            NotRenderBlocksConfig config = NotRenderBlocksConfig.get();
            ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.literal("NotRenderBlocks"))
                .setSavingRunnable(NotRenderBlocksConfig::save);
            var category = builder.getOrCreateCategory(Component.literal("Rendering"));
            var entries = builder.entryBuilder();
            category.addEntry(entries.startBooleanToggle(Component.literal("Enabled"), config.enabled)
                .setSaveConsumer(value -> config.enabled = value).setDefaultValue(true).build());
            category.addEntry(entries.startIntSlider(Component.literal("Base render radius"), config.renderRadius, 8, 192)
                .setSaveConsumer(value -> config.renderRadius = value).setDefaultValue(32).build());
            category.addEntry(entries.startIntSlider(Component.literal("Radius gained per mined block"), config.miningBonusPerBlock, 1, 32)
                .setSaveConsumer(value -> config.miningBonusPerBlock = value).setDefaultValue(8).build());
            category.addEntry(entries.startIntSlider(Component.literal("Maximum mining bonus"), config.maxMiningBonus, 0, 128)
                .setSaveConsumer(value -> config.maxMiningBonus = value).setDefaultValue(64).build());
            category.addEntry(entries.startIntSlider(Component.literal("Surface depth"), config.layerDepth, 1, 10)
                .setSaveConsumer(value -> config.layerDepth = value).setDefaultValue(3).build());
            return builder.build();
        };
    }
}
