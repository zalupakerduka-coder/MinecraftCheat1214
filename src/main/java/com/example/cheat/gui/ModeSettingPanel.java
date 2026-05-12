package com.example.cheat.gui;

import com.example.cheat.setting.ModeSetting;
import net.minecraft.client.util.math.MatrixStack;

public class ModeSettingPanel extends SettingPanel {
    public ModeSettingPanel(ModeSetting setting, int x, int y, int width, int height) {
        super(setting, x, y, width, height);
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        ModeSetting modeSetting = (ModeSetting) setting;
        // drawRect(x, y, x + width, y + height, 0xAA333333);
        // drawText(setting.getName() + ": " + modeSetting.getValue(), x + 5, y + 5, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(int mouseX, int mouseY) {
        if (isMouseOver(mouseX, mouseY)) {
            ModeSetting modeSetting = (ModeSetting) setting;
            modeSetting.cycle();
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseReleased(int mouseX, int mouseY, int button) {
        return false;
    }
}
