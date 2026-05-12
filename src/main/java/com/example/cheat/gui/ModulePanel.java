package com.example.cheat.gui;

import com.example.cheat.module.Module;
import com.example.cheat.setting.*;
import net.minecraft.client.util.math.MatrixStack;

import java.util.ArrayList;
import java.util.List;

public class ModulePanel {
    private final Module module;
    private int baseX, baseY;
    private int x, y;
    private final int width, height;
    private boolean expanded;
    private final List<SettingPanel> settingPanels;

    public ModulePanel(Module module, int x, int y, int width, int height) {
        this.module = module;
        this.baseX = x;
        this.baseY = y;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.expanded = false;
        this.settingPanels = new ArrayList<>();
        initializeSettings();
    }

    private void initializeSettings() {
        int settingY = y + height;
        for (Setting setting : module.getSettings()) {
            if (setting instanceof BooleanSetting) {
                settingPanels.add(new BooleanSettingPanel((BooleanSetting) setting, x, settingY, width, 20));
            } else if (setting instanceof SliderSetting) {
                settingPanels.add(new SliderSettingPanel((SliderSetting) setting, x, settingY, width, 30));
            } else if (setting instanceof ModeSetting) {
                settingPanels.add(new ModeSettingPanel((ModeSetting) setting, x, settingY, width, 20));
            } else if (setting instanceof ColorSetting) {
                settingPanels.add(new ColorSettingPanel((ColorSetting) setting, x, settingY, width, 20));
            } else if (setting instanceof BindSetting) {
                settingPanels.add(new BindSettingPanel((BindSetting) setting, x, settingY, width, 20));
            }
            settingY += 22;
        }
    }

    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        // Draw module header
        // drawRect(x, y, x + width, y + height, module.isEnabled() ? 0xAA00AA00 : 0xAA333333);
        // drawText(module.getName(), x + 5, y + 5, 0xFFFFFFFF);

        if (expanded) {
            for (SettingPanel panel : settingPanels) {
                panel.render(matrices, mouseX, mouseY, delta);
            }
        }
    }

    public boolean isMouseOverHeader(int mouseX, int mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    public boolean mouseClicked(int mouseX, int mouseY) {
        if (isMouseOverHeader(mouseX, mouseY)) {
            if (expanded) {
                expanded = false;
            } else {
                module.toggle();
                expanded = true;
            }
            return true;
        }
        if (expanded) {
            for (SettingPanel panel : settingPanels) {
                if (panel.mouseClicked(mouseX, mouseY)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean mouseReleased(int mouseX, int mouseY, int button) {
        if (expanded) {
            for (SettingPanel panel : settingPanels) {
                if (panel.mouseReleased(mouseX, mouseY, button)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int getBaseX() {
        return baseX;
    }

    public void setBaseX(int baseX) {
        this.baseX = baseX;
        this.x = baseX;
        for (SettingPanel panel : settingPanels) {
            panel.setX(baseX);
        }
    }

    public int getBaseY() {
        return baseY;
    }

    public void setBaseY(int baseY) {
        this.baseY = baseY;
        this.y = baseY;
        int settingY = baseY + height;
        for (SettingPanel panel : settingPanels) {
            panel.setY(settingY);
            settingY += panel.getHeight();
        }
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
