package com.deeperdepths.client.gui;

import com.deeperdepths.common.Constants;
import com.google.common.collect.Lists;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.client.config.GuiUtils;

import java.io.IOException;
import java.util.List;

public class SubScreenYesNo extends GuiSubscreen{

    public static final ResourceLocation TEXTURE = Constants.loc("textures/gui/config.png");
    protected static int WIDTH = 140;
    private final Runnable yesAction;
    private final String description;
    protected int x;
    protected int y;
    protected int guiHeight;
    private final List<String> lines = Lists.newArrayList();

    protected SubScreenYesNo(GuiScreen parent, String description, Runnable yesAction) {
        super(parent);
        this.yesAction = yesAction;
        this.description = description;
    }

    @Override
    public void initGui() {
        int position = 0;
        while (position < description.length()) {
            int size = Math.min(40, description.length() - position);
            while (mc.fontRenderer.getStringWidth(description.substring(position, position + size)) > 130) size--;
            int newPos = position + size;
            if (newPos >= description.length()) {
                lines.add(description.substring(position));
                break;
            }
            for (int i = 0; i <= size; i++) {
                if (i == size) {
                    lines.add(description.substring(position, newPos + 1));
                    position = newPos;
                    break;
                } else if (description.charAt(newPos - i) == ' ') {
                    lines.add(description.substring(position, newPos - i + 1));
                    position = newPos - i + 1;
                    break;
                }
            }
        }
        guiHeight = lines.size() * 10 + 54;
        x = (width - WIDTH) / 2;
        y = (height - guiHeight) / 2;
        addButton(new GuiButton(0, x + 4, y + guiHeight - 24, 60, 20, I18n.format("gui.yes")));
        addButton(new GuiButton(1, x + WIDTH - 64, y + guiHeight - 24, 60, 20, I18n.format("gui.no")));
    }

    @Override
    public void render(int mouseX, int mouseY, float partialTicks) {
        GuiUtils.drawContinuousTexturedBox(TEXTURE, x, y, 0, 0, WIDTH, guiHeight, 32, 32, 4, 4, 4, 4, 0);
        String str = I18n.format("gui.areYouSure");
        mc.fontRenderer.drawString(str, x + (WIDTH - mc.fontRenderer.getStringWidth(str)) / 2, y + 4, 0x404040);
        for (int i = 0; i < lines.size(); i++) {
            str = lines.get(i);
            mc.fontRenderer.drawString(str, x + 4, y + 18 + i * 10, 0x404040);
        }
        super.render(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == 0) yesAction.run();
        mc.displayGuiScreen(null);
    }

    public static void open(String description, Runnable yesAction) {
        Minecraft mc = Minecraft.getMinecraft();
        mc.displayGuiScreen(new SubScreenYesNo(mc.currentScreen, description, yesAction));
    }

}
