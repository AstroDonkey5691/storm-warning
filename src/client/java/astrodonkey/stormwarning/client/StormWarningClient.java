package astrodonkey.stormwarning.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;

public class StormWarningClient implements ClientModInitializer {
	private boolean wasThundering = false;
	private ModConfig config;

	@Override
	public void onInitializeClient() {
		config = ModConfig.load();

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			boolean thundering = client.level != null
					&& client.level.isRaining()
					&& client.level.isThundering();

			if (thundering && !wasThundering && client.player !=null) {
				send(config.startMessage);
			} else if (!thundering && wasThundering ) {
				send(config.stopMessage);
			}
			wasThundering = thundering;
		});
	}

	private void send(String message) {
		Minecraft client = Minecraft.getInstance();
		if (client.player == null) return;

		switch (config.messageType) {
			case "actionbar" ->
				client.player.sendOverlayMessage(Component.literal(message));
			case "title" ->
				client.gui.hud.setTitle(Component.literal(message));
            default ->
				client.player.sendSystemMessage(Component.literal(message));
		}
	}
}