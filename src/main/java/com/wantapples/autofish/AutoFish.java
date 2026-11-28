package com.wantapples.autofish;

import com.wantapples.autofish.event.PlayerFishCallback;
import net.fabricmc.api.ModInitializer;

import net.minecraft.network.chat.Component;

import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AutoFish implements ModInitializer {
	public static final String MOD_ID = "autofish";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");

		// TODO: WIP
		PlayerFishCallback.EVENT.register((player, _, caughtItems) -> {
			for (ItemStack item : caughtItems) {
				if (item.is(ItemTags.FISHES)) {
					// Player caught an actual fish (cod, salmon, tropical fish, pufferfish, or tagged modded fish)
					player.sendSystemMessage(Component.literal("You caught: " + item.getHoverName().getString()));
				}
			}
		});
	}

	// This is some bullshit method that came with the initial mod setup and it's not used anywhere so for
	// the time being I'd probably like to comment it out so that it doesn't generated a warning in my code analysis

	//	public static Identifier id(String path) {
	//		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	//	}
}
