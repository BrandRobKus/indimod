package com.indigo.indimod;

import com.indigo.indimod.blocks.IndiModBlocks;
import com.indigo.indimod.creativemodetab.DebugCreativeModeTab;
import com.indigo.indimod.items.IndiModItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IndiMod implements ModInitializer {
	public static final String MOD_ID = "indimod";
	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.

	// Indigo I'm gonna keep any greyed out text boxes that the code pregenned so you know what's going on
	// and also will write down certain parts of what I am doing so you can follow
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("With out powers combined...");
		//then register all of the parts of the mod here
		IndiModItems.registerModItems();
		IndiModBlocks.registerModBlocks();
		DebugCreativeModeTab.registerModCreativeModeTabs();
		LOGGER.info("We shall combine our forms to become the ultimate life form.");
		LOGGER.info("We are...");
		LOGGER.info("Indigoooooo!");
		//LOGGER.info("We Carry The Flame");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
