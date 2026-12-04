package com.example.greenite;

import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.greenite.block.ModBlocks;
import com.example.greenite.entity.ModEntities;
import com.example.greenite.item.ModItems;
import com.example.greenite.world.ModWorldGen;

public class GreeniteMod implements ModInitializer {
	public static final String MOD_ID = "greenite";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		ModItems.init();
		ModBlocks.init();
		ModEntities.init();
		ModItemGroups.init();
		ModWorldGen.init();
		LOGGER.info("Greenite mod loaded: greenite sword, greenite ore, greenite and the blueper are ready.");
	}
}
