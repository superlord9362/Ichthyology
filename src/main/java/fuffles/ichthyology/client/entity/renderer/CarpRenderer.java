package fuffles.ichthyology.client.entity.renderer;

import fuffles.ichthyology.client.ClientEvents;
import fuffles.ichthyology.client.entity.model.CarpModel;
import fuffles.ichthyology.client.entity.renderer.layer.CarpEyeShineLayer;
import fuffles.ichthyology.common.entity.Carp;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class CarpRenderer extends AbstractFishRenderer<Carp, EntityModel<Carp>>
{
	public CarpRenderer(EntityRendererProvider.Context renderManager)
	{
		super(renderManager, new CarpModel(renderManager.bakeLayer(ClientEvents.CARP)), 0.25F);
		this.addLayer(new CarpEyeShineLayer(this));
	}

	public ResourceLocation getTextureLocation(Carp entity)
	{
		return entity.getVariant().getTexture();
	}
}
