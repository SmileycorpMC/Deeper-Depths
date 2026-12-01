package com.deeperdepths.client.gui.config;

import net.minecraft.client.gui.Gui;

import java.io.IOException;

public abstract class Widget extends Gui {

    protected final int x, y, width, height;

    public Widget(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void updateScreen() {}

    public abstract void render(int mouseX, int mouseY, float partialTicks);

    public abstract void click(int mouseX, int mouseY, int mouseButton);

    public boolean isHovered(int mouseX, int mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    public void renderTooltip(int mouseX, int mouseY) {}

    public void refresh() {}

    public void keyTyped(char typedChar, int keyCode) throws IOException {}

}
