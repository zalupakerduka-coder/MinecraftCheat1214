package com.example.cheat.gui;

public class CategoryPanel {
    private int x, y, width, height;

    public CategoryPanel(String category, int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void render(Object matrices, int mouseX, int mouseY) {
        // Placeholder for rendering logic
    }

    public boolean isHovered(int mouseX, int mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    public void onClick(int mouseX, int mouseY, int button) {
        // Placeholder for click handling
    }
}
