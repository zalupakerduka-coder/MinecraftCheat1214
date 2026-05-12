package com.example.cheat.manager;

import java.util.ArrayList;

public class CommandManager {
    private ArrayList<Object> commands;

    public CommandManager() {
        this.commands = new ArrayList<>();
    }

    public void registerCommand(Object command) {
        // Simplified for compatibility
        commands.add(command);
    }

    public boolean executeCommand(String message) {
        // Simplified for compatibility
        return false;
    }
}
