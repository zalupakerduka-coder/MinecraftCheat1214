package com.example.cheat.manager;

import com.example.cheat.Client;
import com.example.cheat.module.Module;
import com.example.cheat.setting.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ConfigManager {
    private final String configFilePath;

    public ConfigManager(String configFilePath) {
        this.configFilePath = configFilePath;
    }

    public void loadConfig() {
        File configFile = new File(configFilePath);
        if (!configFile.exists()) {
            Client.LOGGER.info("Config file not found, using default settings.");
            return;
        }

        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try (FileReader reader = new FileReader(configFile)) {
            JsonObject config = gson.fromJson(reader, JsonObject.class);
            if (config == null) {
                Client.LOGGER.warn("Config file is empty or invalid.");
                return;
            }

            for (Module module : Client.getInstance().getModuleManager().getModules()) {
                if (config.has(module.getName())) {
                    JsonObject moduleConfig = config.getAsJsonObject(module.getName());
                    if (moduleConfig.has("enabled")) {
                        boolean enabled = moduleConfig.get("enabled").getAsBoolean();
                        if (enabled) {
                            module.enable();
                        } else {
                            module.disable();
                        }
                    }
                    if (moduleConfig.has("keyBind")) {
                        int keyBind = moduleConfig.get("keyBind").getAsInt();
                        module.setKeyBind(keyBind);
                    }
                    for (Setting setting : module.getSettings()) {
                        if (moduleConfig.has(setting.getName())) {
                            if (setting instanceof BooleanSetting) {
                                ((BooleanSetting) setting).setValue(moduleConfig.get(setting.getName()).getAsBoolean());
                            } else if (setting instanceof SliderSetting) {
                                ((SliderSetting) setting).setValue(moduleConfig.get(setting.getName()).getAsDouble());
                            } else if (setting instanceof ModeSetting) {
                                ((ModeSetting) setting).setValue(moduleConfig.get(setting.getName()).getAsString());
                            } else if (setting instanceof ColorSetting) {
                                ((ColorSetting) setting).setValue(new Color(moduleConfig.get(setting.getName()).getAsInt()));
                            } else if (setting instanceof BindSetting) {
                                ((BindSetting) setting).setValue(moduleConfig.get(setting.getName()).getAsInt());
                            }
                        }
                    }
                }
            }
            Client.LOGGER.info("Config loaded successfully.");
        } catch (IOException e) {
            Client.LOGGER.error("Failed to load config: ", e);
        }
    }

    public void saveConfig() {
        JsonObject config = new JsonObject();
        for (Module module : Client.getInstance().getModuleManager().getModules()) {
            JsonObject moduleConfig = new JsonObject();
            moduleConfig.addProperty("enabled", module.isEnabled());
            moduleConfig.addProperty("keyBind", module.getKeyBind());
            for (Setting setting : module.getSettings()) {
                if (setting instanceof BooleanSetting) {
                    moduleConfig.addProperty(setting.getName(), ((BooleanSetting) setting).getValue());
                } else if (setting instanceof SliderSetting) {
                    moduleConfig.addProperty(setting.getName(), ((SliderSetting) setting).getValue());
                } else if (setting instanceof ModeSetting) {
                    moduleConfig.addProperty(setting.getName(), ((ModeSetting) setting).getValue());
                } else if (setting instanceof ColorSetting) {
                    moduleConfig.addProperty(setting.getName(), ((ColorSetting) setting).getValue().getRGB());
                } else if (setting instanceof BindSetting) {
                    moduleConfig.addProperty(setting.getName(), ((BindSetting) setting).getValue());
                }
            }
            config.add(module.getName(), moduleConfig);
        }

        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try {
            File configFile = new File(configFilePath);
            if (!configFile.getParentFile().exists()) {
                configFile.getParentFile().mkdirs();
            }
            try (FileWriter writer = new FileWriter(configFile)) {
                gson.toJson(config, writer);
                Client.LOGGER.info("Config saved successfully.");
            }
        } catch (IOException e) {
            Client.LOGGER.error("Failed to save config: ", e);
        }
    }
}
