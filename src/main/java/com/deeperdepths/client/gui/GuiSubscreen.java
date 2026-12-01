package com.deeperdepths.client.gui;

import net.minecraft.client.gui.GuiScreen;

public abstract class GuiSubscreen extends GuiScreen {

    private final GuiScreen parent;

    public GuiSubscreen(GuiScreen parent) {
        this.parent = parent;
    }

    @Override
    public void onGuiClosed() {
        GuiScreen screen = mc.currentScreen;
        if (screen instanceof GuiSubscreen && ((GuiSubscreen) screen).parent == this) return;
        mc.displayGuiScreen(parent);
    }

    @Override
    public final void drawScreen(int mouseX, int mouseY, float partialTicks) {
        zLevel = 10;
        drawDefaultBackground();
        render(mouseX, mouseY, partialTicks);
        zLevel = 0;
    }

    public void render(int mouseX, int mouseY, float partialTicks) {
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

}
