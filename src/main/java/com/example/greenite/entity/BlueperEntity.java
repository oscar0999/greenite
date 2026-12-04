package com.example.greenite.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.world.World;

/**
 * A creeper in every way (same AI, health, fuse and explosion) but blue.
 * The blue skin comes from the renderer, the copper drop from
 * data/greenite/loot_table/entities/blueper.json.
 */
public class BlueperEntity extends CreeperEntity {
	public BlueperEntity(EntityType<? extends BlueperEntity> entityType, World world) {
		super(entityType, world);
	}
}
