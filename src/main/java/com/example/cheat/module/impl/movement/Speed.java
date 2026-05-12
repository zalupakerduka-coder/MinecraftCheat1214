package com.example.cheat.module.impl.movement;

import com.example.cheat.event.Event;
import com.example.cheat.event.impl.EventMotion;
import com.example.cheat.module.Module;
import com.example.cheat.setting.BooleanSetting;
import com.example.cheat.setting.ModeSetting;
import com.example.cheat.setting.SliderSetting;
import com.example.cheat.util.MathUtils;
import net.minecraft.client.MinecraftClient;

public class Speed extends Module {
    private final SliderSetting speed = new SliderSetting("Speed", "Movement speed multiplier", 1.5, 1.0, 3.0, 0.1);
    private final ModeSetting mode = new ModeSetting("Mode", "Speed mode", "Strafe", "Strafe", "Bhop", "LowHop");
    private final BooleanSetting onGroundOnly = new BooleanSetting("OnGroundOnly", "Apply speed only when on ground", true);

    private double motionSpeed;
    private double lastDist;
    private int stage;

    public Speed() {
        super("Speed", "Increases movement speed", Category.MOVEMENT);
        addSetting(speed);
        addSetting(mode);
        addSetting(onGroundOnly);
    }

    @Override
    public void onEnable() {
        motionSpeed = 0.0;
        lastDist = 0.0;
        stage = 0;
    }

    @Override
    public void onDisable() {
        motionSpeed = 0.0;
        lastDist = 0.0;
        stage = 0;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventMotion) {
            EventMotion motion = (EventMotion) event;
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null) return;

            if (onGroundOnly.getValue() && !motion.isOnGround()) return;

            double forward = mc.player.input.movementForward;
            double strafe = mc.player.input.movementSideways;
            float yaw = mc.player.getYaw();

            if (forward == 0.0 && strafe == 0.0) {
                motion.setX(0.0);
                motion.setZ(0.0);
                motionSpeed = 0.0;
                return;
            }

            String currentMode = mode.getValue();
            if (currentMode.equals("Strafe")) {
                applyStrafeSpeed(motion, forward, strafe, yaw);
            } else if (currentMode.equals("Bhop")) {
                applyBhopSpeed(motion, forward, strafe, yaw);
            } else if (currentMode.equals("LowHop")) {
                applyLowHopSpeed(motion, forward, strafe, yaw);
            }
        }
    }

    private void applyStrafeSpeed(EventMotion motion, double forward, double strafe, float yaw) {
        double speedValue = speed.getValue();
        double adjustedSpeed = speedValue * 0.2873;
        double angle = Math.atan2(strafe, forward);
        float moveYaw = (float) Math.toDegrees(angle) + yaw;
        double x = Math.sin(Math.toRadians(moveYaw)) * adjustedSpeed;
        double z = Math.cos(Math.toRadians(moveYaw)) * adjustedSpeed;
        motion.setX(x);
        motion.setZ(z);
        motionSpeed = adjustedSpeed;
    }

    private void applyBhopSpeed(EventMotion motion, double forward, double strafe, float yaw) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        double speedValue = speed.getValue();
        if (motion.isOnGround()) {
            motion.setY(0.4); // Jump
            motionSpeed = speedValue * 0.2873;
            stage = 0;
        } else if (stage == 0) {
            motionSpeed *= 1.01;
            stage = 1;
        } else {
            motionSpeed *= 0.99;
        }

        double angle = Math.atan2(strafe, forward);
        float moveYaw = (float) Math.toDegrees(angle) + yaw;
        double x = Math.sin(Math.toRadians(moveYaw)) * motionSpeed;
        double z = Math.cos(Math.toRadians(moveYaw)) * motionSpeed;
        motion.setX(x);
        motion.setZ(z);
    }

    private void applyLowHopSpeed(EventMotion motion, double forward, double strafe, float yaw) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        double speedValue = speed.getValue();
        if (motion.isOnGround()) {
            motion.setY(0.2); // Low jump
            motionSpeed = speedValue * 0.2873 * 0.8;
            stage = 0;
        } else if (stage == 0) {
            motionSpeed *= 1.005;
            stage = 1;
        } else {
            motionSpeed *= 0.995;
        }

        double angle = Math.atan2(strafe, forward);
        float moveYaw = (float) Math.toDegrees(angle) + yaw;
        double x = Math.sin(Math.toRadians(moveYaw)) * motionSpeed;
        double z = Math.cos(Math.toRadians(moveYaw)) * motionSpeed;
        motion.setX(x);
        motion.setZ(z);
    }
}
