package ffsb.client;

import com.mojang.authlib.minecraft.client.MinecraftClient;
import ffsb.client.command.Command;
import ffsb.client.config.ConfigManager;
import ffsb.client.feature.Manager;
import ffsb.client.feature.features.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

public class FFSBClient implements ClientModInitializer {
	public static Minecraft MC = Minecraft.getInstance();
	@Override
	public void onInitializeClient() {
		//Keybinds.register();

		Manager.register(Freelook.INSTANCE);
		Manager.register(AntiScroll.INSTANCE);
		Manager.register(Antiblind.INSTANCE);
		Manager.register(Fullbright.INSTANCE);
		Manager.register(TriggerBot.INSTANCE);
		Manager.register(Autoclicker.INSTANCE);

		Command.register();

		ConfigManager.load();
		ConfigManager.get().updateInternal();

		LevelRenderEvents.END_MAIN.register(Manager::onRender);

		ClientTickEvents.END_CLIENT_TICK.register(client ->
				Manager.tick()
		);
	}

}
