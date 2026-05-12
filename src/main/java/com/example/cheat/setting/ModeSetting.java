package com.example.cheat.setting;

import java.util.Arrays;
import java.util.List;

public class ModeSetting extends Setting {
    private String value;
    private final List<String> modes;

    public ModeSetting(String name, String description, String defaultValue, String... modes) {
        super(name, description);
        this.value = defaultValue;
        this.modes = Arrays.asList(modes);
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        if (modes.contains(value)) {
            this.value = value;
        }
    }

    public List<String> getModes() {
        return modes;
    }

    public void cycle() {
        int index = modes.indexOf(value);
        if (index == -1) {
            value = modes.get(0);
        } else {
            value = modes.get((index + 1) % modes.size());
        }
    }
}
