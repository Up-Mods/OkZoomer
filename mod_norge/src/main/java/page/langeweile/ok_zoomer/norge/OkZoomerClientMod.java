package page.langeweile.ok_zoomer.norge;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import org.quiltmc.config.api.annotations.ConfigFieldAnnotationProcessor;
import page.langeweile.ok_zoomer.config.OkZoomerConfigManager;
import page.langeweile.ok_zoomer.config.metadata.DisplayInSeconds;
import page.langeweile.ok_zoomer.config.metadata.RangeSubset;
import page.langeweile.ok_zoomer.config.metadata.WidgetSize;
import page.langeweile.ok_zoomer.config.screen.OkZoomerConfigScreen;
import page.langeweile.ok_zoomer.norge.utils.NorgeZoomUtils;

@Mod(value = "ok_zoomer", dist = Dist.CLIENT)
public class OkZoomerClientMod {
	public OkZoomerClientMod(IEventBus bus, ModContainer mod) {
		ConfigFieldAnnotationProcessor.register(DisplayInSeconds.class, new DisplayInSeconds.Processor());
		ConfigFieldAnnotationProcessor.register(WidgetSize.class, new WidgetSize.Processor());
		ConfigFieldAnnotationProcessor.register(RangeSubset.class, new RangeSubset.Processor());

		OkZoomerConfigManager.init();

		mod.registerExtensionPoint(IConfigScreenFactory.class, ((_, screen) -> new OkZoomerConfigScreen(screen)));

		NorgeZoomUtils.addInitialPredicates();
	}
}
