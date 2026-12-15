package page.langeweile.ok_zoomer.fabric;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import page.langeweile.ok_zoomer.config.OkZoomerConfigManager;
import page.langeweile.ok_zoomer.events.*;
import page.langeweile.ok_zoomer.fabric.events.OpenScreenEvent;
import page.langeweile.ok_zoomer.fabric.events.RegisterCommands;
import page.langeweile.ok_zoomer.key_binds.ZoomKeyBinds;
import page.langeweile.ok_zoomer.fabric.utils.FabricZoomUtils;
import page.langeweile.ok_zoomer.utils.ZoomUtils;

// This class is responsible for registering the commands and packets
public class OkZoomerClientMod implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Initialize the config
		OkZoomerConfigManager.init();

		// Register all the key binds
		KeyBindingHelper.registerKeyBinding(ZoomKeyBinds.ZOOM_KEY);
		if (ZoomKeyBinds.areExtraKeyBindsEnabled()) {
			KeyBindingHelper.registerKeyBinding(ZoomKeyBinds.DECREASE_ZOOM_KEY);
			KeyBindingHelper.registerKeyBinding(ZoomKeyBinds.INCREASE_ZOOM_KEY);
			KeyBindingHelper.registerKeyBinding(ZoomKeyBinds.RESET_ZOOM_KEY);
		}

		// Register events without entrypoints aughhhhhhhh
		ClientTickEvents.START_CLIENT_TICK.register(ManageZoomEvent::startClientTick);
		ClientTickEvents.START_CLIENT_TICK.register(client -> ManageExtraKeysEvent.startClientTick());
		ClientLifecycleEvents.CLIENT_STARTED.register(client -> ApplyLoadOnceOptionsEvent.readyClient());
		ClientTickEvents.END_CLIENT_TICK.register(OpenScreenEvent::endClientTick);
		ClientCommandRegistrationCallback.EVENT.register(RegisterCommands::registerCommands);

		// Made Fabric-exclusive since (Neo)Forge doesn't have this problem
		ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
			if (OkZoomerConfigManager.CONFIG.tweaks.unbindConflictingKey.value()) {
				if (ZoomKeyBinds.ZOOM_KEY.isDefault()) {
					if (client.options.keySaveHotbarActivator.isDefault()) {
						ZoomUtils.LOGGER.info("[Ok Zoomer] The \"Save Hotbar Activator\" keybind was occupying C! Unbinding... This process won't be repeated until set manually in the config file.");
						client.options.keySaveHotbarActivator.setKey(InputConstants.UNKNOWN);
						client.options.save();
						KeyMapping.resetMapping();
					} else {
						ZoomUtils.LOGGER.info("[Ok Zoomer] No conflicts with the \"Save Hotbar Activator\" keybind were found!");
					}
				}

				OkZoomerConfigManager.CONFIG.tweaks.unbindConflictingKey.setValue(false, true);
			}
		});

		FabricZoomUtils.addInitialPredicates();
	}
}
