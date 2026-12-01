package com.deeperdepths.client.gui.config;

import com.deeperdepths.client.gui.GuiTrialSpawnerConfig;
import com.deeperdepths.common.blocks.tiles.TileTrialSpawner;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ChatAllowedCharacters;

import java.io.IOException;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class Option extends Widget {

    private final GuiTrialSpawnerConfig parent;
    private final String translationKey;
    private final GuiTextField text;
    private final FontRenderer font;
    private final Function<TileTrialSpawner.Config, Integer> getter;
    private final BiConsumer<TileTrialSpawner.Config, Integer> setter;

    public Option(GuiTrialSpawnerConfig parent, String translationKey, int x, int y, Function<TileTrialSpawner.Config, Integer> getter, BiConsumer<TileTrialSpawner.Config, Integer> setter) {
        super(x, y, 150, 20);
        this.parent = parent;
        this.font = parent.mc.fontRenderer;
        this.translationKey = translationKey;
        this.getter = getter;
        this.setter = setter;
        text = new GuiTextField(2, font, x + 118, y, 32, 14);
        text.setMaxStringLength(4);
        refresh();
    }

    @Override
    public void updateScreen() {
       text.updateCursorCounter();
    }

    @Override
    public void render(int mouseX, int mouseY, float partialTicks) {
        font.drawString(I18n.format(translationKey), x, y + 3, 0x404040);
        text.drawTextBox();
    }

    @Override
    public void click(int mouseX, int mouseY, int mouseButton) {
        text.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public void keyTyped(char typedChar, int keyCode) throws IOException {
        if (!text.isFocused() || (ChatAllowedCharacters.isAllowedCharacter(typedChar) &! Character.isDigit(typedChar))) return;
        text.textboxKeyTyped(typedChar, keyCode);
        String str = text.getText();
        setter.accept(parent.getActiveConfig(), str.isEmpty() ? 0 : Integer.parseInt(str));
    }

    @Override
    public void refresh() {
        text.setText(String.valueOf(getter.apply(parent.getActiveConfig())));
    }

}
