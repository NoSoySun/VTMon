package com.nosoysun.vtmon.client.armor;

import com.cobblemon.mod.common.client.render.models.blockbench.ModelBone;
import com.cobblemon.mod.common.client.render.models.blockbench.ModelGeometry;
import com.cobblemon.mod.common.client.render.models.blockbench.TexturedModel;
import com.google.gson.Gson;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.ResourceLocation;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public final class KeiridolSkirtModel extends HumanoidModel<AbstractClientPlayer> {
    private static final String GEOMETRY_PATH = "/assets/vtmon/bedrock/armor/models/keiridol_skirt.geo.json";
    private static final Map<String, String> ARMOR_BONES = Map.ofEntries(
            Map.entry("bipedHead", "head"),
            Map.entry("armorHead", "armor_head"),
            Map.entry("bipedBody", "body"),
            Map.entry("armorBody", "jacket"),
            Map.entry("bipedRightArm", "right_arm"),
            Map.entry("armorRightArm", "right_sleeve"),
            Map.entry("bipedLeftArm", "left_arm"),
            Map.entry("armorLeftArm", "left_sleeve"),
            Map.entry("bipedRightLeg", "right_leg"),
            Map.entry("armorRightLeg", "right_pants"),
            Map.entry("armorRightBoot", "right_boot"),
            Map.entry("bipedLeftLeg", "left_leg"),
            Map.entry("armorLeftLeg", "left_pants"),
            Map.entry("armorLeftBoot", "left_boot")
    );

    public static final ModelLayerLocation MODEL_LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath("vtmon", "keiridol_skirt"),
            "main"
    );

    public KeiridolSkirtModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createLayerDefinition() {
        try (InputStream stream = KeiridolSkirtModel.class.getResourceAsStream(GEOMETRY_PATH)) {
            if (stream == null) {
                throw new IllegalStateException("Missing Bedrock geometry " + GEOMETRY_PATH);
            }

            try (Reader reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
                TexturedModel model = new Gson().fromJson(reader, TexturedModel.class);
                for (ModelGeometry geometry : model.getGeometry()) {
                    for (ModelBone bone : geometry.getBones()) {
                        bone.setName(ARMOR_BONES.getOrDefault(bone.getName(), bone.getName()));
                        if (bone.getParent() != null) {
                            bone.setParent(ARMOR_BONES.getOrDefault(bone.getParent(), bone.getParent()));
                        }
                    }
                }
                return model.create();
            }
        } catch (Exception exception) {
            throw new IllegalStateException("Could not load the Keiridol skirt Bedrock model", exception);
        }
    }
}
