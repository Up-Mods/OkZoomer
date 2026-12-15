package page.langeweile.ok_zoomer.mixin.common.distance;

import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import page.langeweile.ok_zoomer.config.OkZoomerConfigManager;
import page.langeweile.ok_zoomer.utils.ZoomUtils;
import page.langeweile.ok_zoomer.zoom.Zoom;

// Method that is compatible with Sodium (without LevelRenderer changes)
@Mixin(Entity.class)
public abstract class EntityMixin {
	@ModifyVariable(method = "setViewScale", at = @At("HEAD"), argsOnly = true)
	private static double modifyViewScale(double d) {
		if (!ZoomUtils.canSeeDistantEntities() || !Zoom.getZoomCore().transitionMode().getActive()) {
			return d;
		} else {
			return d * (1.0 + ((double) ZoomUtils.zoomStep / OkZoomerConfigManager.CONFIG.zoomScrolling.scrollResolution.value()));
		}
	}
}
