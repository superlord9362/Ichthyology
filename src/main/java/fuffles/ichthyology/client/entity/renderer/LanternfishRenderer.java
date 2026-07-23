package fuffles.ichthyology.client.entity.renderer;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.client.ClientEvents;
import fuffles.ichthyology.client.entity.model.LanternfishModel;
import fuffles.ichthyology.client.entity.renderer.layer.LanternfishShineLayer;
import fuffles.ichthyology.common.entity.Lanternfish;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class LanternfishRenderer extends MobRenderer<Lanternfish, EntityModel<Lanternfish>> {

	private static final ResourceLocation NEON_TETRA = new ResourceLocation(Ichthyology.ID, "textures/entity/lanternfish/lanternfish.png");

	public LanternfishRenderer(EntityRendererProvider.Context renderManager) {
		super(renderManager, new LanternfishModel(renderManager.bakeLayer(ClientEvents.LANTERNFISH)), 0.25F);
		this.addLayer(new LanternfishShineLayer(this));
	}

	public ResourceLocation getTextureLocation(Lanternfish entity) {
		return NEON_TETRA;
	}


}
