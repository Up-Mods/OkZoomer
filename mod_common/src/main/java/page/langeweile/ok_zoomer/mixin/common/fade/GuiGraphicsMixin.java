package page.langeweile.ok_zoomer.mixin.common.fade;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.platform.GlStateManager;import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import page.langeweile.ok_zoomer.utils.ZoomUtils;

@Mixin(GuiGraphics.class)
public abstract class GuiGraphicsMixin {
	@Shadow
	abstract void innerBlit(ResourceLocation id, int x0, int y0, int x1, int y1, int z, float u0, float u1, float v0, float v1, float r, float g, float b, float a);

	@WrapMethod(method = "innerBlit(Lnet/minecraft/resources/ResourceLocation;IIIIIFFFF)V")
	private void addFade(ResourceLocation id, int x0, int y0, int x1, int y1, int z, float u0, float u1, float v0, float v1, Operation<Void> original) {
		if (ZoomUtils.getFadeModifier() != null) {
			float fade = ZoomUtils.getFadeModifier();
			// TODO - Verify that this is actually correct???
			if (ZoomUtils.getBlendFuncDestColor() == GlStateManager.DestFactor.ONE_MINUS_SRC_COLOR.value) {
				this.innerBlit(id, x0, y0, x1, y1, z, u0, u1, v0, v1, fade, fade, fade, 1.0F);
			} else {
				this.innerBlit(id, x0, y0, x1, y1, z, u0, u1, v0, v1, 1.0F, 1.0F, 1.0F, fade);
			}
		} else {
			original.call(id, x0, y0, x1, y1, z, u0, u1, v0, v1);
		}
	}
}
