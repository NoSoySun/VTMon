package com.nosoysun.vtmon.client.armor;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public final class KeiridolSkirtClient {
    private KeiridolSkirtClient() {
    }

    public static void registerLayerDefinition(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(KeiridolSkirtModel.MODEL_LAYER, KeiridolSkirtModel::createLayerDefinition);
    }

    public static void addPlayerLayers(EntityRenderersEvent.AddLayers event) {
        for (PlayerSkin.Model model : event.getSkins()) {
            PlayerRenderer renderer = event.getSkin(model);
            if (renderer == null) {
                continue;
            }

            ModelPart root = Minecraft.getInstance().getEntityModels().bakeLayer(KeiridolSkirtModel.MODEL_LAYER);
            renderer.addLayer(new KeiridolSkirtArmorLayer(renderer, root));
        }
    }
}
