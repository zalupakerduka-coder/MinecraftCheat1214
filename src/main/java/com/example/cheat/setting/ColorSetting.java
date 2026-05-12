package com.example.cheat.setting;

import java.awt.Color;

public class ColorSetting extends Setting {
    private Color value;

    public ColorSetting(String name, String description, Color defaultValue) {
        super(name, description);
        this.value = defaultValue;
    }

    public Color getValue() {
        return value;
    }

    public void setValue(Color value) {
        this.value = value;
    }
}
