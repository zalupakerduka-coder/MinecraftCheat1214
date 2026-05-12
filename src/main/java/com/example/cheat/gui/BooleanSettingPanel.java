package com.example.cheat.gui;

import com.example.cheat.setting.BooleanSetting;
import net.minecraft.client.util.math.MatrixStack;

public class BooleanSettingPanel extends SettingPanel {
    public BooleanSettingPanel(BooleanSetting setting, int x, int y, int width, int height) {
        super(setting, x, y, width, height);
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        BooleanSetting boolSetting = (BooleanSetting) setting;
        // drawRect(x, y, x + width, y + height, boolSetting.getValue() ? 0xAA00AA00 : 0xAA333333);
        // drawText(setting.getName(), x + 5, y + 5, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(int mouseX, int mouseY) {
        if (isMouseOver(mouseX, mouseY)) {
            BooleanSetting boolSetting = (BooleanSetting) setting;
            boolSetting.setValue(!boolSetting.getValue());
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseReleased(int mouseX, int mouseY, int button) {
        return false;
    }
}
