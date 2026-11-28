package com.nosoysun.vtmon.item;

import com.nosoysun.vtmon.VTMon;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItemGroups {
	public static final DeferredRegister<CreativeModeTab> ITEM_GROUPS =
			DeferredRegister.create(Registries.CREATIVE_MODE_TAB, VTMon.MOD_ID);

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> VTMON_ITEMS =
			ITEM_GROUPS.register("vtmon_items", () -> CreativeModeTab.builder()
					.icon(() -> new ItemStack(ModItems.KEIRIDOLITE.get()))
					.title(Component.translatable("itemgroup.vtmon.vtmon_items"))
					.displayItems((displayContext, entries) -> {
						entries.accept(ModItems.BYOHMITE.get());
						entries.accept(ModItems.BYOHMITE_Z.get());
						entries.accept(ModItems.MEIKIUM_Z.get());
						entries.accept(ModItems.KEIRIDOLITE.get());
						entries.accept(ModItems.KEIRIDOL_SILK.get());
						entries.accept(ModItems.KRETSUNITE.get());
						entries.accept(ModItems.SCHLANGHITE.get());
						entries.accept(ModItems.SUNTHERITE.get());
						entries.accept(ModItems.NENEVAMPITE.get());
						entries.accept(ModItems.NENEBRISITE.get());
						entries.accept(ModItems.BRAWLONITE.get());
						entries.accept(ModItems.CRETAGITE.get());
						entries.accept(ModItems.LYLAZITE.get());
						entries.accept(ModItems.ZARINANJITE.get());
						entries.accept(ModItems.KURPERORITE.get());
						entries.accept(ModItems.OCHRE.get());
						entries.accept(ModItems.GEM_FOSSIL.get());
						entries.accept(ModItems.HORN_FOSSIL.get());
						entries.accept(ModItems.EMERALD_HELMET.get());
						entries.accept(ModItems.EMERALD_CHESTPLATE.get());
						entries.accept(ModItems.EMERALD_LEGGINGS.get());
						if (ModItems.KEIRIDOL_SKIRT != null) entries.accept(ModItems.KEIRIDOL_SKIRT.get());
						entries.accept(ModItems.EMERALD_BOOTS.get());
						entries.accept(ModItems.EMERALD_SWORD.get());
						if (ModItems.EMERALD_SPEAR != null) entries.accept(ModItems.EMERALD_SPEAR.get());
						if (ModItems.EMERALD_KNIFE != null) entries.accept(ModItems.EMERALD_KNIFE.get());
						entries.accept(ModItems.EMERALD_SHOVEL.get());
						entries.accept(ModItems.EMERALD_AXE.get());
						entries.accept(ModItems.EMERALD_PICKAXE.get());
						entries.accept(ModItems.EMERALD_HOE.get());
						entries.accept(ModItems.EMERALD_MACE.get());
						entries.accept(ModItems.CROWN.get());
						entries.accept(Items.CLOCK);
					}).build());

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> VTMON_BLOCKS =
			ITEM_GROUPS.register("vtmon_blocks", () -> CreativeModeTab.builder()
					.icon(() -> new ItemStack(ModItems.DISTORTED_SAND.get()))
					.title(Component.translatable("itemgroup.vtmon.vtmon_blocks"))
					.displayItems((displayContext, entries) -> BuiltInRegistries.ITEM.stream()
							.filter(item -> item instanceof BlockItem)
							.filter(item -> VTMon.MOD_ID.equals(BuiltInRegistries.ITEM.getKey(item).getNamespace()))
							.forEach(entries::accept))
					.build());

	public static void register(IEventBus modEventBus) {
		ITEM_GROUPS.register(modEventBus);
		VTMon.LOGGER.info("Registering Item Groups for " + VTMon.MOD_ID);
	}
}
