package com.notrenderblocks;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

public final class NotRenderBlocksConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("notrenderblocks.json");
    private static NotRenderBlocksConfig current = defaults();

    public boolean enabled = true;
    public int renderRadius = 32;
    public int miningBonusPerBlock = 8;
    public int maxMiningBonus = 64;
    public int layerDepth = 3;

    private static NotRenderBlocksConfig defaults() {
        return new NotRenderBlocksConfig();
    }

    public static NotRenderBlocksConfig get() {
        return current;
    }

    public static void load() {
        if (Files.isRegularFile(FILE)) {
            try (var reader = Files.newBufferedReader(FILE)) {
                NotRenderBlocksConfig loaded = GSON.fromJson(reader, NotRenderBlocksConfig.class);
                if (loaded != null) {
                    current = loaded;
                }
            } catch (IOException | RuntimeException exception) {
                System.err.println("[NotRenderBlocks] Could not read config: " + exception.getMessage());
                current = defaults();
            }
        }
        current.clamp();
        save();
    }

    public static void save() {
        current.clamp();
        try {
            Files.createDirectories(FILE.getParent());
            try (var writer = Files.newBufferedWriter(FILE)) {
                GSON.toJson(current, writer);
            }
        } catch (IOException exception) {
            System.err.println("[NotRenderBlocks] Could not save config: " + exception.getMessage());
        }
    }

    public void clamp() {
        renderRadius = Math.max(8, Math.min(192, renderRadius));
        miningBonusPerBlock = Math.max(1, Math.min(32, miningBonusPerBlock));
        maxMiningBonus = Math.max(0, Math.min(128, maxMiningBonus));
        layerDepth = Math.max(1, Math.min(10, layerDepth));
    }

    public static void setEnabled(boolean enabled) {
        current.enabled = enabled;
        save();
    }
}
