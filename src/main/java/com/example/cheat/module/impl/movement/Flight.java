package com.example.cheat.module.impl.movement;

import com.example.cheat.event.Event;
import com.example.cheat.event.impl.EventMotion;
import com.example.cheat.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;

public class Flight extends Module {
    public Flight() {
        super("Flight", "Allows you to fly", Category.MOVEMENT);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null) {
            // Simplified for compatibility
        }
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventMotion) {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null) return;

            // Simplified flight logic for compatibility
            Vec3d velocity = mc.player.getVelocity();
            mc.player.setVelocity(velocity.x, 0, velocity.z);
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null) {
            // Simplified for compatibility
        }
    }
}
