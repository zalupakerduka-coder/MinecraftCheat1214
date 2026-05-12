package com.example.cheat.gui;

import com.example.cheat.setting.SliderSetting;
import net.minecraft.client.util.math.MatrixStack;

public class SliderSettingPanel extends SettingPanel {
    private boolean isDragging;

    public SliderSettingPanel(SliderSetting setting, int x, int y, int width, int height) {
        super(setting, x, y, width, height);
        isDragging = false;
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        SliderSetting sliderSetting = (SliderSetting) setting;
        double value = sliderSetting.getValue();
        double min = sliderSetting.getMin();
        double max = sliderSetting.getMax();
        double progress = (value - min) / (max - min);

        // drawRect(x, y, x + width, y + height, 0xAA333333);
        // drawRect(x, y + height - 5, (int) (x + width * progress), y + height, 0xAA00AA00);
        // drawText(setting.getName() + ": " + String.format("%.1f", value), x + 5, y + 5, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(int mouseX, int mouseY) {
        if (isMouseOver(mouseX, mouseY)) {
            isDragging = true;
            updateSliderValue(mouseX);
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseReleased(int mouseX, int mouseY, int button) {
        if (isDragging) {
            isDragging = false;
            return true;
        }
        return false;
    }

    public boolean mouseDragged(int mouseX, int mouseY) {
        if (isDragging) {
            updateSliderValue(mouseX);
            return true;
        }
        return false;
    }

    private void updateSliderValue(int mouseX) {
        SliderSetting sliderSetting = (SliderSetting) setting;
        double min = sliderSetting.getMin();
        double max = sliderSetting.getMax();
        double progress = (double) (mouseX - x) / width;
        progress = Math.max(0.0, Math.min(1.0, progress));
        double newValue = min + progress * (max - min);
        sliderSetting.setValue(newValue);
    }
}
