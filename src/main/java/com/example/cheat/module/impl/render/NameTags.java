package com.example.cheat.module.impl.render;

import com.example.cheat.event.Event;
import com.example.cheat.event.impl.EventRender3D;
import com.example.cheat.module.Module;
import com.example.cheat.setting.BooleanSetting;
import com.example.cheat.setting.ColorSetting;
import com.example.cheat.setting.SliderSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

import java.awt.Color;

public class NameTags extends Module {
    private final SliderSetting scale = new SliderSetting("Scale", "Scale of the name tags", 1.0, 0.5, 2.0, 0.1);
    private final ColorSetting color = new ColorSetting("Color", "Color of the name tags", new Color(255, 255, 255));
    private final BooleanSetting showHealth = new BooleanSetting("ShowHealth", "Display player health", true);
    private final BooleanSetting showDistance = new BooleanSetting("ShowDistance", "Display distance to player", true);

    public NameTags() {
        super("NameTags", "Displays enhanced name tags above players", Category.RENDER);
        addSetting(scale);
        addSetting(color);
        addSetting(showHealth);
        addSetting(showDistance);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventRender3D) {
            EventRender3D render = (EventRender3D) event;
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.world == null || mc.player == null) return;

            for (Entity entity : mc.world.getEntities()) {
                if (entity instanceof PlayerEntity && entity != mc.player) {
                    PlayerEntity player = (PlayerEntity) entity;
                    Vec3d pos = new Vec3d(player.getX(), player.getEyeY() + 0.5, player.getZ()).subtract(mc.gameRenderer.getCamera().getPos());

                    StringBuilder tag = new StringBuilder(player.getGameProfile().getName());
                    if (showHealth.getValue()) {
                        float health = player.getHealth();
                        tag.append(" [").append(String.format("%.1f", health)).append("HP]");
                    }
                    if (showDistance.getValue()) {
                        double distance = mc.player.distanceTo(player);
                        tag.append(" (").append(String.format("%.1f", distance)).append("m)");
                    }

                    // Render name tag (simplified, actual rendering code would use OpenGL or similar)
                    // Placeholder for rendering logic
                    // drawNameTag(pos, tag.toString(), color.getValue(), scale.getValue());
                }
            }
        }
    }
}
