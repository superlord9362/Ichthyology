package fuffles.ichthyology.client.entity.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.client.entity.model.LanternfishModel;
import fuffles.ichthyology.common.entity.Lanternfish;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.LightLayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class LanternfishShineLayer extends EyesLayer<Lanternfish, EntityModel<Lanternfish>> {
   private static final RenderType LANTERNFISH_SHINE = RenderType.eyes(new ResourceLocation(Ichthyology.ID, "textures/entity/lanternfish/lanternfish_layer.png"));
	private final RenderLayerParent<Lanternfish, EntityModel<Lanternfish>> lanternfishRenderer;

   public LanternfishShineLayer(RenderLayerParent<Lanternfish, EntityModel<Lanternfish>> p_117507_) {
      super(p_117507_);
      this.lanternfishRenderer = p_117507_;
   }

   public RenderType renderType() {
      return LANTERNFISH_SHINE;
   }
   
   @Override
	public void render(PoseStack matrixStackIn, MultiBufferSource bufferIn, int packedLightIn, Lanternfish tetra, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
	   if (!(lanternfishRenderer.getModel() instanceof LanternfishModel)) {
			return;
		}
	   long roundTime = tetra.level().getDayTime() % 24000;
		boolean night = roundTime >= 13000 && roundTime <= 22000;
		BlockPos tetraPos = tetra.blockPosition();
		int i = tetra.level().getBrightness(LightLayer.SKY, tetraPos);
		int j = tetra.level().getBrightness(LightLayer.BLOCK, tetraPos);
		int brightness;
		if (night) {
			brightness = j;
		} else {
			brightness = Math.max(i, j);
		}
		if (brightness < 7) {
			RenderType tex = null;
			tex = LANTERNFISH_SHINE;
	        if(tex != null){
	        	VertexConsumer ivertexbuilder = bufferIn.getBuffer(tex);
	            this.getParentModel().renderToBuffer(matrixStackIn, ivertexbuilder, packedLightIn, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
	        }
		}
	}
}