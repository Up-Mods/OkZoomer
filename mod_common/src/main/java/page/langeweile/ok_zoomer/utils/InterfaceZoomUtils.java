package page.langeweile.ok_zoomer.utils;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import org.joml.Vector3f;
import page.langeweile.ok_zoomer.config.OkZoomerConfigManager;
import page.langeweile.ok_zoomer.zoom.Zoom;

public class InterfaceZoomUtils {
	private static float translation = 0.0F;
	private static float scale = 1.0F;

	public static void tick(DeltaTracker deltaTracker) {
		float fov = Zoom.getZoomCore().transitionMode().applyZoom(1.0F, deltaTracker.getGameTimeDeltaPartialTick(true));
		InterfaceZoomUtils.translation = 2.0F / ((1.0F / fov) - 1.0F);
		InterfaceZoomUtils.scale = 1.0F / fov;
	}

	public static void zoomInterface(GuiGraphics graphics, Runnable runnable) {
		graphics.pose().pushPose();
		graphics.pose().translate(-(graphics.guiWidth() / InterfaceZoomUtils.translation), -(graphics.guiHeight() / InterfaceZoomUtils.translation),  0.0F);
		graphics.pose().scale(InterfaceZoomUtils.scale, InterfaceZoomUtils.scale, 1.0F);
		runnable.run();
		graphics.pose().popPose();
	}

	// TODO - This assumes that the popped matrix is the interface zoom one, find a better way to do this!
	public static void breakoutInterface(GuiGraphics graphics, Runnable runnable) {
		if (OkZoomerConfigManager.CONFIG.appearance.persistentInterface.value() || !Zoom.getZoomCore().transitionMode().getActive()) {
			runnable.run();
		} else {
			graphics.pose().popPose();
			runnable.run();
			graphics.pose().pushPose();
			graphics.pose().translate(-(graphics.guiWidth() / InterfaceZoomUtils.translation), -(graphics.guiHeight() / InterfaceZoomUtils.translation), 0.0F);
			graphics.pose().scale(InterfaceZoomUtils.scale, InterfaceZoomUtils.scale, 1.0F);
		}
	}

	// Jesus christ...
	public static void breakoutWrappedInterface(GuiGraphics graphics, Runnable runnable) {
		if (OkZoomerConfigManager.CONFIG.appearance.persistentInterface.value() || !Zoom.getZoomCore().transitionMode().getActive()) {
			runnable.run();
		} else {
			var lastPose = graphics.pose().last().pose();
			graphics.pose().popPose();
			graphics.pose().popPose();
			graphics.pose().pushPose();
			graphics.pose().translate(0.0F, 0.0F, lastPose.getTranslation(new Vector3f()).z);
			runnable.run();
			graphics.pose().pushPose();
			graphics.pose().translate(-(graphics.guiWidth() / InterfaceZoomUtils.translation), -(graphics.guiHeight() / InterfaceZoomUtils.translation), 0.0F);
			graphics.pose().scale(InterfaceZoomUtils.scale, InterfaceZoomUtils.scale, 1.0F);
		}
	}
}
