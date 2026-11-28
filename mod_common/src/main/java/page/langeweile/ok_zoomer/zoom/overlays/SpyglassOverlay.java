package page.langeweile.ok_zoomer.zoom.overlays;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import net.minecraft.util.CommonColors;
import net.minecraft.util.Mth;
import page.langeweile.ok_zoomer.zoom.transitions.EasedTransitionMode;

public class SpyglassOverlay implements Overlay {
	private final Identifier textureId;
	//private Minecraft minecraft;
	private float scale;
	private boolean active;

	public SpyglassOverlay(Identifier textureId) {
		this.textureId = textureId;
		this.scale = 0.5F;
		this.active = false;
		//this.minecraft = Minecraft.getInstance();
	}

	@Override
	public boolean getActive() {
		return this.active;
	}

	@Override
	public boolean cancelOverlayRendering() {
		return true;
	}

	// TODO - Consider whether a third-person view block tweak option is desirable
	@Override
	public void extractOverlay(GuiGraphicsExtractor graphics, float partialTicks, EasedTransitionMode transitionMode) {
		int guiWidth = graphics.guiWidth();
		int guiHeight = graphics.guiHeight();
		float smallerLength = (float) Math.min(guiWidth, guiHeight);
		float scaledSmallerLength = Math.min((float) guiWidth / smallerLength, (float) guiHeight / smallerLength) * scale;
		int width = Mth.floor(smallerLength * scaledSmallerLength);
		int height = Mth.floor(smallerLength * scaledSmallerLength);
		int x = (guiWidth - width) / 2;
		int y = (guiHeight - height) / 2;
		int borderX = x + width;
		int borderY = y + height;
		graphics.blit(GuiPipeline.TEXTURED, textureId, x, y, 0.0F, 0.0F, width, height, width, height);
		graphics.fill(GuiPipeline.DEFAULT, 0, borderY, guiWidth, guiHeight, CommonColors.BLACK);
		graphics.fill(GuiPipeline.DEFAULT, 0, 0, guiWidth, y, CommonColors.BLACK);
		graphics.fill(GuiPipeline.DEFAULT, 0, y, x, borderY, CommonColors.BLACK);
		graphics.fill(GuiPipeline.DEFAULT, borderX, y, guiWidth, borderY, CommonColors.BLACK);
	}

	@Override
	public void tick(boolean active, boolean transitionActive) {
		this.active = active;
	}

	@Override
	public void update(float delta) {
		if (!this.active) {
			this.scale = 0.5F;
		} else {
			this.scale = Mth.lerp(0.5F * delta, this.scale, 1.125F);
		}
	}
}
