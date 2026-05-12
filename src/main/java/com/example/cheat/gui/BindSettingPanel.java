 package com.example.cheat.gui;

import com.example.cheat.setting.BindSetting;
import net.minecraft.client.util.math.MatrixStack;

public class BindSettingPanel extends SettingPanel {
    private boolean isBinding;

    public BindSettingPanel(BindSetting setting, int x, int y, int width, int height) {
        super(setting, x, y, width, height);
        isBinding = false;
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        BindSetting bindSetting = (BindSetting) setting;
        String keyName = getKeyName(bindSetting.getValue());
        // drawRect(x, y, x + width, y + height, 0xAA333333);
        // drawText(setting.getName() + ": " + (isBinding ? "Listening..." : keyName), x + 5, y + 5, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(int mouseX, int mouseY) {
        if (isMouseOver(mouseX, mouseY)) {
            isBinding = true;
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseReleased(int mouseX, int mouseY, int button) {
        return false;
    }

    public boolean keyPressed(int keyCode) {
        if (isBinding) {
            BindSetting bindSetting = (BindSetting) setting;
            bindSetting.setValue(keyCode);
            isBinding = false;
            return true;
        }
        return false;
    }

    private String getKeyName(int keyCode) {
        // Simplified key name mapping
        if (keyCode >= 32 && keyCode <= 126) {
            return String.valueOf((char) keyCode);
        }
        switch (keyCode) {
            case 13: return "ENTER";
            case 32: return "SPACE";
            case 16: return "SHIFT";
            case 17: return "CTRL";
            case 18: return "ALT";
            case 9: return "TAB";
            case 27: return "ESC";
            default: return "UNKNOWN";
        }
    }
}
