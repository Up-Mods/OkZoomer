package page.langeweile.ok_zoomer.zoom.overlays;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import page.langeweile.ok_zoomer.zoom.transitions.EasedTransitionMode;

public class VignetteOverlay implements Overlay {
	private final Identifier textureId;
	private boolean active;

	public VignetteOverlay(Identifier textureId) {
		this.textureId = textureId;
		this.active = false;
	}

	@Override
	public boolean getActive() {
		return this.active;
	}

	@Override
	public void extractOverlay(GuiGraphicsExtractor graphics, float partialTicks, EasedTransitionMode transitionMode) {
		float fade = transitionMode.getFade(partialTicks);
		int color = ARGB.colorFromFloat(1.0F, fade, fade, fade);
		graphics.blit(GuiPipeline.VIGNETTE, this.textureId, 0, 0, 0.0F, 0.0F, graphics.guiWidth(), graphics.guiHeight(), graphics.guiWidth(), graphics.guiHeight(), color);
	}

	@Override
	public void tick(boolean active, boolean transitionActive) {
		this.active = transitionActive;
	}
}
