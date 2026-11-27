package com.nosoysun.vtmon.client.armor;

import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.render.entity.PlayerEntityRenderer;

public final class KeiridolSkirtClient {
    private KeiridolSkirtClient() {
    }

    public static void register() {
        EntityModelLayerRegistry.registerModelLayer(
                KeiridolSkirtModel.MODEL_LAYER,
                KeiridolSkirtModel::getTexturedModelData
        );

        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer instanceof PlayerEntityRenderer playerRenderer) {
                helper.register(new KeiridolSkirtArmorLayer(
                        playerRenderer,
                        context.getPart(KeiridolSkirtModel.MODEL_LAYER)
                ));
            }
        });
    }
}
