package com.example.greenite.item;

import net.minecraft.item.Item;
import net.minecraft.item.SwordItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

import com.example.greenite.GreeniteMod;

public final class ModItems {
	public static final Item GREENITE = register("greenite", new Item(new Item.Settings()));

	/** Diamond sword stats: +3 attack damage on top of the material's +3 (7 total), -2.4 attack speed. */
	public static final Item GREENITE_SWORD = register("greenite_sword", new GreeniteSwordItem(
			GreeniteToolMaterial.INSTANCE,
			new Item.Settings().attributeModifiers(
					SwordItem.createAttributeModifiers(GreeniteToolMaterial.INSTANCE, 3, -2.4F))));

	private ModItems() {
	}

	private static Item register(String name, Item item) {
		return Registry.register(Registries.ITEM, GreeniteMod.id(name), item);
	}

	public static void init() {
		// Referencing this class runs the static initializers above, which register the items.
	}
}
