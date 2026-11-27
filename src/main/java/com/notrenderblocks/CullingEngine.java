package com.notrenderblocks;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

public final class CullingEngine {
    private static double lastX;
    private static double lastY;
    private static double lastZ;
    private static boolean hasLastPosition;
    private static double miningBonus;

    private CullingEngine() {
    }

    public static void tick(Player player) {
        if (player == null) {
            hasLastPosition = false;
            miningBonus = 0.0;
            return;
        }

        double x = player.getX();
        double y = player.getY();
        double z = player.getZ();
        if (hasLastPosition) {
            double dx = x - lastX;
            double dy = y - lastY;
            double dz = z - lastZ;
            double moved = Math.sqrt(dx * dx + dy * dy + dz * dz);
            miningBonus = Math.max(0.0, miningBonus - moved * 1.5);
        } else {
            hasLastPosition = true;
        }

        lastX = x;
        lastY = y;
        lastZ = z;
    }

    public static void onBlockMined() {
        NotRenderBlocksConfig config = NotRenderBlocksConfig.get();
        if (!config.enabled) {
            return;
        }
        miningBonus = Math.min(config.maxMiningBonus, miningBonus + config.miningBonusPerBlock);
    }

    public static boolean shouldRenderSection(AABB bounds, Player player) {
        NotRenderBlocksConfig config = NotRenderBlocksConfig.get();
        if (!config.enabled || player == null) {
            return true;
        }

        double radius = config.renderRadius + miningBonus;
        double closestX = clamp(player.getX(), bounds.minX, bounds.maxX);
        double closestY = clamp(player.getY(), bounds.minY, bounds.maxY);
        double closestZ = clamp(player.getZ(), bounds.minZ, bounds.maxZ);
        double dx = player.getX() - closestX;
        double dy = player.getY() - closestY;
        double dz = player.getZ() - closestZ;
        return dx * dx + dy * dy + dz * dz <= radius * radius;
    }

    public static float getCurrentRadius() {
        NotRenderBlocksConfig config = NotRenderBlocksConfig.get();
        return (float)(config.renderRadius + miningBonus);
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
