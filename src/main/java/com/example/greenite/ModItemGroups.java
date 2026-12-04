package com.example.greenite;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;

import com.example.greenite.block.ModBlocks;
import com.example.greenite.item.ModItems;

/** Adds a "Greenite" tab to the creative inventory holding everything in this mod. */
public final class ModItemGroups {
	public static final ItemGroup GREENITE_GROUP = Registry.register(
			Registries.ITEM_GROUP,
			GreeniteMod.id("greenite"),
			FabricItemGroup.builder()
					.displayName(Text.translatable("itemGroup.greenite"))
					.icon(() -> new ItemStack(ModItems.GREENITE))
					.entries((displayContext, entries) -> {
						entries.add(ModBlocks.GREENITE_ORE);
						entries.add(ModItems.GREENITE);
						entries.add(ModItems.GREENITE_SWORD);
					})
					.build());

	private ModItemGroups() {
	}

	public static void init() {
		// Referencing this class runs the static initializer above, which registers the tab.
	}
}
