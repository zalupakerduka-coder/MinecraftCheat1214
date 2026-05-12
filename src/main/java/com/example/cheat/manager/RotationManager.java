package com.example.cheat.manager;

import com.example.cheat.util.RotationUtils;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public class RotationManager {
    private float serverYaw;
    private float serverPitch;
    private float targetYaw;
    private float targetPitch;
    private boolean rotating;

    public void updateRotations() {
        if (rotating) {
            serverYaw = targetYaw;
            serverPitch = targetPitch;
            rotating = false;
        }
    }

    public void setRotations(float yaw, float pitch) {
        targetYaw = yaw;
        targetPitch = pitch;
        rotating = true;
    }

    public void aimAtEntity(Entity entity, float speed) {
        Vec3d eyesPos = new Vec3d(entity.getX(), entity.getEyeY(), entity.getZ());
        float[] rotations = RotationUtils.getRotations(eyesPos);
        setRotations(rotations[0], rotations[1]);
    }

    public float getServerYaw() {
        return serverYaw;
    }

    public float getServerPitch() {
        return serverPitch;
    }

    public boolean isRotating() {
        return rotating;
    }
}
