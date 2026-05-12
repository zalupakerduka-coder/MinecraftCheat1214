package com.example.cheat.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;

public class PacketUtils {
    public static void sendPacket(Object packet) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.getNetworkHandler() != null) {
            // Simplified for compatibility, will be updated later
            // mc.getNetworkHandler().sendPacket((net.minecraft.network.Packet<?>) packet);
        }
    }

    public static void sendRotation(float yaw, float pitch, boolean onGround) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && mc.getNetworkHandler() != null) {
            mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.LookAndOnGround(yaw, pitch, onGround, mc.player.horizontalCollision));
        }
    }

    public static void sendPosition(double x, double y, double z, boolean onGround) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && mc.getNetworkHandler() != null) {
            mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(x, y, z, onGround, mc.player.horizontalCollision));
        }
    }

    public static void sendFullPosition(double x, double y, double z, float yaw, float pitch, boolean onGround) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && mc.getNetworkHandler() != null) {
            mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.Full(x, y, z, yaw, pitch, onGround, mc.player.horizontalCollision));
        }
    }
}
