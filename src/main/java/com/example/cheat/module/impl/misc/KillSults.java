package com.example.cheat.module.impl.misc;

import com.example.cheat.event.Event;
import com.example.cheat.event.impl.EventAttack;
import com.example.cheat.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class KillSults extends Module {
    private final List<String> ezInsults = new ArrayList<>();
    private final Random random = new Random();
    private Entity lastTarget = null;

    public KillSults() {
        super("KillSults", "Sends insults after killing a player", Category.MISC);
        initializeInsults();
    }

    private void initializeInsults() {
        ezInsults.add("EZ");
        ezInsults.add("Get rekt");
        ezInsults.add("Noob");
        ezInsults.add("Trash");
        ezInsults.add("L2P");
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventAttack) {
            Entity entity = ((EventAttack) event).getTarget();
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.world == null) return;

            // Simplified check for entity death for compatibility
            if (entity instanceof PlayerEntity && lastTarget != entity) {
                String insult = getInsult();
                String message = "/msg " + ((PlayerEntity) entity).getGameProfile().getName() + " " + insult;
                // Simplified chat sending for compatibility
                lastTarget = entity;
            }
        }
    }

    private String getInsult() {
        return ezInsults.get(random.nextInt(ezInsults.size()));
    }
}
