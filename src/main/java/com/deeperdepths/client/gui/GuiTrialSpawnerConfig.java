package com.deeperdepths.client.gui;

import com.deeperdepths.client.gui.config.Option;
import com.deeperdepths.client.gui.config.Tab;
import com.deeperdepths.client.gui.config.Widget;
import com.deeperdepths.common.Constants;
import com.deeperdepths.common.blocks.tiles.TileTrialSpawner;
import com.deeperdepths.common.network.NetworkHandler;
import com.deeperdepths.common.network.SpawnerConfigMessage;
import com.google.common.collect.Lists;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.client.config.GuiUtils;

import java.io.IOException;
import java.util.List;

public class GuiTrialSpawnerConfig extends GuiScreen {

    public static final ResourceLocation TEXTURE = Constants.loc("textures/gui/config.png");

    protected static int WIDTH = 160;
    protected static int HEIGHT = 176;

    private final BlockPos pos;
    private final TileTrialSpawner.Config defaultConfig, defaultOminousConfig;
    private final TileTrialSpawner.Config config, ominousConfig;
    private final List<Widget> widgets = Lists.newArrayList();

    private boolean ominous = false;

    private GuiButton confirm, cancel, editEntities, editLootTables, copy, reset;

    protected int x;
    protected int y;

    public GuiTrialSpawnerConfig(BlockPos pos, TileTrialSpawner.Config config, TileTrialSpawner.Config ominousConfig) {
        this.pos = pos;
        defaultConfig = this.config = config;
        defaultOminousConfig = this.ominousConfig = ominousConfig;
    }

    @Override
    public void initGui() {
        x = (width - WIDTH) / 2;
        y = (height - HEIGHT) / 2;
        //tabs
        widgets.add(new Tab(this, x, y - 28,false));
        widgets.add(new Tab(this, x + 28, y - 28,true));
        //text options
        widgets.add(new Option(this, "gui.deeperdepths.trial_spawner.spawn_range", x + 5, y + 6, TileTrialSpawner.Config::getSpawnRange, TileTrialSpawner.Config::setSpawnRange));
        widgets.add(new Option(this, "gui.deeperdepths.trial_spawner.total_entities", x + 5, y + 24, TileTrialSpawner.Config::getTotalEntities, TileTrialSpawner.Config::setTotalEntities));
        widgets.add(new Option(this, "gui.deeperdepths.trial_spawner.per_player", x + 5, y + 42, TileTrialSpawner.Config::getTotalEntitiesPerPlayer, TileTrialSpawner.Config::setTotalEntitiesPerPlayer));
        widgets.add(new Option(this, "gui.deeperdepths.trial_spawner.simultaneous_entities", x + 5, y + 60, TileTrialSpawner.Config::getSimultaneousEntities, TileTrialSpawner.Config::setSimultaneousEntities));
        widgets.add(new Option(this, "gui.deeperdepths.trial_spawner.per_player", x + 5, y + 78, TileTrialSpawner.Config::getSimultaneousEntitiesPerPlayer, TileTrialSpawner.Config::setSimultaneousEntitiesPerPlayer));
        widgets.add(new Option(this, "gui.deeperdepths.trial_spawner.ticks_between_spawn", x + 5, y + 96, TileTrialSpawner.Config::getTicksBetweenSpawn, TileTrialSpawner.Config::setTicksBetweenSpawn));
        //button options
        editEntities = addButton(new GuiButton(0, x + WIDTH - 44, y + 112, 40, 20, I18n.format("gui.edit")));
        editLootTables = addButton(new GuiButton(1, x + WIDTH - 44, y + 132, 40, 20, I18n.format("gui.edit")));
        //copy / rest buttons
        copy = addButton(new GuiButton(2, x + 3, y + HEIGHT - 23, 60, 20, I18n.format("gui.copyFrom")));
        cancel = addButton(new GuiButton(3, x + WIDTH - 63, y + HEIGHT - 23, 60, 20, I18n.format("gui.reset")));
        //confirm / cancel buttons
        confirm = addButton(new GuiButton(4, x, y + HEIGHT, 80, 20, I18n.format("gui.confirm")));
        cancel = addButton(new GuiButton(5, x + WIDTH - 80, y + HEIGHT, 80, 20, I18n.format("gui.cancel")));
    }

    @Override
    public void updateScreen() {
        widgets.forEach(Widget::updateScreen);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        zLevel -= 2;
        drawDefaultBackground();
        zLevel += 2;
        GuiUtils.drawContinuousTexturedBox(TEXTURE, x, y, 0, 0, WIDTH, HEIGHT, 32, 32, 4, 4, 4, 4, 0);
        widgets.forEach(widget -> widget.render(mouseX, mouseY, partialTicks));
        super.drawScreen(mouseX, mouseY, partialTicks);
        mc.fontRenderer.drawString(I18n.format("gui.deeperdepths.trial_spawner.entities"), x + 5, y + 119, 0x404040);
        mc.fontRenderer.drawString(I18n.format("gui.deeperdepths.trial_spawner.loot_tables"), x + 5, y + 139, 0x404040);
        for (Widget widget : widgets) {
            if (!widget.isHovered(mouseX, mouseY)) continue;
            widget.renderTooltip(mouseX, mouseY);
            return;
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        for (Widget widget : widgets) widget.click(mouseX, mouseY, mouseButton);
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (!button.enabled) return;
        super.actionPerformed(button);
        switch (button.id) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                SubScreenYesNo.open(I18n.format("gui.deeperdepths.warning_copy_from", I18n.format("gui.deeperdepths.trial_spawner." +
                        (ominous ? "config" : "ominous_config"))), () -> getActiveConfig().readFromNBT(getInactiveConfig().writeToNBT()));
                break;
            case 3:
                SubScreenYesNo.open(I18n.format("gui.deeperdepths.warning_reset"), () -> getActiveConfig().readFromNBT(getDefault().writeToNBT()));
                break;
            case 4:
                mc.displayGuiScreen(null);
                NetworkHandler.network.sendToServer(new SpawnerConfigMessage(pos, config, ominousConfig));
                break;
            case 5:
                mc.displayGuiScreen(null);
                break;
        }
        if (button == copy) {

            return;
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        super.keyTyped(typedChar, keyCode);
        if (mc.currentScreen != this) return;
        for (Widget widget : widgets) widget.keyTyped(typedChar, keyCode);
    }

    public TileTrialSpawner.Config getActiveConfig() {
        return ominous ? ominousConfig : config;
    }

    public TileTrialSpawner.Config getInactiveConfig() {
        return ominous ? config : ominousConfig;
    }

    public TileTrialSpawner.Config getDefault() {
        return ominous ? defaultOminousConfig : defaultConfig;
    }

    public boolean isOminous() {
        return ominous;
    }

    public void setOminous(boolean ominous) {
        this.ominous = ominous;
        widgets.forEach(Widget::refresh);
    }

}
