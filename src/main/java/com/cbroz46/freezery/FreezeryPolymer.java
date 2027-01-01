package com.cbroz46.freezery;

import com.cbroz46.freezery.init.FreezeryModBlocks;
import eu.pb4.polymer.resourcepack.api.PolymerResourcePackUtils;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FreezeryPolymer implements ModInitializer {
	public static final String MOD_ID = "freezery";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		FreezeryModBlocks.initialize();
		PolymerResourcePackUtils.addModAssets(MOD_ID); // gom assets của mod vào pack
		PolymerResourcePackUtils.markAsRequired();     // tùy chọn: bắt người chơi nhận pack
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
