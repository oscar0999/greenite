package com.example.greenite.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.entity.mob.CreeperEntity;

import com.example.greenite.entity.ModEntities;

@Environment(EnvType.CLIENT)
public class GreeniteModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.<CreeperEntity>register(ModEntities.BLUEPER, BlueperEntityRenderer::new);
	}
}
