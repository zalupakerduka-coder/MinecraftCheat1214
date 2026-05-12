package com.example.cheat.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;

public class AuraUtil {
    public static ArrayList<Entity> getEntitiesInRange(double range, boolean throughWalls) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return new ArrayList<>();

        ArrayList<Entity> targets = new ArrayList<>();
        double rangeSquared = range * range;

        for (Entity entity : mc.world.getEntities()) {
            if (entity == mc.player) continue;
            if (!(entity instanceof PlayerEntity)) continue;
            if (mc.player.squaredDistanceTo(entity) > rangeSquared) continue;
            if (!throughWalls && !RayTraceUtil.canSee(entity)) continue;

            targets.add(entity);
        }

        return targets;
    }

    public static Entity getBestTarget(ArrayList<Entity> entities, String mode) {
        if (entities.isEmpty()) return null;

        Entity bestTarget = null;
        double bestScore = Double.MAX_VALUE;

        for (Entity entity : entities) {
            double score = 0.0;
            if (mode.equals("HolyWorld")) {
                score = getHolyWorldScore(entity);
            } else if (mode.equals("SpookyTime")) {
                score = getSpookyTimeScore(entity);
            } else if (mode.equals("FunTime")) {
                score = getFunTimeScore(entity);
            } else {
                score = getDistance(entity);
            }

            if (score < bestScore) {
                bestScore = score;
                bestTarget = entity;
            }
        }

        return bestTarget;
    }

    private static double getHolyWorldScore(Entity entity) {
        double distance = getDistance(entity);
        double armor = getArmor(entity);
        double health = entity instanceof PlayerEntity ? ((PlayerEntity) entity).getHealth() : 20.0;
        return distance * 0.5 + armor * 0.3 + health * 0.2;
    }

    private static double getSpookyTimeScore(Entity entity) {
        double distance = getDistance(entity);
        double health = entity instanceof PlayerEntity ? ((PlayerEntity) entity).getHealth() : 20.0;
        return distance * 0.6 + health * 0.4;
    }

    private static double getFunTimeScore(Entity entity) {
        double distance = getDistance(entity);
        double armor = getArmor(entity);
        return distance * 0.7 + armor * 0.3;
    }

    public static double getDistance(Entity entity) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return Double.MAX_VALUE;
        return mc.player.distanceTo(entity);
    }

    public static double getArmor(Entity entity) {
        if (entity instanceof PlayerEntity) {
            PlayerEntity player = (PlayerEntity) entity;
            return player.getArmor();
        }
        return 0.0;
    }

    public static boolean isBot(Entity entity) {
        // Simplified bot detection
        if (entity instanceof PlayerEntity) {
            PlayerEntity player = (PlayerEntity) entity;
            // Check for suspicious behavior or characteristics
            return player.getGameProfile().getId() == null;
        }
        return false;
    }

    public static Vec3d getMultiPointTarget(Entity entity, double weight) {
        Vec3d head = new Vec3d(entity.getX(), entity.getEyeY(), entity.getZ());
        Vec3d chest = new Vec3d(entity.getX(), entity.getY() + entity.getHeight() * 0.5, entity.getZ());
        Vec3d legs = new Vec3d(entity.getX(), entity.getY() + entity.getHeight() * 0.2, entity.getZ());

        // Weighted average
        double x = head.x * weight + chest.x * (1.0 - weight) * 0.6 + legs.x * (1.0 - weight) * 0.4;
        double y = head.y * weight + chest.y * (1.0 - weight) * 0.6 + legs.y * (1.0 - weight) * 0.4;
        double z = head.z * weight + chest.z * (1.0 - weight) * 0.6 + legs.z * (1.0 - weight) * 0.4;

        return new Vec3d(x, y, z);
    }
}
