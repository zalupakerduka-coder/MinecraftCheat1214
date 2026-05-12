package com.example.cheat.gui;

import com.example.cheat.setting.ColorSetting;
import net.minecraft.client.util.math.MatrixStack;

public class ColorSettingPanel extends SettingPanel {
    private boolean isPickingColor;

    public ColorSettingPanel(ColorSetting setting, int x, int y, int width, int height) {
        super(setting, x, y, width, height);
        isPickingColor = false;
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        ColorSetting colorSetting = (ColorSetting) setting;
        // drawRect(x, y, x + width, y + height, 0xAA333333);
        // drawRect(x + width - 20, y + 2, x + width - 2, y + height - 2, colorSetting.getValue().getRGB());
        // drawText(setting.getName(), x + 5, y + 5, 0xFFFFFFFF);

        if (isPickingColor) {
            // Render color picker (simplified, actual implementation would be more complex)
            // drawRect(x, y + height, x + 100, y + height + 100, 0xAA000000);
            // Render color picker grid or UI here
        }
    }

    @Override
    public boolean mouseClicked(int mouseX, int mouseY) {
        if (isMouseOver(mouseX, mouseY)) {
            isPickingColor = !isPickingColor;
            return true;
        }
        if (isPickingColor) {
            // Handle color picker interaction (simplified)
            // ColorSetting colorSetting = (ColorSetting) setting;
            // colorSetting.setValue(new Color(calculateColorFromMouse(mouseX, mouseY)));
            isPickingColor = false;
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseReleased(int mouseX, int mouseY, int button) {
        return false;
    }
}
