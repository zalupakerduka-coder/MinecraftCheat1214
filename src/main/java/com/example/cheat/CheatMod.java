package com.example.cheat;

import net.fabricmc.api.ModInitializer;

public class CheatMod implements ModInitializer {
    private static CheatMod instance;

    @Override
    public void onInitialize() {
        instance = this;
        // Minimal initialization for now
        System.out.println("Minecraft Cheat Client initialized!");
    }

    public static CheatMod getInstance() {
        return instance;
    }
}
