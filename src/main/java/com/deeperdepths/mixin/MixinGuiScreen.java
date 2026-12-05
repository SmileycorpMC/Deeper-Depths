package com.deeperdepths.mixin;

import com.deeperdepths.client.gui.GuiSubscreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiScreen.class)
public class MixinGuiScreen {

    @Shadow public Minecraft mc;

    //bad
    @Inject(at = @At("HEAD"), method = "drawDefaultBackground", cancellable = true)
    public void deeperdepths$drawDefaultBackground(CallbackInfo callback) {
        GuiScreen screen = mc.currentScreen;
        if (screen instanceof GuiSubscreen && screen != (Object) this) callback.cancel();
    }

}
