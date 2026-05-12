package com.example.cheat.manager;

import com.example.cheat.module.Module;
import com.example.cheat.module.impl.combat.KillAura;
import com.example.cheat.module.impl.combat.KillAuraController;
import com.example.cheat.module.impl.combat.Velocity;
import com.example.cheat.module.impl.misc.KillSults;
import java.util.ArrayList;

public class ModuleManager {
    private final ArrayList<Module> modules;

    public ModuleManager() {
        this.modules = new ArrayList<>();
    }

    public void loadModules() {
        modules.add(new KillAura());
        modules.add(new KillAuraController());
        modules.add(new Velocity());
        modules.add(new KillSults());
    }

    public ArrayList<Module> getModules() {
        return modules;
    }

    public Module getModuleByName(String name) {
        for (Module module : modules) {
            if (module.getName().equalsIgnoreCase(name)) {
                return module;
            }
        }
        return null;
    }

    public ArrayList<Module> getModulesByCategory(Module.Category category) {
        ArrayList<Module> result = new ArrayList<>();
        for (Module module : modules) {
            if (module.getCategory() == category) {
                result.add(module);
            }
        }
        return result;
    }
}
