package com.example.cheat.command.impl;

import com.example.cheat.Client;
import com.example.cheat.command.Command;
import com.example.cheat.module.Module;

public class ToggleCommand extends Command {
    public ToggleCommand() {
        super("toggle", "Toggles a module on or off", "t");
    }

    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            sendMessage("Usage: .toggle <module>");
            return;
        }

        String moduleName = args[0];
        Module module = Client.getInstance().getModuleManager().getModuleByName(moduleName);
        if (module == null) {
            sendMessage("Module not found: " + moduleName);
            return;
        }

        module.toggle();
        sendMessage(module.getName() + " is now " + (module.isEnabled() ? "enabled" : "disabled"));
    }
}
