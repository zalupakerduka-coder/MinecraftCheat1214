package com.example.cheat.module.impl.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class SpookyTimeBypass {
    private Vec2f rotateVector = new Vec2f(0, 0);
    private float lastYaw = 0;
    private float lastPitch = 0;
    private long lastLagTime = 0;

    public void onAttack(Entity entity) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        if (System.currentTimeMillis() - lastLagTime >= 100) {
            // Simulate lag by delaying actions, simplified for now
            lastLagTime = System.currentTimeMillis();
        }

        Vec3d targetPos = entity.getPos().add(0, entity.getHeight() / 2, 0);
        Vec3d playerPos = mc.player.getPos().add(0, mc.player.getEyeHeight(mc.player.getPose()), 0);
        Vec3d direction = targetPos.subtract(playerPos).normalize();

        float yaw = (float) Math.toDegrees(Math.atan2(direction.z, direction.x)) - 90;
        float pitch = (float) -Math.toDegrees(Math.atan2(direction.y, Math.sqrt(direction.x * direction.x + direction.z * direction.z)));

        float time = System.currentTimeMillis() / 1000.0f;
        // Simplified noise calculation for compatibility
        float noiseYaw = 0.0f;
        float noisePitch = 0.0f;

        yaw += noiseYaw;
        pitch += noisePitch;

        float overshoot = 2.0f; // Simplified overshoot value
        yaw += overshoot * (yaw > rotateVector.x ? 1 : -1);
        pitch += overshoot * (pitch > rotateVector.y ? 1 : -1);

        float maxDelta = 10.0f; // Simplified rotation speed
        float yawDelta = Math.min(Math.max(yaw - rotateVector.x, -maxDelta), maxDelta);
        float pitchDelta = Math.min(Math.max(pitch - rotateVector.y, -maxDelta), maxDelta);

        rotateVector = new Vec2f(rotateVector.x + yawDelta, rotateVector.y + pitchDelta);

        lastYaw = yaw;
        lastPitch = pitch;
    }
}
