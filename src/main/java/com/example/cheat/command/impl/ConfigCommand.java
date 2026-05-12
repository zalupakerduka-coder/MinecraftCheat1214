package com.example.cheat.command.impl;

import com.example.cheat.Client;
import com.example.cheat.command.Command;

public class ConfigCommand extends Command {
    public ConfigCommand() {
        super("config", "Manages configuration", "cfg");
    }

    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            sendMessage("Usage: .config <save/load>");
            return;
        }

        String action = args[0].toLowerCase();
        if (action.equals("save")) {
            Client.getInstance().getConfigManager().saveConfig();
            sendMessage("Configuration saved.");
        } else if (action.equals("load")) {
            Client.getInstance().getConfigManager().loadConfig();
            sendMessage("Configuration loaded.");
        } else {
            sendMessage("Invalid action. Use 'save' or 'load'.");
        }
    }
}
