package com.example.greenite.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;

/** A diamond-equivalent sword that poisons whatever it damages. */
public class GreeniteSwordItem extends SwordItem {
	/** Poison II is amplifier 1 (amplifier 0 is level I). */
	private static final int POISON_AMPLIFIER = 1;
	/** 3 seconds * 20 ticks per second. */
	private static final int POISON_DURATION_TICKS = 3 * 20;

	public GreeniteSwordItem(ToolMaterial material, Item.Settings settings) {
		super(material, settings);
	}

	@Override
	public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
		target.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, POISON_DURATION_TICKS, POISON_AMPLIFIER), attacker);
		return super.postHit(stack, target, attacker);
	}
}
