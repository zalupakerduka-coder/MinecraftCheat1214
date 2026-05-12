package com.example.cheat.module.impl.misc;

import com.example.cheat.event.Event;
import com.example.cheat.event.impl.EventUpdate;
import com.example.cheat.module.Module;
import com.example.cheat.setting.SliderSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public class ChestStealer extends Module {
    private final SliderSetting delay = new SliderSetting("Delay", "Delay between actions (ms)", 100.0, 0.0, 500.0, 10.0);
    private long lastActionTime;

    public ChestStealer() {
        super("ChestStealer", "Automatically steals items from chests", Category.MISC);
        addSetting(delay);
        this.lastActionTime = 0;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate) {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.currentScreen instanceof GenericContainerScreen) {
                GenericContainerScreen gui = (GenericContainerScreen) mc.currentScreen;
                GenericContainerScreenHandler chest = gui.getScreenHandler();
                long currentTime = System.currentTimeMillis();
                if (currentTime - lastActionTime >= delay.getValue()) {
                    stealNextItem(chest);
                    lastActionTime = currentTime;
                }
            }
        }
    }

    private void stealNextItem(GenericContainerScreenHandler chest) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || chest == null) return;

        for (int i = 0; i < chest.getInventory().size(); i++) {
            ItemStack stack = chest.getInventory().getStack(i);
            if (!stack.isEmpty()) {
                // Simplified inventory slot finding for compatibility
                for (int playerSlot = 0; playerSlot < mc.player.getInventory().size(); playerSlot++) {
                    if (mc.player.getInventory().getStack(playerSlot).isEmpty()) {
                        mc.interactionManager.clickSlot(chest.syncId, i, 0, SlotActionType.QUICK_MOVE, mc.player);
                        return;
                    }
                }
            }
        }
    }

    private boolean isChestEmpty(GenericContainerScreenHandler chest) {
        for (int i = 0; i < chest.getInventory().size(); i++) {
            if (!chest.getInventory().getStack(i).isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
