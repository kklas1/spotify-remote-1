package com.example.spotifyremote;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SpotifyRemoteClient implements ClientModInitializer {
	public static final Logger LOGGER = LoggerFactory.getLogger("spotifyremote");
	private static final String CATEGORY = "key.categories.spotifyremote";

	private static KeyBinding playPause;
	private static KeyBinding next;
	private static KeyBinding prev;

	@Override
	public void onInitializeClient() {
		playPause = KeyBindingHelper.registerKeyBinding(new KeyBinding(
			"key.spotifyremote.playpause", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_BACKSLASH, CATEGORY));
		next = KeyBindingHelper.registerKeyBinding(new KeyBinding(
			"key.spotifyremote.next", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_BRACKET, CATEGORY));
		prev = KeyBindingHelper.registerKeyBinding(new KeyBinding(
			"key.spotifyremote.prev", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_BRACKET, CATEGORY));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (playPause.wasPressed()) trigger(client, MediaControl.Action.PLAY_PAUSE, "Spotify: Play / Pause");
			while (next.wasPressed()) trigger(client, MediaControl.Action.NEXT, "Spotify: Next track");
			while (prev.wasPressed()) trigger(client, MediaControl.Action.PREVIOUS, "Spotify: Previous track");
		});
	}

	private static void trigger(MinecraftClient client, MediaControl.Action action, String message) {
		MediaControl.send(action);
		if (client.player != null) {
			client.player.sendMessage(Text.literal("§a" + message), true); // action bar
		}
	}
}
