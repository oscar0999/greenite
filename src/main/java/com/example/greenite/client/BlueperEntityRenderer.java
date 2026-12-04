package com.example.greenite.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.CreeperEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.util.Identifier;

import com.example.greenite.GreeniteMod;

/** Vanilla creeper model, animations and charge glow, with the blue skin. */
@Environment(EnvType.CLIENT)
public class BlueperEntityRenderer extends CreeperEntityRenderer {
	private static final Identifier TEXTURE = GreeniteMod.id("textures/entity/blueper.png");

	public BlueperEntityRenderer(EntityRendererFactory.Context context) {
		super(context);
	}

	@Override
	public Identifier getTexture(CreeperEntity entity) {
		return TEXTURE;
	}
}
