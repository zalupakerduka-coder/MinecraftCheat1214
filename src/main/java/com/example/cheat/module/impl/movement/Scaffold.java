package com.example.cheat.module.impl.movement;

import com.example.cheat.event.Event;
import com.example.cheat.event.impl.EventMotion;
import com.example.cheat.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class Scaffold extends Module {
    private long lastPlaceTime = 0;
    private BlockPos lastPlacedBlock = null;

    public Scaffold() {
        super("Scaffold", "Automatically places blocks under you", Category.MOVEMENT);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventMotion) {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.world == null) return;

            long currentTime = System.currentTimeMillis();
            if (currentTime - lastPlaceTime >= 100) { // Simplified delay
                Vec3d playerPos = mc.player.getPos();
                BlockPos blockPos = new BlockPos((int) playerPos.x, (int) (playerPos.y - 1), (int) playerPos.z);

                if (mc.world.isAir(blockPos) || mc.world.isAir(blockPos.down())) {
                    int slot = findBlockSlot();
                    if (slot != -1) {
                        mc.player.getInventory().selectedSlot = slot;
                        // Simplified block placement for compatibility
                        lastPlaceTime = currentTime;
                        lastPlacedBlock = blockPos;
                    }
                }
            }
        }
    }

    private int findBlockSlot() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return -1;

        for (int i = 0; i < 9; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (!stack.isEmpty() && stack.getItem() instanceof BlockItem) {
                return i;
            }
        }
        return -1;
    }
}
