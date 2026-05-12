package com.example.cheat.module.impl.render;

import com.example.cheat.Client;
import com.example.cheat.event.Event;
import com.example.cheat.event.impl.EventRender2D;
import com.example.cheat.module.Module;

import net.minecraft.client.MinecraftClient;

public class HUD extends Module {
    public HUD() {
        super("HUD", "Displays client information on screen", Category.RENDER);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventRender2D) {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null) return;

            // Simplified for compatibility
            String clientInfo = "Minecraft Cheat v1.0.0";
            // Placeholder for rendering logic
        }
    }
}
