package com.example.greenite.world;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.PlacedFeature;

import com.example.greenite.GreeniteMod;
import com.example.greenite.entity.ModEntities;

public final class ModWorldGen {
	/** data/greenite/worldgen/placed_feature/greenite_ore.json (and the configured_feature it points to). */
	public static final RegistryKey<PlacedFeature> GREENITE_ORE_PLACED =
			RegistryKey.of(RegistryKeys.PLACED_FEATURE, GreeniteMod.id("greenite_ore"));

	private ModWorldGen() {
	}

	public static void init() {
		// Generate greenite ore underground in every Overworld biome.
		BiomeModifications.addFeature(
				BiomeSelectors.foundInOverworld(),
				GenerationStep.Feature.UNDERGROUND_ORES,
				GREENITE_ORE_PLACED);

		// Spawn blueper in every Overworld biome; weight 100 and groups of 4 are the vanilla creeper's values.
		BiomeModifications.addSpawn(
				BiomeSelectors.foundInOverworld(),
				SpawnGroup.MONSTER,
				ModEntities.BLUEPER,
				100, 4, 4);
	}
}
