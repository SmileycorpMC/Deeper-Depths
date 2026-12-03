package com.deeperdepths.client.entity.warden;

import com.deeperdepths.common.Constants;
import com.deeperdepths.common.entities.EntityWarden;
import mod.azure.azurelib.render.entity.AzEntityRenderer;
import mod.azure.azurelib.render.entity.AzEntityRendererConfig;
import mod.azure.azurelib.render.layer.AzAutoGlowingLayer;
import mod.azure.azurelib.render.layer.AzEmissiveMapLayer;
import mod.azure.azurelib.render.vertex.RenderType;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;

import javax.annotation.Nullable;
import java.util.UUID;

public class WardenRenderer extends AzEntityRenderer<EntityWarden>
{
    private static final ResourceLocation MODEL = new ResourceLocation(Constants.MODID, "geo/warden.geo.json");
    private static final ResourceLocation TEX = new ResourceLocation(Constants.MODID, "textures/entities/warden/warden.png");
    private static final ResourceLocation EMISSIVE = new ResourceLocation(Constants.MODID, "textures/entities/warden/warden_e.png");
    private static final ResourceLocation HEART = new ResourceLocation(Constants.MODID, "textures/entities/warden/warden_heart.png");

    public WardenRenderer(RenderManager renderManager)
    {
        super(AzEntityRendererConfig.<EntityWarden>builder(MODEL, TEX).setAnimatorProvider(WardenEntityAnimator::new)
                .addRenderLayer(new AzEmissiveMapLayer<UUID, EntityWarden>().withTexture(EMISSIVE))
                .addRenderLayer(new AzAutoGlowingLayer<UUID, EntityWarden>(context -> {
                    EntityWarden warden = context.animatable();
                    int period = warden.getHeartbeatPeriod();

                    // ticks since the last beat, smoothed with partialTick
                    float t = (warden.ticksExisted % period) + context.partialTick();
                    float rise = 2;
                    float pulse;
                    if (t < rise) pulse = t / rise;
                    else
                    {
                        float fall = MathHelper.clamp((t - rise) / Math.max(1.0F, period - rise), 0.0F, 1.0F);
                        pulse = (1.0F - fall) * (1.0F - fall);
                    }

                    int alpha = Math.round(MathHelper.clamp(pulse, 0.0F, 1.0F) * 255F);
                    return (alpha << 24) | 0x00FFFFFF;
                }).withTexture(HEART))
                .setRenderType(RenderType.entityTranslucent(TEX)).setShadowRadius(0.9F).build(), renderManager);
    }

    @Nullable
    @Override
    protected ResourceLocation getEntityTexture(EntityWarden entity) { return TEX; }
}