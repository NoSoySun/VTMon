package com.nosoysun.vtmon.client.armor;

import com.nosoysun.vtmon.item.ModItems;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.util.Identifier;

public final class KeiridolSkirtArmorLayer extends FeatureRenderer<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> {
    private static final Identifier TEXTURE = Identifier.of("vtmon", "textures/models/armor/keiridol_skirt.png");
    private final KeiridolSkirtModel model;

    public KeiridolSkirtArmorLayer(PlayerEntityRenderer context, net.minecraft.client.model.ModelPart root) {
        super(context);
        this.model = new KeiridolSkirtModel(root);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light,
                       AbstractClientPlayerEntity player, float limbAngle, float limbDistance, float tickDelta,
                       float animationProgress, float headYaw, float headPitch) {
        if (!player.getEquippedStack(EquipmentSlot.LEGS).isOf(ModItems.KEIRIDOL_SKIRT)) {
            return;
        }

        getContextModel().copyStateTo(model);
        model.render(
                matrices,
                vertexConsumers.getBuffer(RenderLayer.getEntityCutoutNoCull(TEXTURE)),
                LightmapTextureManager.MAX_LIGHT_COORDINATE,
                OverlayTexture.DEFAULT_UV
        );
    }
}
