package com.example.cheat.setting;

public class BindSetting extends Setting {
    private int value;

    public BindSetting(String name, String description, int defaultValue) {
        super(name, description);
        this.value = defaultValue;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
