package com.example.cheat.module.impl.player;

import com.example.cheat.event.Event;
import com.example.cheat.event.impl.EventUpdate;
import com.example.cheat.module.Module;
import com.example.cheat.setting.BooleanSetting;
import com.example.cheat.setting.SliderSetting;
import com.example.cheat.util.InventoryUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class AutoTotem extends Module {
    private final SliderSetting healthThreshold = new SliderSetting("HealthThreshold", "Health threshold to equip totem", 10.0, 1.0, 20.0, 1.0);
    private final BooleanSetting silent = new BooleanSetting("Silent", "Equip totem silently", true);

    private boolean wasTotemEquipped;

    public AutoTotem() {
        super("AutoTotem", "Automatically equips totem of undying", Category.PLAYER);
        addSetting(healthThreshold);
        addSetting(silent);
    }

    @Override
    public void onEnable() {
        wasTotemEquipped = false;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate) {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null) return;

            float health = mc.player.getHealth();
            boolean shouldEquip = health <= healthThreshold.getValue();

            if (shouldEquip && !wasTotemEquipped) {
                int totemSlot = InventoryUtil.findItem(Items.TOTEM_OF_UNDYING);
                if (totemSlot != -1) {
                    if (silent.getValue()) {
                        int originalSlot = mc.player.getInventory().selectedSlot;
                        mc.player.getInventory().selectedSlot = totemSlot;
                        mc.interactionManager.interactItem(mc.player, Hand.OFF_HAND);
                        mc.player.getInventory().selectedSlot = originalSlot;
                    } else {
                        mc.player.getInventory().selectedSlot = totemSlot;
                        mc.interactionManager.interactItem(mc.player, Hand.OFF_HAND);
                    }
                    wasTotemEquipped = true;
                }
            } else if (!shouldEquip) {
                wasTotemEquipped = false;
            }
        }
    }
}
