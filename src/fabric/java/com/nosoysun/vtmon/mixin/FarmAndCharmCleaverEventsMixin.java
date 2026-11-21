package com.nosoysun.vtmon.mixin;

import dev.architectury.event.EventResult;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "net.satisfy.farm_and_charm.core.event.CleaverEvents", remap = false)
public abstract class FarmAndCharmCleaverEventsMixin {
	@Inject(method = "dropHead", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
	private static void vtmon$skipNullDamageSource(
			LivingEntity entity,
			DamageSource source,
			CallbackInfoReturnable<EventResult> callbackInfo
	) {
		if (source == null) {
			callbackInfo.setReturnValue(EventResult.pass());
		}
	}
}
