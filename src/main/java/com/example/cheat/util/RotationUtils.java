package com.example.cheat.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class RotationUtils {
    private static float lastYaw = 0.0f;
    private static float lastPitch = 0.0f;

    public static float[] getRotations(Vec3d target) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return new float[]{0.0f, 0.0f};

        Vec3d eyesPos = new Vec3d(mc.player.getX(), mc.player.getEyeY(), mc.player.getZ());
        double diffX = target.x - eyesPos.x;
        double diffY = target.y - eyesPos.y;
        double diffZ = target.z - eyesPos.z;

        double diffXZ = Math.sqrt(diffX * diffX + diffZ * diffZ);
        float yaw = (float) Math.toDegrees(Math.atan2(diffZ, diffX)) - 90.0f;
        float pitch = (float) -Math.toDegrees(Math.atan2(diffY, diffXZ));

        return new float[]{MathHelper.wrapDegrees(yaw), MathHelper.wrapDegrees(pitch)};
    }

    public static float getFixedYaw(float yaw) {
        float gcd = getGCD(yaw, lastYaw);
        float fixedYaw = Math.round(yaw / gcd) * gcd;
        lastYaw = fixedYaw;
        return fixedYaw;
    }

    public static float smoothRotation(float current, float target, float speed) {
        float delta = MathHelper.wrapDegrees(target - current);
        float smoothed = current + delta * speed;
        return MathHelper.wrapDegrees(smoothed);
    }

    public static double perlinNoise(double x, double scale) {
        double noise = 0.0;
        double amplitude = 1.0;
        double frequency = 1.0;
        for (int i = 0; i < 3; i++) {
            double nx = x * frequency;
            noise += Math.sin(nx) * amplitude;
            amplitude *= 0.5;
            frequency *= 2.0;
        }
        return noise * scale;
    }

    public static float[] applyGCD(float[] rotations) {
        float yaw = rotations[0];
        float pitch = rotations[1];
        float gcdYaw = getGCD(yaw, lastYaw);
        float gcdPitch = getGCD(pitch, lastPitch);
        float fixedYaw = Math.round(yaw / gcdYaw) * gcdYaw;
        float fixedPitch = Math.round(pitch / gcdPitch) * gcdPitch;
        lastYaw = fixedYaw;
        lastPitch = fixedPitch;
        return new float[]{fixedYaw, fixedPitch};
    }

    private static float getGCD(float a, float b) {
        if (b == 0) return a;
        return getGCD(b, a % b);
    }
}
