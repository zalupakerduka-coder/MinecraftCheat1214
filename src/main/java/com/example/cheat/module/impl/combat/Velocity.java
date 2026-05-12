package com.example.cheat.module.impl.combat;

import com.example.cheat.event.Event;
import com.example.cheat.event.impl.EventMotion;
import com.example.cheat.module.Module;
import com.example.cheat.setting.BooleanSetting;
import com.example.cheat.setting.ModeSetting;
import com.example.cheat.setting.SliderSetting;
import net.minecraft.client.MinecraftClient;

public class Velocity extends Module {
    private final SliderSetting horizontal = new SliderSetting("Horizontal", "Horizontal knockback reduction", 90.0, 0.0, 100.0, 1.0);
    private final SliderSetting vertical = new SliderSetting("Vertical", "Vertical knockback reduction", 100.0, 0.0, 100.0, 1.0);
    private final ModeSetting mode = new ModeSetting("Mode", "Anti-cheat bypass mode", "Simple", "Simple", "Advanced");
    private final BooleanSetting onlyWhenTargeted = new BooleanSetting("OnlyWhenTargeted", "Apply only when targeted by an entity", true);

    public Velocity() {
        super("Velocity", "Reduces knockback taken", Category.COMBAT);
        addSetting(horizontal);
        addSetting(vertical);
        addSetting(mode);
        addSetting(onlyWhenTargeted);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventMotion) {
            EventMotion motion = (EventMotion) event;
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null) return;

            if (mc.player.hurtTime > 0) {
                if (onlyWhenTargeted.getValue() && mc.targetedEntity == null) {
                    return;
                }

                double hReduction = horizontal.getValue() / 100.0;
                double vReduction = vertical.getValue() / 100.0;

                if (mode.getValue().equals("Simple")) {
                    // Simple velocity reduction
                    double x = motion.getX() * hReduction;
                    double z = motion.getZ() * hReduction;
                    double y = motion.getY() * vReduction;
                    motion.setX(x);
                    motion.setZ(z);
                    motion.setY(y);
                } else if (mode.getValue().equals("Advanced")) {
                    // Advanced velocity reduction with anti-cheat bypass
                    double x = motion.getX() * hReduction * 0.9 + (Math.random() * 0.1 * hReduction);
                    double z = motion.getZ() * hReduction * 0.9 + (Math.random() * 0.1 * hReduction);
                    double y = motion.getY() * vReduction * 0.95;
                    motion.setX(x);
                    motion.setZ(z);
                    motion.setY(y);
                }
            }
        }
    }
}
