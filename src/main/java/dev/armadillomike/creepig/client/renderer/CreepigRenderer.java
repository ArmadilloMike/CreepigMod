package dev.armadillomike.creepig.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.PigModel;

import dev.armadillomike.creepig.entity.CreepigEntity;

public class CreepigRenderer extends MobRenderer<CreepigEntity, PigModel<CreepigEntity>> {
	public CreepigRenderer(EntityRendererProvider.Context context) {
		super(context, new PigModel<CreepigEntity>(context.bakeLayer(ModelLayers.PIG)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(CreepigEntity entity) {
		return ResourceLocation.parse("creepig:textures/entities/creepig.png");
	}

	@Override
	protected boolean isShaking(CreepigEntity entity) {
		return true;
	}
}