package com.example.cheat.command.impl;

import com.example.cheat.Client;
import com.example.cheat.command.Command;
import com.example.cheat.module.Module;

public class BindCommand extends Command {
    public BindCommand() {
        super("bind", "Binds a module to a key", "b");
    }

    @Override
    public void execute(String[] args) {
        if (args.length < 2) {
            sendMessage("Usage: .bind <module> <key>");
            return;
        }

        String moduleName = args[0];
        String keyStr = args[1].toUpperCase();
        int keyCode = getKeyCode(keyStr);

        if (keyCode == -1) {
            sendMessage("Invalid key: " + keyStr);
            return;
        }

        Module module = Client.getInstance().getModuleManager().getModuleByName(moduleName);
        if (module == null) {
            sendMessage("Module not found: " + moduleName);
            return;
        }

        module.setKeyBind(keyCode);
        sendMessage("Bound " + module.getName() + " to " + keyStr);
    }

    private int getKeyCode(String key) {
        // Simplified key code mapping, actual implementation would use a key mapping
        if (key.length() == 1) {
            return key.charAt(0);
        }
        switch (key) {
            case "ENTER": return 13;
            case "SPACE": return 32;
            case "SHIFT": return 16;
            case "CTRL": return 17;
            case "ALT": return 18;
            case "TAB": return 9;
            case "ESC": return 27;
            default: return -1;
        }
    }
}
