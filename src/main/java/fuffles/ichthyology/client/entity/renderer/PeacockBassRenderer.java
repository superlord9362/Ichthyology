package fuffles.ichthyology.client.entity.renderer;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.client.ClientEvents;
import fuffles.ichthyology.client.entity.model.PeacockBassBabyModel;
import fuffles.ichthyology.client.entity.model.PeacockBassModel;
import fuffles.ichthyology.common.entity.PeacockBass;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class PeacockBassRenderer extends AbstractAgeableFishRenderer<PeacockBass, EntityModel<PeacockBass>> {

	private static final ResourceLocation PEACOCK_BASS = new ResourceLocation(Ichthyology.ID, "textures/entity/peacock_bass/peacock_bass.png");
	private static final ResourceLocation PEACOCK_BASS_BABY = new ResourceLocation(Ichthyology.ID, "textures/entity/peacock_bass/peacock_bass_baby.png");

	public PeacockBassRenderer(EntityRendererProvider.Context renderManager) {
		super(renderManager, new PeacockBassModel(renderManager.bakeLayer(ClientEvents.PEACOCK_BASS)), 0.375F, new PeacockBassBabyModel<>(renderManager.bakeLayer(ClientEvents.PEACOCK_BASS_BABY)), 0.25F);
	}

	public ResourceLocation getTextureLocation(PeacockBass entity) {
		return entity.isBaby() ? PEACOCK_BASS_BABY : PEACOCK_BASS;
	}

}
