package com.example.cheat.gui;

import com.example.cheat.setting.Setting;
import net.minecraft.client.util.math.MatrixStack;

public abstract class SettingPanel {
    protected final Setting setting;
    protected int x, y;
    protected final int width, height;

    public SettingPanel(Setting setting, int x, int y, int width, int height) {
        this.setting = setting;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public abstract void render(MatrixStack matrices, int mouseX, int mouseY, float delta);

    public abstract boolean mouseClicked(int mouseX, int mouseY);

    public abstract boolean mouseReleased(int mouseX, int mouseY, int button);

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getHeight() {
        return height;
    }

    protected boolean isMouseOver(int mouseX, int mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }
}
