package com.example.cheat;

import com.example.cheat.event.EventBus;
import com.example.cheat.manager.CommandManager;
import com.example.cheat.manager.ConfigManager;
import com.example.cheat.manager.FriendManager;
import com.example.cheat.manager.ModuleManager;
import com.example.cheat.manager.RotationManager;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Client implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("minecraft-cheat");
    private static Client instance;
    private CommandManager commandManager;
    private ModuleManager moduleManager;
    private EventBus eventBus;
    private RotationManager rotationManager;
    private FriendManager friendManager;
    private ConfigManager configManager;
    public static final String NAME = "Minecraft Cheat";
    public static final String VERSION = "1.0.0";

    @Override
    public void onInitialize() {
        instance = this;
        commandManager = new CommandManager();
        moduleManager = new ModuleManager();
        eventBus = new EventBus();
        rotationManager = new RotationManager();
        friendManager = new FriendManager();
        configManager = new ConfigManager("config/minecraft-cheat.json");
        moduleManager.loadModules();
        LOGGER.info("Minecraft Cheat Client initialized!");
    }

    public static Client getInstance() {
        return instance;
    }

    public ModuleManager getModuleManager() {
        return moduleManager;
    }

    public EventBus getEventBus() {
        return eventBus;
    }

    public RotationManager getRotationManager() {
        return rotationManager;
    }

    public FriendManager getFriendManager() {
        return friendManager;
    }

    public CommandManager getCommandManager() {
        return commandManager;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }
}
