package com.example.greenite.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityType;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.world.Heightmap;

import com.example.greenite.GreeniteMod;

public final class ModEntities {
	/** Same size as a creeper (0.6 x 1.7), same spawn rules as other monsters (darkness, on the ground). */
	public static final EntityType<BlueperEntity> BLUEPER = Registry.register(
			Registries.ENTITY_TYPE,
			GreeniteMod.id("blueper"),
			FabricEntityType.Builder.<BlueperEntity>createMob(BlueperEntity::new, SpawnGroup.MONSTER, mob -> mob
							.spawnRestriction(SpawnLocationTypes.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnInDark)
							.defaultAttributes(CreeperEntity::createCreeperAttributes))
					.dimensions(0.6F, 1.7F)
					.maxTrackingRange(8)
					.build());

	private ModEntities() {
	}

	public static void init() {
		// Referencing this class runs the static initializer above, which registers the entity type.
	}
}
