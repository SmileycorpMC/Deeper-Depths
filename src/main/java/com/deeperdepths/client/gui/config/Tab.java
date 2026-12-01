package com.deeperdepths.client.gui.config;

import com.deeperdepths.client.gui.GuiTrialSpawnerConfig;
import com.deeperdepths.common.items.DeeperDepthsItems;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;

public class Tab extends Widget {

    private final GuiTrialSpawnerConfig parent;
    private final boolean isOminous;
    private final ItemStack stack;

    public Tab(GuiTrialSpawnerConfig parent, int x, int y, boolean isOminous) {
        super(x, y, 28, 32);
        this.parent = parent;
        this.isOminous = isOminous;
        stack = new ItemStack(DeeperDepthsItems.TRIAL_KEY, 1, isOminous ? 1 : 0);
    }

    @Override
    public void render(int mouseX, int mouseY, float partialTicks) {
        boolean active = parent.isOminous() == isOminous;
        zLevel = active ? 2 : -1;
        parent.mc.getTextureManager().bindTexture(GuiTrialSpawnerConfig.TEXTURE);
        drawTexturedModalRect(x, y, isOminous ? 60 : 32, active ? 32 : 0, width, height);
        zLevel = 0;
        GlStateManager.enableLighting();
        GlStateManager.enableRescaleNormal();
        parent.mc.getRenderItem().renderItemAndEffectIntoGUI(stack, x + 6, y + 8);
        GlStateManager.disableLighting();
    }

    @Override
    public void renderTooltip(int mouseX, int mouseY) {
        parent.drawHoveringText(I18n.format("gui.deeperdepths.trial_spawner." +
                (isOminous ? "ominous_config" : "config")), mouseX, mouseY);
    }

    public void click(int mouseX, int mouseY, int mouseButton) {
        if (!isHovered(mouseX, mouseY)) return;
        if (parent.isOminous() == isOminous) return;
        parent.setOminous(isOminous);
    }

}
