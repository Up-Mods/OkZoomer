package page.langeweile.ok_zoomer.mixin.common;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import page.langeweile.ok_zoomer.config.OkZoomerConfigManager;
import page.langeweile.ok_zoomer.utils.ZoomUtils;
import page.langeweile.ok_zoomer.zoom.Zoom;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
	@Inject(method = "tick()V", at = @At("HEAD"))
	private void tickInstances(CallbackInfo info) {
		var zoomCore = Zoom.getZoomCore();
		boolean zooming = Zoom.isZooming();
		boolean transitionActive = zoomCore.transitionMode().getActive();

		if (zooming || transitionActive) {
			zoomCore.transitionMode().tick(zooming, zooming ? Zoom.getZoomDivisor() : 1.0F);
			transitionActive = zoomCore.transitionMode().getActive();

			if (zoomCore.mouseModifier() != null) {
				zoomCore.mouseModifier().tick(zooming, transitionActive);
			}

			if (zoomCore.overlay() != null) {
				zoomCore.overlay().tick(zooming, transitionActive);
			}
		}
	}

	// TODO - This affects the debug crosshair as well, make it not affect that!
	@ModifyReturnValue(method = "getFov", at = @At(value = "RETURN", ordinal = 1))
	private double modifyFov(double original, @Local(argsOnly = true) float partialTicks, @Local(argsOnly = true) boolean useFovSetting) {
		if (!Zoom.getZoomCore().transitionMode().getActive() || (!useFovSetting && !OkZoomerConfigManager.CONFIG.appearance.zoomHands.value())) {
			return original;
		} else {
			return Zoom.getZoomCore().transitionMode().applyZoom((float) original, partialTicks);
		}
	}

	@ModifyExpressionValue(method = "bobView", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;lerp(FFF)F"))
	private float modifyBob(float bob, @Local(argsOnly = true) float delta) {
		if (!Zoom.isZooming() || !OkZoomerConfigManager.CONFIG.appearance.reduceViewBobbing.value()) {
			return bob;
		} else {
			return Zoom.getZoomCore().transitionMode().applyZoom(bob, delta);
		}
	}

	@ModifyArg(
		method = "renderLevel",
		at = @At(
			value = "INVOKE",
			target = "Ljava/lang/Math;max(DD)D"
		),
		index = 1
	)
	private double modifyCullingFov(double original) {
		if (!ZoomUtils.hasSmartOcclusion() || !Zoom.isZooming()) {
			return original;
		} else {
			// Can't be arbitrarily small or else glitching can occur
			return 5.0D;
		}
	}
}
