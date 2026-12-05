package com.deeperdepths.client.gui;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;

public abstract class GuiSubscreen extends GuiScreen {

    private final GuiScreen parent;

    public GuiSubscreen(GuiScreen parent) {
        this.parent = parent;
    }

    @Override
    public final void drawScreen(int mouseX, int mouseY, float partialTicks) {
        if (parent != null) parent.drawScreen(0, 0, partialTicks);
        GlStateManager.pushMatrix();
        GlStateManager.translate(0, 0, 5);
        drawDefaultBackground();
        render(mouseX, mouseY, partialTicks);
        GlStateManager.popMatrix();
    }

    public void render(int mouseX, int mouseY, float partialTicks) {
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    public GuiScreen getParent() {
        return parent;
    }

}
