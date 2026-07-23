package fuffles.ichthyology.client.entity.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.common.entity.Carp;
import fuffles.ichthyology.common.entity.Carp.Variant;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class CarpEyeShineLayer extends RenderLayer<Carp, EntityModel<Carp>> {

	private static final RenderType DRAGON_EYES = RenderType.eyes(new ResourceLocation(Ichthyology.ID, "textures/entity/carp/dragon_eyes.png"));
	private static final RenderType ENDER_DRAGON_EYES = RenderType.eyes(new ResourceLocation(Ichthyology.ID, "textures/entity/carp/ender_dragon_eyes.png"));
	
	public CarpEyeShineLayer(RenderLayerParent<Carp, EntityModel<Carp>> rendererIn) {
		super(rendererIn);
	}
	
	@Override
	public void render(PoseStack matrixStackIn, MultiBufferSource bufferIn, int packedLightIn, Carp carp, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
		if (!carp.getVariant().isSpecial()) {
			return;
		} else {
			RenderType tex = null;
			if (carp.getVariant() == Variant.KOIRYUJIN) tex = DRAGON_EYES;
			if (carp.getVariant() == Variant.ENDARYUJIN) tex = ENDER_DRAGON_EYES;
			if (tex != null) {
				VertexConsumer ivertexbuilder = bufferIn.getBuffer(tex);
				this.getParentModel().renderToBuffer(matrixStackIn, ivertexbuilder, packedLightIn, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
			}
		}
	}
	
}
