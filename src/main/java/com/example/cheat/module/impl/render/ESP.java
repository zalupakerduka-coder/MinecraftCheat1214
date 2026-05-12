package com.example.cheat.module.impl.render;

import com.example.cheat.event.Event;
import com.example.cheat.event.impl.EventRender3D;
import com.example.cheat.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

public class ESP extends Module {
    public ESP() {
        super("ESP", "Highlights entities through walls", Category.RENDER);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventRender3D) {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.world == null || mc.player == null) return;

            for (Entity entity : mc.world.getEntities()) {
                if (entity == mc.player) continue;

                if (entity instanceof PlayerEntity) {
                    // Simplified rendering for compatibility
                }
            }
        }
    }
}
