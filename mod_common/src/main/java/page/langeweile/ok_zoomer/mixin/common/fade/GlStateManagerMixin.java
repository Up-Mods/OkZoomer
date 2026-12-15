package page.langeweile.ok_zoomer.mixin.common.fade;

import com.mojang.blaze3d.platform.GlStateManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import page.langeweile.ok_zoomer.utils.ZoomUtils;

@Mixin(GlStateManager.class)
public abstract class GlStateManagerMixin {
	@Inject(method = "_blendFuncSeparate", at = @At("TAIL"))
	private static void trackBlendFuncSeparate(int srcColor, int dstColor, int srcAlpha, int dstAlpha, CallbackInfo ci) {
		ZoomUtils.setBlendFuncDestColor(dstColor);
	}
}
