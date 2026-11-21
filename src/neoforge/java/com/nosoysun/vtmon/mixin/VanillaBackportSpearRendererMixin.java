package com.nosoysun.vtmon.mixin;

import com.nosoysun.vtmon.VTMon;
import com.nosoysun.vtmon.item.ModItems;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Pseudo
@Mixin(targets = "com.blackgear.vanillabackport.client.level.renderer.item.SpearRenderer", remap = false)
public abstract class VanillaBackportSpearRendererMixin {
	@Shadow @Final @Mutable public static Set<?> SPEARS;
	@Shadow @Final @Mutable private static Map<?, ?> SPEAR_MODELS;

	@Inject(method = "<clinit>", at = @At("TAIL"), remap = false, require = 0)
	private static void vtmon$registerEmeraldSpearModel(CallbackInfo callbackInfo) {
		if (ModItems.EMERALD_SPEAR == null) return;

		Set<Object> spears = new HashSet<>(SPEARS);
		spears.add(ModItems.EMERALD_SPEAR.get());
		SPEARS = Set.copyOf(spears);

		@SuppressWarnings("unchecked")
		Map<Object, Object> models = (Map<Object, Object>) (Map<?, ?>) SPEAR_MODELS;
		ResourceLocation modelId = ResourceLocation.fromNamespaceAndPath(VTMon.MOD_ID, "emerald_spear_in_hand");
		models.put(ModItems.EMERALD_SPEAR.get(), new ModelResourceLocation(modelId, "inventory"));
	}
}
