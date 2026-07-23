package fuffles.ichthyology.client.entity.renderer;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.client.ClientEvents;
import fuffles.ichthyology.client.entity.model.ToothfishBabyModel;
import fuffles.ichthyology.client.entity.model.ToothfishModel;
import fuffles.ichthyology.common.entity.Toothfish;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class ToothfishRenderer extends AbstractAgeableFishRenderer<Toothfish, EntityModel<Toothfish>> {

	private static final ResourceLocation TOOTHFISH = new ResourceLocation(Ichthyology.ID, "textures/entity/toothfish/toothfish.png");
	private static final ResourceLocation TOOTHFISH_BABY = new ResourceLocation(Ichthyology.ID, "textures/entity/toothfish/toothfish_baby.png");

	public ToothfishRenderer(EntityRendererProvider.Context renderManager) {
		super(renderManager, new ToothfishModel(renderManager.bakeLayer(ClientEvents.TOOTHFISH)), 0.375F, new ToothfishBabyModel(renderManager.bakeLayer(ClientEvents.TOOTHFISH_BABY)), 0.25F);
	}

	public ResourceLocation getTextureLocation(Toothfish entity) {
		return entity.isBaby() ? TOOTHFISH_BABY : TOOTHFISH;
	}

}
