package com.ruisu.guimod.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import com.ruisu.guimod.hud.ClickTracker;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Vanilla calls {@code KeyMapping.click} once per press of a bound key or mouse button, only while no menu is open.
 * That's exactly the set of clicks a CPS counter should see.
 */
@Mixin(KeyMapping.class)
public class KeyMappingMixin {
	@Inject(method = "click", at = @At("HEAD"))
	private static void ruisusgui$countClick(InputConstants.Key key, CallbackInfo ci) {
		ClickTracker.onPress(key);
	}
}
