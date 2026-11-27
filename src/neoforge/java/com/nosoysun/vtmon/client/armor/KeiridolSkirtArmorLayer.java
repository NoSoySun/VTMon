package com.nosoysun.vtmon.client.armor;

import com.nosoysun.vtmon.item.ModItems;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import com.mojang.blaze3d.vertex.PoseStack;

public final class KeiridolSkirtArmorLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "vtmon", "textures/models/armor/keiridol_skirt.png");
    private final KeiridolSkirtModel model;

    public KeiridolSkirtArmorLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent,
                                   net.minecraft.client.model.geom.ModelPart root) {
        super(parent);
        this.model = new KeiridolSkirtModel(root);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight,
                       AbstractClientPlayer player, float limbSwing, float limbSwingAmount, float partialTick,
                       float ageInTicks, float netHeadYaw, float headPitch) {
        if (!player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.KEIRIDOL_SKIRT.get())) {
            return;
        }

        getParentModel().copyPropertiesTo(model);
        model.renderToBuffer(
                poseStack,
                bufferSource.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)),
                0xF000F0,
                OverlayTexture.NO_OVERLAY
        );
    }
}
