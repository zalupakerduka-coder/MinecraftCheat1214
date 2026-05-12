package com.example.cheat.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class InventoryUtil {
    public static int findItem(Class<? extends Item> itemClass) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return -1;

        for (int i = 0; i < mc.player.getInventory().size(); i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (!stack.isEmpty() && itemClass.isInstance(stack.getItem())) {
                return i;
            }
        }
        return -1;
    }

    public static int findItem(Item item) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return -1;

        for (int i = 0; i < mc.player.getInventory().size(); i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (!stack.isEmpty() && stack.getItem() == item) {
                return i;
            }
        }
        return -1;
    }

    public static int findEmptySlot() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return -1;

        for (int i = 0; i < mc.player.getInventory().size(); i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (stack.isEmpty()) {
                return i;
            }
        }
        return -1;
    }

    public static int getBestWeapon() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return -1;

        int bestSlot = -1;
        float bestDamage = 0.0f;

        for (int i = 0; i < mc.player.getInventory().size(); i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (!stack.isEmpty() && stack.getItem() instanceof net.minecraft.item.SwordItem) {
                if (1.0f > bestDamage) {
                    bestDamage = 1.0f;
                    bestSlot = i;
                }
            } else if (!stack.isEmpty() && stack.getItem() instanceof net.minecraft.item.AxeItem) {
                if (1.5f > bestDamage) {
                    bestDamage = 1.5f;
                    bestSlot = i;
                }
            }
        }

        return bestSlot;
    }

    public static void swapToSlot(int slot) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || slot < 0 || slot > mc.player.getInventory().size()) return;

        mc.player.getInventory().selectedSlot = slot;
    }
}
