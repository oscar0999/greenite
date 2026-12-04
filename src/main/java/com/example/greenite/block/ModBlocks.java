package com.example.greenite.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;

import com.example.greenite.GreeniteMod;

public final class ModBlocks {
	/**
	 * Behaves like a vanilla ore: needs a pickaxe (data/minecraft/tags/block/mineable/pickaxe.json)
	 * of at least diamond tier (data/minecraft/tags/block/needs_diamond_tool.json) to drop anything,
	 * and the drop itself is defined in data/greenite/loot_table/blocks/greenite_ore.json.
	 */
	public static final Block GREENITE_ORE = register("greenite_ore", new Block(
			AbstractBlock.Settings.create()
					.mapColor(MapColor.STONE_GRAY)
					.strength(3.0F, 3.0F)
					.requiresTool()
					.sounds(BlockSoundGroup.STONE)));

	private ModBlocks() {
	}

	private static Block register(String name, Block block) {
		Registry.register(Registries.BLOCK, GreeniteMod.id(name), block);
		Registry.register(Registries.ITEM, GreeniteMod.id(name), new BlockItem(block, new Item.Settings()));
		return block;
	}

	public static void init() {
		// Referencing this class runs the static initializers above, which register the block and its item.
	}
}
