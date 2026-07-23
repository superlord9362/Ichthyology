package fuffles.ichthyology.mixin.client.model;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.PufferfishBigModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collections;

@Mixin(PufferfishBigModel.class)
public abstract class PufferfishBigModelMixin<T extends Entity> extends HierarchicalModel<T>
{

	@Unique
	private ModelPart ichthyology$body;

	@Redirect(method = "<init>(Lnet/minecraft/client/model/geom/ModelPart;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/geom/ModelPart;getChild(Ljava/lang/String;)Lnet/minecraft/client/model/geom/ModelPart;"))
	public ModelPart ichthyology$redirectGetChild(ModelPart root, String name)
	{
		if (this.ichthyology$body == null && root.hasChild("body"))
		{
			this.ichthyology$body = root.getChild("body");
		}
		if (this.ichthyology$body != null && this.ichthyology$body.hasChild(name))
		{
			return this.ichthyology$body.getChild(name);
		}
		if (root.hasChild(name))
		{
			return root.getChild(name);
		}
		return new ModelPart(Collections.emptyList(), Collections.emptyMap());
	}

	@Inject(method = "createBodyLayer", at = @At("HEAD"), cancellable = true)
	private static void ichthyology$createBodyLayer(CallbackInfoReturnable<LayerDefinition> cir)
	{
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition root = meshdefinition.getRoot();
		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8), PartPose.offset(0.0F, 22.0F, 0.0F));
		body.addOrReplaceChild("right_blue_fin", CubeListBuilder.create().texOffs(24, 0).addBox(-2.0F, 0.0F, -1.0F, 2, 1, 2), PartPose.offset(-4.0F, -7.0F, -2.0F));
		body.addOrReplaceChild("left_blue_fin", CubeListBuilder.create().texOffs(24, 3).addBox(0.0F, 0.0F, -1.0F, 2, 1, 2), PartPose.offset(4.0F, -7.0F, -2.0F));
		body.addOrReplaceChild("top_front_fin", CubeListBuilder.create().texOffs(15, 17).addBox(-4.0F, -1.0F, 0.0F, 8, 1, 0), PartPose.offsetAndRotation(0, -8, -4,(float)Math.PI/4F, 0, 0));
		body.addOrReplaceChild("top_middle_fin", CubeListBuilder.create().texOffs(14, 16).addBox(-4.0F, -1.0F, 0.0F, 8, 1, 1), PartPose.offset(0, -8, 0));
		body.addOrReplaceChild("top_back_fin", CubeListBuilder.create().texOffs(23, 18).addBox(-4.0F, -1.0F, 0.0F, 8, 1, 0), PartPose.offsetAndRotation(0, -8, 4, -(float)Math.PI/4F, 0, 0));
		body.addOrReplaceChild("right_front_fin", CubeListBuilder.create().texOffs(5, 17).addBox(-1.0F, -8.0F, 0.0F, 1, 8, 0), PartPose.offsetAndRotation(-4, 0, -4, 0, -(float)Math.PI/4F, 0));
		body.addOrReplaceChild("left_front_fin", CubeListBuilder.create().texOffs(1, 17).addBox(0.0F, -8.0F, 0.0F, 1, 8, 0), PartPose.offsetAndRotation(4, 0, -4, 0, (float)Math.PI/4F, 0));
		body.addOrReplaceChild("bottom_front_fin", CubeListBuilder.create().texOffs(15, 20).addBox(-4.0F, 0.0F, 0.0F, 8, 1, 0), PartPose.offsetAndRotation(0, 0, -4, -(float)Math.PI/4F, 0, 0));
		body.addOrReplaceChild("bottom_middle_fin", CubeListBuilder.create().texOffs(15, 20).addBox(-4.0F ,0.0F ,0.0F ,8 ,1, 0), PartPose.offset(0, 0, 0));
		body.addOrReplaceChild("bottom_back_fin", CubeListBuilder.create().texOffs(15, 20).addBox(-4.0F, 0.0F, 0.0F, 8, 1, 0), PartPose.offsetAndRotation(0, 0, 4, (float)Math.PI/4F, 0, 0));
		body.addOrReplaceChild("right_back_fin", CubeListBuilder.create().texOffs(9, 17).addBox(-1.0F, -8.0F, 0.0F, 1, 8, 0), PartPose.offsetAndRotation(-4, 0, 4, 0, (float)Math.PI/4F, 0));
		body.addOrReplaceChild("left_back_fin", CubeListBuilder.create().texOffs(9, 17).addBox(0.0F, -8.0F, 0.0F, 1, 8, 0), PartPose.offsetAndRotation(4, 0, 4, 0, -(float)Math.PI/4F, 0));

		cir.setReturnValue(LayerDefinition.create(meshdefinition, 32, 32));
	}

	@Inject(method = "setupAnim", at = @At("TAIL"))
	public void ichthyology$setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, CallbackInfo ci)
	{
		if (this.ichthyology$body != null)
		{
			this.ichthyology$body.xRot = headPitch * Mth.DEG_TO_RAD;
			this.ichthyology$body.yRot = netHeadYaw * Mth.DEG_TO_RAD;
		}
	}
}