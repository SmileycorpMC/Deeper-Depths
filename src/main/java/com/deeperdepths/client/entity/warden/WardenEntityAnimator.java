package com.deeperdepths.client.entity.warden;

import com.deeperdepths.common.Constants;
import com.deeperdepths.common.entities.EntityWarden;
import mod.azure.azurelib.animation.blend.AzBlendSpace1D;
import mod.azure.azurelib.animation.controller.AzAnimationController;
import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.controller.AzBlendMode;
import mod.azure.azurelib.animation.dispatch.command.AzCommand;
import mod.azure.azurelib.animation.impl.AzEntityAnimator;
import mod.azure.azurelib.animation.play_behavior.AzPlayBehaviors;
import mod.azure.azurelib.animation.pose.AzPoseModifierRegistry;
import mod.azure.azurelib.animation.pose.AzPoseModifiers;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

import javax.annotation.Nonnull;

import static joptsimple.internal.Strings.EMPTY;

public class WardenEntityAnimator extends AzEntityAnimator<EntityWarden>
{
    private static final ResourceLocation ANIMATIONS = new ResourceLocation(Constants.MODID, "animations/warden.animation.json");

    private static final String NONE = "";
    private AzAnimationController<EntityWarden> action;
    private String playing = NONE;
    private int attackUntil;
    private boolean wasSwinging;

    public WardenEntityAnimator() {}

    @Override
    public void registerControllers(AzAnimationControllerContainer<EntityWarden> container)
    {
        AzBlendSpace1D.builder(this, "locomotion")
                .input((entity, partialTicks) -> speed(entity))
                .sample(0.0D, "idle")
                .sample(1.0D, "walking")
                .sample(5.0D, "run_wip2")
                .smoothing(5.0D)
                .build()
                .addTo(container);
        action = AzAnimationController.builder(this, "action").build();
        container.add(action);
        action = AzAnimationController.builder(this, "sense").setBlendMode(AzBlendMode.ADDITIVE).build();
        container.add(action);
    }

    public static double speed(Entity entity)
    {
        double dx = entity.posX - entity.prevPosX;
        double dz = entity.posZ - entity.prevPosZ;
        return Math.sqrt(dx * dx + dz * dz) * 20.0D;
    }

    @Override
    protected void registerPoseModifiers(AzPoseModifierRegistry<EntityWarden> modifiers)
    {
        // The rig faces north with AzureLib's internal axes, so both look axes are flipped to turn the right way.
        modifiers.add("look", AzPoseModifiers.<EntityWarden>headLook("head").limits(50.0F, 35.0F).invertYaw().invertPitch()).priority(0);
    }


    @Override
    public @Nonnull ResourceLocation getAnimationLocation(EntityWarden animatable) { return ANIMATIONS; }
}