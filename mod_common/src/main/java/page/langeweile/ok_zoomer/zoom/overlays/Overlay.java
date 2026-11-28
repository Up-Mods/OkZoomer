package page.langeweile.ok_zoomer.zoom.overlays;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import page.langeweile.ok_zoomer.zoom.transitions.EasedTransitionMode;

public interface Overlay {
	boolean getActive();

	default boolean cancelOverlayRendering() { return false; }

	void extractOverlay(GuiGraphicsExtractor graphics, float partialTicks, EasedTransitionMode transitionMode);

	void tick(boolean active, boolean transitionActive);

	default void update(float delta) {}
}
