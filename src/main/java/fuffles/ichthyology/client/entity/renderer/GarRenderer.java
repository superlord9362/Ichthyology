package fuffles.ichthyology.client.entity.renderer;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.client.ClientEvents;
import fuffles.ichthyology.client.entity.model.GarBabyModel;
import fuffles.ichthyology.client.entity.model.GarModel;
import fuffles.ichthyology.common.entity.Gar;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class GarRenderer extends AbstractAgeableFishRenderer<Gar, EntityModel<Gar>> {

	private static final ResourceLocation GAR = new ResourceLocation(Ichthyology.ID, "textures/entity/gar/gar.png");
	private static final ResourceLocation GAR_BABY = new ResourceLocation(Ichthyology.ID, "textures/entity/gar/gar_baby.png");

	public GarRenderer(EntityRendererProvider.Context renderManager) {
		super(renderManager, new GarModel<>(renderManager.bakeLayer(ClientEvents.GAR)), 0.3125F, new GarBabyModel<>(renderManager.bakeLayer(ClientEvents.GAR_BABY)), 0.25F);
	}

	public ResourceLocation getTextureLocation(Gar entity) {
		return entity.isBaby() ? GAR_BABY : GAR;
	}

}
