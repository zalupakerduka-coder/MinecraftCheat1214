package com.example.cheat.module.impl.player;

import com.example.cheat.event.Event;
import com.example.cheat.event.impl.EventMotion;
import com.example.cheat.module.Module;
import com.example.cheat.setting.BooleanSetting;
import com.example.cheat.setting.ModeSetting;
import net.minecraft.client.MinecraftClient;

public class NoFall extends Module {
    private final ModeSetting mode = new ModeSetting("Mode", "NoFall mode", "Simple", "Simple", "Packet", "GroundSpoof");
    private final BooleanSetting antiKick = new BooleanSetting("AntiKick", "Prevents server kicks", true);

    private int fallTicks;

    public NoFall() {
        super("NoFall", "Prevents fall damage", Category.PLAYER);
        addSetting(mode);
        addSetting(antiKick);
    }

    @Override
    public void onEnable() {
        fallTicks = 0;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventMotion) {
            EventMotion motion = (EventMotion) event;
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null) return;

            if (mc.player.getVelocity().y < 0) {
                fallTicks++;
            } else {
                fallTicks = 0;
            }

            String currentMode = mode.getValue();
            if (currentMode.equals("Simple")) {
                if (fallTicks > 20) {
                    motion.setOnGround(true);
                    fallTicks = 0;
                }
            } else if (currentMode.equals("Packet")) {
                if (fallTicks > 10) {
                    // Send packet to reset fall distance (not implemented directly)
                    motion.setOnGround(true);
                    fallTicks = 0;
                }
            } else if (currentMode.equals("GroundSpoof")) {
                if (fallTicks > 5 && antiKick.getValue()) {
                    motion.setOnGround(true);
                    if (fallTicks > 20) {
                        fallTicks = 0;
                    }
                } else if (fallTicks > 10) {
                    motion.setOnGround(true);
                    fallTicks = 0;
                }
            }
        }
    }
}
