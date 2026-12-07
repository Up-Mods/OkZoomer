package page.langeweile.ok_zoomer.norge.events;

import net.minecraft.client.Minecraft;
import net.minecraft.commands.Commands;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.lifecycle.ClientStartedEvent;
import net.neoforged.neoforge.client.extensions.IKeyMappingExtension;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import page.langeweile.ok_zoomer.config.screen.OkZoomerConfigScreen;
import page.langeweile.ok_zoomer.events.ApplyLoadOnceOptionsEvent;
import page.langeweile.ok_zoomer.events.ManageExtraKeysEvent;
import page.langeweile.ok_zoomer.events.ManageZoomEvent;
import page.langeweile.ok_zoomer.key_binds.ZoomKeyBinds;

@EventBusSubscriber(value = Dist.CLIENT, modid = "ok_zoomer")
public class RegisterEvents {
	@SubscribeEvent
	public static void registerKeys(RegisterKeyMappingsEvent event) {
		((IKeyMappingExtension) ZoomKeyBinds.ZOOM_KEY).setKeyConflictContext(KeyConflictContext.IN_GAME);
		event.register(ZoomKeyBinds.ZOOM_KEY);
		if (ZoomKeyBinds.areExtraKeyBindsEnabled()) {
			((IKeyMappingExtension) ZoomKeyBinds.DECREASE_ZOOM_KEY).setKeyConflictContext(KeyConflictContext.IN_GAME);
			((IKeyMappingExtension) ZoomKeyBinds.INCREASE_ZOOM_KEY).setKeyConflictContext(KeyConflictContext.IN_GAME);
			((IKeyMappingExtension) ZoomKeyBinds.RESET_ZOOM_KEY).setKeyConflictContext(KeyConflictContext.IN_GAME);
			event.register(ZoomKeyBinds.DECREASE_ZOOM_KEY);
			event.register(ZoomKeyBinds.INCREASE_ZOOM_KEY);
			event.register(ZoomKeyBinds.RESET_ZOOM_KEY);
		}
	}

	@SubscribeEvent
	public static void onClientTick(ClientTickEvent.Pre event) {
		ManageZoomEvent.startClientTick(Minecraft.getInstance());
		ManageExtraKeysEvent.startClientTick();
	}

	@SubscribeEvent
	public static void onClientStarted(ClientStartedEvent event) {
		ApplyLoadOnceOptionsEvent.readyClient();
	}

	@SubscribeEvent
	public static void registerCommands(RegisterClientCommandsEvent event) {
		event.getDispatcher().register(
			Commands.literal("ok_zoomer").executes(ctx -> {
				Minecraft.getInstance().gui.setScreen(new OkZoomerConfigScreen(null));
				return 0;
			})
		);
	}
}
