package com.nosoysun.vtmon.client.armor;

import com.cobblemon.mod.common.client.render.models.blockbench.ModelBone;
import com.cobblemon.mod.common.client.render.models.blockbench.ModelGeometry;
import com.cobblemon.mod.common.client.render.models.blockbench.TexturedModel;
import com.cobblemon.mod.common.client.render.models.blockbench.Cube;
import com.google.gson.Gson;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.ResourceLocation;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.List;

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
                for (ModelGeometry geometry : model.getGeometry()) {
                    for (ModelBone bone : geometry.getBones()) {
                        bone.setCubes(List.of());
                    }
                }
                ModelGeometry geometry = model.getGeometry().get(0);
                MeshDefinition mesh = new MeshDefinition();
                PartDefinition root = mesh.getRoot();
                Map<String, PartDefinition> parts = new java.util.HashMap<>();
                parts.put("root", root);
                for (ModelBone bone : geometry.getBones()) {
                    PartDefinition parent = parts.getOrDefault(bone.getParent(), root);
                    PartDefinition part = parent.addOrReplaceChild(
                            bone.getName(),
                            cubes(bone.getCubes()),
                            pose(bone.getPivot(), bone.getRotation())
                    );
                    parts.put(bone.getName(), part);
                }
                return LayerDefinition.create(
                        mesh,
                        geometry.getDescription().getTextureWidth(),
                        geometry.getDescription().getTextureHeight()
                );
            }
        } catch (Exception exception) {
            throw new IllegalStateException("Could not load the Keiridol skirt Bedrock model", exception);
        }
    }

    private static net.minecraft.client.model.geom.builders.CubeListBuilder cubes(
            java.util.List<Cube> cubes
    ) {
        net.minecraft.client.model.geom.builders.CubeListBuilder result =
                net.minecraft.client.model.geom.builders.CubeListBuilder.create();
        for (Cube cube : cubes) {
            java.util.List<Float> origin = cube.getOrigin();
            java.util.List<Float> size = cube.getSize();
            java.util.List<Integer> uv = cube.getUv();
            result.texOffs(uv.get(0), uv.get(1)).addBox(
                    origin.get(0), origin.get(1), origin.get(2),
                    size.get(0), size.get(1), size.get(2),
                    new net.minecraft.client.model.geom.builders.CubeDeformation(cube.getInflate() == null ? 0f : cube.getInflate())
            );
        }
        return result;
    }

    private static net.minecraft.client.model.geom.PartPose pose(
            java.util.List<Float> pivot,
            java.util.List<Float> rotation
    ) {
        return net.minecraft.client.model.geom.PartPose.offsetAndRotation(
                pivot.get(0), pivot.get(1), pivot.get(2),
                (float) Math.toRadians(rotation.get(0)),
                (float) Math.toRadians(rotation.get(1)),
                (float) Math.toRadians(rotation.get(2))
        );
    }
}
