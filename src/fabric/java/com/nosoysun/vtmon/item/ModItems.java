package com.nosoysun.vtmon.item;

import com.github.yajatkaul.mega_showdown.components.MegaShowdownDataComponents;
import com.nosoysun.vtmon.VTMon;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.*;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
      // Solo si necesitas buscar por ID

import java.util.List;

public class ModItems {

    // =========================
    // 🔥 SHOWDOWN ITEMS
    // =========================

    public static final Item BYOHMITE = registerItem(
            "byohmite",
            new Item(new Item.Settings()
                    .rarity(Rarity.UNCOMMON)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "mega")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon","byohmite"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.byohmite.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item BYOHMITE_Z = registerItem(
            "byohmite_z",
            new Item(new Item.Settings()
                    .rarity(Rarity.RARE)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "mega")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon","byohmite_z"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.byohmite_z.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }

                @Override
                public boolean hasGlint(ItemStack stack) {
                                        MinecraftClient client = MinecraftClient.getInstance();
                                        return client.world != null && client.world.isNight();
                }
            }
    );

    public static final Item KEIRIDOLITE = registerItem(
            "keiridolite",
            new Item(new Item.Settings()
                    .rarity(Rarity.UNCOMMON)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "mega")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon","keiridolite"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.keiridolite.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item KEIRIDOL_SILK = registerItem(
            "keiridol_silk",
            new Item(new Item.Settings().rarity(Rarity.UNCOMMON)) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.keiridol_silk.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item KRETSUNITE = registerItem(
            "kretsunite",
            new Item(new Item.Settings()
                    .rarity(Rarity.UNCOMMON)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "mega")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon", "kretsunite"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.kretsunite.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item CROWN = registerItem(
            "crown",
            new Item(new Item.Settings()
                    .rarity(Rarity.EPIC)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "showdown_item")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon","crown"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.crown.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item SCHLANGHITE = registerItem(
            "schlanghite",
            new Item(new Item.Settings()
                    .rarity(Rarity.EPIC)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "mega")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon","schlanghite"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.schlanghite.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }

                @Override
                public boolean hasGlint(ItemStack stack) {
                    return true;
                }
            }
    );

    public static final Item SUNTHERITE = registerItem(
            "suntherite",
            new Item(new Item.Settings()
                    .rarity(Rarity.UNCOMMON)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "mega")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon","suntherite"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.suntherite.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item NENEVAMPITE = registerItem(
            "nenevampite",
            new Item(new Item.Settings()
                    .rarity(Rarity.UNCOMMON)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "mega")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon", "nenevampite"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.nenevampite.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item NENEBRISITE = registerItem(
            "nenebrisite",
            new Item(new Item.Settings()
                    .rarity(Rarity.UNCOMMON)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "mega")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon", "nenebrisite"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.nenebrisite.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item BRAWLONITE = registerItem(
            "brawlonite",
            new Item(new Item.Settings()
                    .rarity(Rarity.UNCOMMON)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "mega")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon", "brawlonite"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.brawlonite.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item CRETAGITE = registerItem(
            "cretagite",
            new Item(new Item.Settings()
                    .rarity(Rarity.UNCOMMON)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "mega")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon", "cretagite"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.cretagite.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item LYLAZITE = registerItem(
            "lylazite",
            new Item(new Item.Settings()
                    .rarity(Rarity.UNCOMMON)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "mega")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon", "lylazite"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.lylazite.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item ZARINANJITE = registerItem(
            "zarinanjite",
            new Item(new Item.Settings()
                    .rarity(Rarity.UNCOMMON)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "mega")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon", "zarinanjite"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.zarinanjite.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item KURPERORITE = registerItem(
            "kurperorite",
            new Item(new Item.Settings()
                    .rarity(Rarity.UNCOMMON)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "mega")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon", "kurperorite"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.kurperorite.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item OCHRE = registerItem("ochre", new Item(new Item.Settings()));

    public static final Item MEIKIUM_Z = registerItem(
            "meikium_z",
            new Item(new Item.Settings()
                    .rarity(Rarity.UNCOMMON)
                    .component(MegaShowdownDataComponents.REGISTRY_TYPE_COMPONENT.get(), "z_crystal_item")
                    .component(MegaShowdownDataComponents.RESOURCE_LOCATION_COMPONENT.get(), Identifier.of("vtmon","meikium_z"))
            ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.meikium_z.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );



    // =========================
    // ⚔️ ARMOR & TOOLS
    // =========================

    public static final Item EMERALD_HELMET = registerItem(
            "emerald_helmet",
            new ArmorItem(ModArmorMaterials.EMERALD_ARMOR_MATERIAL,
                    ArmorItem.Type.HELMET,
                    new Item.Settings().rarity(Rarity.RARE).maxDamage(ArmorItem.Type.HELMET.getMaxDamage(35)))
    );

    public static final Item EMERALD_CHESTPLATE = registerItem(
            "emerald_chestplate",
            new ArmorItem(ModArmorMaterials.EMERALD_ARMOR_MATERIAL,
                    ArmorItem.Type.CHESTPLATE,
                    new Item.Settings().rarity(Rarity.RARE).maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(35)))
    );

    public static final Item EMERALD_LEGGINGS = registerItem(
            "emerald_leggings",
            new ArmorItem(ModArmorMaterials.EMERALD_ARMOR_MATERIAL,
                    ArmorItem.Type.LEGGINGS,
                    new Item.Settings().rarity(Rarity.EPIC).maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(35)))
    );

    public static final Item KEIRIDOL_SKIRT = registerKeiridolSkirtIfAvailable();

    public static final Item EMERALD_BOOTS = registerItem(
            "emerald_boots",
            new ArmorItem(ModArmorMaterials.EMERALD_ARMOR_MATERIAL,
                    ArmorItem.Type.BOOTS,
                    new Item.Settings().rarity(Rarity.RARE)
                            .maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(35)))
    );

    public static final Item EMERALD_SWORD = registerItem(
            "emerald_sword",
            new SwordItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .rarity(Rarity.EPIC)
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials.EMERALD, 3, 1.2F))) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.emerald_sword.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item EMERALD_SPEAR = registerEmeraldSpearIfAvailable();

    public static final Item EMERALD_KNIFE = registerEmeraldKnifeIfAvailable();

    public static final Item EMERALD_PICKAXE = registerItem(
            "emerald_pickaxe",
            new PickaxeItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .rarity(Rarity.RARE)
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterials.EMERALD, 1.0F, 1.4f)))
    );

    public static final Item EMERALD_SHOVEL = registerItem(
            "emerald_shovel",
            new ShovelItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .rarity(Rarity.RARE)
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterials.EMERALD, 1.5f, 1.5f)))
    );

    public static final Item EMERALD_AXE = registerItem(
            "emerald_axe",
            new AxeItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .rarity(Rarity.RARE)
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterials.EMERALD, 5.0F, 1.5f)))
    );

    public static final Item EMERALD_HOE = registerItem(
            "emerald_hoe",
            new HoeItem(ModToolMaterials.EMERALD, new Item.Settings()
                    .rarity(Rarity.RARE)
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterials.EMERALD, 3.0F, 0.0F))) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.emerald_hoe.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

    public static final Item EMERALD_MACE = registerItem("emerald_mace", new MaceItem(new Item.Settings()
            .rarity(Rarity.EPIC)
            .maxDamage(1000)
            .fireproof()
            .component(DataComponentTypes.TOOL, MaceItem.createToolComponent())

            // ←←← ESTO HACE QUE SE REFLEJE EL DAÑO EN EL TOOLTIP
            .attributeModifiers(createEmeraldMaceAttributes())

    ) {
        @Override
        public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
            tooltip.add(Text.translatable("tooltip.vtmon.emerald_mace.tooltip").formatted(Formatting.ITALIC));
            super.appendTooltip(stack, context, tooltip, type);
        }
    });

    private static AttributeModifiersComponent createEmeraldMaceAttributes() {
        return new AttributeModifiersComponent(
                List.of(
                        // Daño de ataque
                        new AttributeModifiersComponent.Entry(
                                EntityAttributes.GENERIC_ATTACK_DAMAGE,
                                new EntityAttributeModifier(
                                        Item.BASE_ATTACK_DAMAGE_MODIFIER_ID,
                                        11.0,                                   // ←←← CAMBIA AQUÍ
                                        EntityAttributeModifier.Operation.ADD_VALUE
                                ),
                                AttributeModifierSlot.MAINHAND
                        ),
                        // Velocidad de ataque (mantenemos 0.6 como la mace vanilla)
                        new AttributeModifiersComponent.Entry(
                                EntityAttributes.GENERIC_ATTACK_SPEED,
                                new EntityAttributeModifier(
                                        Item.BASE_ATTACK_SPEED_MODIFIER_ID,
                                        -1.7F,
                                        EntityAttributeModifier.Operation.ADD_VALUE
                                ),
                                AttributeModifierSlot.MAINHAND
                        )
                ),
                true  // mostrar en el tooltip
        );
    }

    /* =========================
       ==        ITEMS        ==
       ========================= */

       public static final Item GEM_FOSSIL = registerItem(
            "gem_fossil",
            new Item(new Item.Settings()
                    .rarity(Rarity.EPIC)
                    ) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
                    tooltip.add(Text.translatable("tooltip.vtmon.gem_fossil.tooltip"));
                    super.appendTooltip(stack, context, tooltip, type);
                }
            }
    );

       public static final Item HORN_FOSSIL = registerItem(
            "horn_fossil",
            new Item(new Item.Settings().rarity(Rarity.UNCOMMON))
    );

    // =========================
    // 🧩 REGISTRO
    // =========================

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(VTMon.MOD_ID, name), item);
    }

    private static Item registerEmeraldKnifeIfAvailable() {
        if (!FabricLoader.getInstance().isModLoaded("farmersdelight")) {
            return null;
        }

        return registerItem(
                "emerald_knife",
                new SwordItem(ModToolMaterials.EMERALD, new Item.Settings()
                        .rarity(Rarity.RARE)
                        .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials.EMERALD, 3, 1.2F)))
        );
    }

    private static Item registerKeiridolSkirtIfAvailable() {
        if (!FabricLoader.getInstance().isModLoaded("cobblemonarmory")) {
            return null;
        }

        return registerItem(
                "keiridol_skirt",
                new ArmorItem(ModArmorMaterials.KEIRIDOL_SILK_ARMOR_MATERIAL,
                        ArmorItem.Type.LEGGINGS,
                        new Item.Settings().rarity(Rarity.EPIC)
                                .maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(35)))
        );
    }

    private static Item registerEmeraldSpearIfAvailable() {
        if (!FabricLoader.getInstance().isModLoaded("vanillabackport")) {
            return null;
        }

        try {
            Class<?> spearItemClass = Class.forName(
                    "com.blackgear.vanillabackport.common.level.items.spear.SpearItem");
            Item.Settings settings = new Item.Settings().rarity(Rarity.EPIC);

            for (java.lang.reflect.Constructor<?> constructor : spearItemClass.getConstructors()) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                if (parameterTypes.length != 11
                        || !parameterTypes[0].isInstance(ModToolMaterials.EMERALD)
                        || !parameterTypes[10].isInstance(settings)) {
                    continue;
                }

                boolean hasSpearParameters = true;
                for (int i = 1; i <= 9; i++) {
                    if (parameterTypes[i] != float.class) {
                        hasSpearParameters = false;
                        break;
                    }
                }
                if (!hasSpearParameters) {
                    continue;
                }

                Item spear = (Item) constructor.newInstance(new Object[]{
                        ModToolMaterials.EMERALD,
                        1.05F, 1.075F, 0.5F,
                        3.0F, 7.5F, 6.5F, 5.1F, 10.0F, 4.6F,
                        settings
                });
                return registerItem("emerald_spear", spear);
            }

            throw new NoSuchMethodException("Vanilla Backport SpearItem constructor was not found");
        } catch (ReflectiveOperationException | LinkageError | ClassCastException exception) {
            VTMon.LOGGER.warn("Vanilla Backport is present, but its spear API is unavailable; Emerald Spear was not registered.", exception);
        }
        return null;
    }

    public static void registerModItems() {

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(EMERALD_AXE);
            entries.add(EMERALD_PICKAXE);
            entries.add(EMERALD_SHOVEL);
            entries.add(EMERALD_HOE);
            if (EMERALD_KNIFE != null) entries.add(EMERALD_KNIFE);
            if (EMERALD_SPEAR != null) entries.add(EMERALD_SPEAR);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(EMERALD_SWORD);
            if (EMERALD_SPEAR != null) entries.add(EMERALD_SPEAR);
            if (EMERALD_KNIFE != null) entries.add(EMERALD_KNIFE);
            entries.add(EMERALD_AXE);
            entries.add(EMERALD_MACE);
            entries.add(EMERALD_HELMET);
            entries.add(EMERALD_CHESTPLATE);
            entries.add(EMERALD_LEGGINGS);
            if (KEIRIDOL_SKIRT != null) entries.add(KEIRIDOL_SKIRT);
            entries.add(EMERALD_BOOTS);
        });

        VTMon.LOGGER.info("Registering Mod Items for " + VTMon.MOD_ID);
    }
}
