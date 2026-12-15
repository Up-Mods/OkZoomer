package page.langeweile.ok_zoomer.mixin.common.fade;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import page.langeweile.ok_zoomer.utils.ZoomUtils;

@Mixin(RenderSystem.class)
public abstract class RenderSystemMixin {
	@Inject(method = "blendFunc(Lcom/mojang/blaze3d/platform/GlStateManager$SourceFactor;Lcom/mojang/blaze3d/platform/GlStateManager$DestFactor;)V", at = @At("TAIL"))
	private static void trackBlendFunc(GlStateManager.SourceFactor sourceFactor, GlStateManager.DestFactor destFactor, CallbackInfo ci) {
		ZoomUtils.setBlendFuncDestColor(destFactor.value);
	}

	@Inject(method = "blendFunc(II)V", at = @At("TAIL"))
	private static void trackBlendFuncSeparate(int srcColor, int dstColor, CallbackInfo ci) {
		ZoomUtils.setBlendFuncDestColor(dstColor);
	}

	@Inject(method = "blendFuncSeparate(Lcom/mojang/blaze3d/platform/GlStateManager$SourceFactor;Lcom/mojang/blaze3d/platform/GlStateManager$DestFactor;Lcom/mojang/blaze3d/platform/GlStateManager$SourceFactor;Lcom/mojang/blaze3d/platform/GlStateManager$DestFactor;)V", at = @At("TAIL"))
	private static void trackBlendFuncSeparate(GlStateManager.SourceFactor sourceFactor, GlStateManager.DestFactor destFactor, GlStateManager.SourceFactor sourceFactor2, GlStateManager.DestFactor destFactor2, CallbackInfo ci) {
		ZoomUtils.setBlendFuncDestColor(destFactor.value);
	}

	@Inject(method = "blendFuncSeparate(IIII)V", at = @At("TAIL"))
	private static void trackBlendFuncSeparate(int srcColor, int dstColor, int srcAlpha, int dstAlpha, CallbackInfo ci) {
		ZoomUtils.setBlendFuncDestColor(dstColor);
	}
}
