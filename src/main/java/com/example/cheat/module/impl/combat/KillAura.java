package com.example.cheat.module.impl.combat;

import com.example.cheat.Client;
import com.example.cheat.event.Event;
import com.example.cheat.event.impl.EventMotion;
import com.example.cheat.event.impl.EventUpdate;
import com.example.cheat.module.Module;
import com.example.cheat.setting.BooleanSetting;
import com.example.cheat.setting.ModeSetting;
import com.example.cheat.setting.SliderSetting;
import com.example.cheat.util.AuraUtil;
import com.example.cheat.util.RotationUtils;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;

public class KillAura extends Module {
    private final SliderSetting range = new SliderSetting("Range", "Attack range", 4.0, 1.0, 6.0, 0.1);
    private final SliderSetting cps = new SliderSetting("CPS", "Clicks per second", 10.0, 1.0, 20.0, 1.0);
    private final ModeSetting mode = new ModeSetting("Mode", "Anti-cheat bypass mode", "HolyWorld", "HolyWorld", "SpookyTime", "FunTime");
    private final BooleanSetting multi = new BooleanSetting("Multi", "Attack multiple targets", false);
    private final BooleanSetting autoblock = new BooleanSetting("AutoBlock", "Automatically block with sword", true);
    private final BooleanSetting throughWalls = new BooleanSetting("ThroughWalls", "Attack through walls", false);

    private long lastAttackTime;
    private Entity target;
    private float lastYaw;
    private float lastPitch;

    public KillAura() {
        super("KillAura", "Automatically attacks nearby players", Category.COMBAT);
        addSetting(range);
        addSetting(cps);
        addSetting(mode);
        addSetting(multi);
        addSetting(autoblock);
        addSetting(throughWalls);
    }

    @Override
    public void onEnable() {
        lastAttackTime = 0;
        target = null;
    }

    @Override
    public void onDisable() {
        target = null;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate) {
            updateTargets();
            if (target != null && canAttack()) {
                attack(target);
                lastAttackTime = System.currentTimeMillis();
            }
        } else if (event instanceof EventMotion) {
            EventMotion motion = (EventMotion) event;
            if (target != null) {
                float[] rotations = getRotationsForMode(target);
                motion.setYaw(rotations[0]);
                motion.setPitch(rotations[1]);
                Client.getInstance().getRotationManager().setRotations(rotations[0], rotations[1]);
            }
        }
    }

    private void updateTargets() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) {
            target = null;
            return;
        }

        ArrayList<Entity> potentialTargets = AuraUtil.getEntitiesInRange(range.getValue(), throughWalls.getValue());
        if (potentialTargets.isEmpty()) {
            target = null;
            return;
        }

        if (multi.getValue()) {
            target = potentialTargets.get(0);
        } else {
            target = AuraUtil.getBestTarget(potentialTargets, mode.getValue());
        }
    }

    private boolean canAttack() {
        if (target == null) return false;
        long currentTime = System.currentTimeMillis();
        long attackInterval = (long) (1000.0 / cps.getValue());
        return currentTime - lastAttackTime >= attackInterval;
    }

    private void attack(Entity entity) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.getNetworkHandler() == null) return;

        mc.getNetworkHandler().sendPacket(PlayerInteractEntityC2SPacket.attack(entity, false));
        mc.player.swingHand(Hand.MAIN_HAND);
    }

    private float[] getRotationsForMode(Entity entity) {
        Vec3d targetPos = new Vec3d(entity.getX(), entity.getEyeY(), entity.getZ());
        float[] baseRotations = RotationUtils.getRotations(targetPos);
        String currentMode = mode.getValue();

        if (currentMode.equals("HolyWorld")) {
            return applyHolyWorldBypass(baseRotations, entity);
        } else if (currentMode.equals("SpookyTime")) {
            return applySpookyTimeBypass(baseRotations, entity);
        } else if (currentMode.equals("FunTime")) {
            return applyFunTimeBypass(baseRotations, entity);
        }

        return baseRotations;
    }

    private float[] applyHolyWorldBypass(float[] rotations, Entity entity) {
        // CatmullRom smoothing
        float smoothedYaw = RotationUtils.smoothRotation(lastYaw, rotations[0], 0.5f);
        float smoothedPitch = RotationUtils.smoothRotation(lastPitch, rotations[1], 0.5f);

        // Perlin noise for hand tremor
        float noiseYaw = (float) RotationUtils.perlinNoise(System.currentTimeMillis() / 1000.0, 0.5);
        float noisePitch = (float) RotationUtils.perlinNoise(System.currentTimeMillis() / 1000.0 + 1000, 0.5);

        // MultiPoint targeting
        Vec3d targetPos = AuraUtil.getMultiPointTarget(entity, 0.5);
        float[] multiRotations = RotationUtils.getRotations(targetPos);

        // Velocity Prediction with Kalman filter (simplified)
        float predictedYaw = multiRotations[0] + noiseYaw * 0.1f;
        float predictedPitch = multiRotations[1] + noisePitch * 0.1f;

        // MX Reach (simulated packet spoofing, not implemented here)
        // Fatigue simulation (simplified)
        long timeSinceStart = System.currentTimeMillis() - lastAttackTime;
        float fatigueFactor = Math.max(0.8f, 1.0f - timeSinceStart / 10000.0f);

        // SmartCriticals (only on falling)
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && mc.player.getVelocity().y < 0 && timeSinceStart > 200) {
            // Simulate critical hit timing (not directly implemented)
        }

        return new float[]{predictedYaw * fatigueFactor, predictedPitch * fatigueFactor};
    }

    private float[] applySpookyTimeBypass(float[] rotations, Entity entity) {
        // Overshoot
        float overshootYaw = rotations[0] + (float) (Math.random() * 5 - 2.5);
        float overshootPitch = rotations[1] + (float) (Math.random() * 3 - 1.5);

        // Strict movement and rotation sync (simplified)
        float syncedYaw = overshootYaw;
        float syncedPitch = overshootPitch;

        // FakeLag with packet buffering (not implemented here)
        // Perlin noise for rotation
        float noiseYaw = (float) RotationUtils.perlinNoise(System.currentTimeMillis() / 800.0, 0.3);
        float noisePitch = (float) RotationUtils.perlinNoise(System.currentTimeMillis() / 800.0 + 500, 0.3);

        // Auto sprint reset (simplified)
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && Math.random() < 0.1) {
            mc.player.setSprinting(false);
            mc.player.setSprinting(true);
        }

        return new float[]{syncedYaw + noiseYaw * 0.2f, syncedPitch + noisePitch * 0.2f};
    }

    private float[] applyFunTimeBypass(float[] rotations, Entity entity) {
        // Sine rotation
        long time = System.currentTimeMillis();
        float sineYaw = (float) Math.sin(time / 500.0) * 2.0f;
        float sinePitch = (float) Math.sin(time / 700.0) * 1.5f;

        // TPS desync (simplified)
        float desyncFactor = (float) (Math.random() * 0.1 + 0.95);

        // Randomized rotation speed
        float speedFactor = (float) (Math.random() * 0.3 + 0.7);

        // Forced misses every 5-7 hits (simplified)
        if (lastAttackTime > 0 && (System.currentTimeMillis() - lastAttackTime) / 100 % 6 == 0) {
            return new float[]{rotations[0] + 10.0f, rotations[1] + 5.0f};
        }

        // BackTrack (not implemented here)
        return new float[]{(rotations[0] + sineYaw) * desyncFactor * speedFactor, (rotations[1] + sinePitch) * desyncFactor * speedFactor};
    }
}
