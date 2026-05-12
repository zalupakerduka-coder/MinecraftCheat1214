package com.example.cheat.module.impl.combat;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec2f;

public interface KillAuraBypass {
    void setTarget(Entity target);
    Vec2f getCurrentRotations();
    String getMode();
    void onUpdate();
}
