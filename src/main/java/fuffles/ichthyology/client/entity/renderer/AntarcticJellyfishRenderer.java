package fuffles.ichthyology.client.entity.renderer;

import javax.annotation.Nullable;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.client.ClientEvents;
import fuffles.ichthyology.client.entity.model.AntarcticJellyfishModel;
import fuffles.ichthyology.common.entity.AntarcticJellyfish;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class AntarcticJellyfishRenderer extends MobRenderer<AntarcticJellyfish, EntityModel<AntarcticJellyfish>> {
	private static final ResourceLocation JELLYFISH_TEXTURE = new ResourceLocation(Ichthyology.ID, "textures/entity/antarctic_jellyfish.png");

	public AntarcticJellyfishRenderer(EntityRendererProvider.Context renderManager) {
		super(renderManager, new AntarcticJellyfishModel(renderManager.bakeLayer(ClientEvents.ANTARCTIC_JELLYFISH)), 0.75F);
	}
	
	@Nullable
	protected RenderType getRenderType(AntarcticJellyfish p_113806_, boolean p_113807_, boolean p_113808_, boolean p_113809_) {
        ResourceLocation resourcelocation = this.getTextureLocation(p_113806_);
        return RenderType.entityTranslucent(resourcelocation, false);
	}

	@Override
	public ResourceLocation getTextureLocation(AntarcticJellyfish pEntity) {
		return JELLYFISH_TEXTURE;
	}
	
	protected void setupRotations(AntarcticJellyfish pEntityLiving, PoseStack pPoseStack, float pAgeInTicks, float pRotationYaw, float pPartialTicks) {
	      float f = Mth.lerp(pPartialTicks, pEntityLiving.xBodyRotO, pEntityLiving.xBodyRot);
	      float f1 = Mth.lerp(pPartialTicks, pEntityLiving.zBodyRotO, pEntityLiving.zBodyRot);
	      pPoseStack.translate(0.0F, 0.5F, 0.0F);
	      pPoseStack.mulPose(Axis.YP.rotationDegrees(180.0F - pRotationYaw));
	      pPoseStack.mulPose(Axis.XP.rotationDegrees(f));
	      pPoseStack.mulPose(Axis.YP.rotationDegrees(f1));
	      pPoseStack.translate(0.0F, -0.5F, 0.0F);
	   }

	   /**
	    * Defines what float the third param in setRotationAngles of ModelBase is
	    */
	   protected float getBob(AntarcticJellyfish pLivingBase, float pPartialTicks) {
	      return Mth.lerp(pPartialTicks, pLivingBase.oldTentacleAngle, pLivingBase.tentacleAngle);
	   }
	
}
