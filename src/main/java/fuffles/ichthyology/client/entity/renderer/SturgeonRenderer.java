package fuffles.ichthyology.client.entity.renderer;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.client.ClientEvents;
import fuffles.ichthyology.client.entity.model.SturgeonBabyModel;
import fuffles.ichthyology.client.entity.model.SturgeonModel;
import fuffles.ichthyology.common.entity.Sturgeon;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class SturgeonRenderer extends AbstractAgeableFishRenderer<Sturgeon, EntityModel<Sturgeon>> {

	private static final ResourceLocation STURGEON = new ResourceLocation(Ichthyology.ID, "textures/entity/sturgeon/sturgeon.png");
	private static final ResourceLocation STURGEON_BABY = new ResourceLocation(Ichthyology.ID, "textures/entity/sturgeon/sturgeon_baby.png");

	public SturgeonRenderer(EntityRendererProvider.Context renderManager) {
		super(renderManager, new SturgeonModel(renderManager.bakeLayer(ClientEvents.STURGEON)), 0.375F, new SturgeonBabyModel<>(renderManager.bakeLayer(ClientEvents.STURGEON_BABY)), 0.25F);
	}

	public ResourceLocation getTextureLocation(Sturgeon entity) {
		return entity.isBaby() ? STURGEON_BABY : STURGEON;
	}

}
