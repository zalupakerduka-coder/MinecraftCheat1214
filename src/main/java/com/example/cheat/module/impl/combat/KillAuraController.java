package com.example.cheat.module.impl.combat;

import com.example.cheat.event.Event;
import com.example.cheat.event.impl.EventUpdate;
import com.example.cheat.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class KillAuraController extends Module {
    private long lastAttackTime;

    public KillAuraController() {
        super("KillAura", "Automatically attacks nearby entities", Category.COMBAT);
        this.lastAttackTime = 0;
    }

    @Override
    public void onEnable() {
        super.onEnable();
        lastAttackTime = 0;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate) {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.world == null) return;

            long currentTime = System.currentTimeMillis();
            long attackInterval = 100; // Simplified interval
            if (currentTime - lastAttackTime >= attackInterval) {
                List<LivingEntity> targets = getTargets();
                if (!targets.isEmpty()) {
                    LivingEntity target = targets.get(0);
                    attackEntity(target);
                    lastAttackTime = currentTime;
                }
            }
        }
    }

    private List<LivingEntity> getTargets() {
        MinecraftClient mc = MinecraftClient.getInstance();
        List<LivingEntity> targets = new ArrayList<>();
        double rangeSquared = 16.0; // Simplified range

        for (Entity entity : mc.world.getEntities()) {
            if (!(entity instanceof LivingEntity)) continue;
            LivingEntity livingEntity = (LivingEntity) entity;

            if (livingEntity == mc.player) continue;
            if (livingEntity.getHealth() <= 0) continue;
            if (mc.player.squaredDistanceTo(livingEntity) > rangeSquared) continue;

            if (entity instanceof PlayerEntity) {
                targets.add(livingEntity);
            } else {
                targets.add(livingEntity);
            }
        }

        targets.sort(Comparator.comparingDouble(entity -> mc.player.squaredDistanceTo(entity)));
        return targets;
    }

    private void attackEntity(LivingEntity entity) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.getNetworkHandler() == null) return;

        // Simplified attack logic for compatibility
        // mc.getNetworkHandler().sendPacket(new PlayerInteractEntityC2SPacket(entity, Hand.MAIN_HAND));
        mc.getNetworkHandler().sendPacket(new HandSwingC2SPacket(Hand.MAIN_HAND));
    }
}
