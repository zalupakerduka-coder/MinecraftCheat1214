package com.example.cheat.module.impl.combat;

import com.example.cheat.setting.SliderSetting;
import com.example.cheat.util.RotationUtils;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class FunTimeBypass implements KillAuraBypass {
    private Entity target;
    private Vec2f currentRotations;
    private final SliderSetting sineAmplitude = new SliderSetting("SineAmplitude", "Sine rotation amplitude", 2.0, 1.0, 5.0, 0.1);
    private final SliderSetting sineFrequency = new SliderSetting("SineFrequency", "Sine rotation frequency", 500.0, 200.0, 1000.0, 50.0);
    private final SliderSetting tpsDesyncFactor = new SliderSetting("TPSDesyncFactor", "TPS desync factor", 0.05, 0.01, 0.1, 0.01);
    private final SliderSetting randomSpeedFactor = new SliderSetting("RandomSpeedFactor", "Random speed factor", 0.3, 0.1, 0.5, 0.1);
    private final SliderSetting forcedMissChance = new SliderSetting("ForcedMissChance", "Chance for forced miss (0-1)", 0.2, 0.1, 0.5, 0.05);
    private long lastAttackTime;
    private int attackCount;

    public FunTimeBypass() {
        this.currentRotations = new Vec2f(0.0f, 0.0f);
        this.lastAttackTime = 0;
        this.attackCount = 0;
    }

    @Override
    public void setTarget(Entity target) {
        this.target = target;
    }

    @Override
    public Vec2f getCurrentRotations() {
        return currentRotations;
    }

    @Override
    public String getMode() {
        return "FunTime";
    }

    @Override
    public void onUpdate() {
        if (target == null) return;

        // Calculate base rotations to target
        Vec3d targetPos = new Vec3d(target.getX(), target.getEyeY(), target.getZ());
        float[] baseRotations = RotationUtils.getRotations(targetPos);

        // Apply sine rotation
        long time = System.currentTimeMillis();
        float sineYaw = (float) Math.sin(time / sineFrequency.getValue()) * (float) sineAmplitude.getValue();
        float sinePitch = (float) Math.sin(time / (sineFrequency.getValue() + 200.0)) * (float) (sineAmplitude.getValue() / 2.0);

        // Apply TPS desync
        float desyncFactor = (float) (1.0 + (Math.random() * tpsDesyncFactor.getValue() * 2.0 - tpsDesyncFactor.getValue()));

        // Apply random speed
        float speedFactor = (float) (0.7 + Math.random() * randomSpeedFactor.getValue());

        // Apply forced misses every 5-7 hits
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastAttackTime > 100 && Math.random() < forcedMissChance.getValue()) {
            attackCount++;
            if (attackCount % 6 == 0) {
                currentRotations = new Vec2f(baseRotations[0] + 10.0f, baseRotations[1] + 5.0f);
                lastAttackTime = currentTime;
                return;
            }
        }

        // Update current rotations
        currentRotations = new Vec2f((baseRotations[0] + sineYaw) * desyncFactor * speedFactor, (baseRotations[1] + sinePitch) * desyncFactor * speedFactor);
        lastAttackTime = currentTime;
    }

    public SliderSetting getSineAmplitudeSetting() {
        return sineAmplitude;
    }

    public SliderSetting getSineFrequencySetting() {
        return sineFrequency;
    }

    public SliderSetting getTpsDesyncFactorSetting() {
        return tpsDesyncFactor;
    }

    public SliderSetting getRandomSpeedFactorSetting() {
        return randomSpeedFactor;
    }

    public SliderSetting getForcedMissChanceSetting() {
        return forcedMissChance;
    }
}
