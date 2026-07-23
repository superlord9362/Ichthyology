package fuffles.ichthyology.client.entity.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;

import fuffles.ichthyology.common.entity.Piranha;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class PiranhaModel extends EntityModel<Piranha> implements IHoldItemModel<Piranha> {
	private final ModelPart Body;
	private final ModelPart Head;
	private final ModelPart Jaw;
	private final ModelPart Tail_f;
	private final ModelPart Pectoral_l;
	private final ModelPart Pectoral_r;

	public PiranhaModel(ModelPart root) {
		this.Body = root.getChild("Body");
		this.Head = Body.getChild("Head");
		this.Jaw = Head.getChild("Jaw");
		this.Tail_f = Body.getChild("Tail_f");
		this.Pectoral_l = Body.getChild("Pectoral_l");
		this.Pectoral_r = Body.getChild("Pectoral_r");
	}

	@SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -1.0F, 1.0F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 21.0F, -2.0F));

		PartDefinition Hump = Body.addOrReplaceChild("Hump", CubeListBuilder.create().texOffs(0, 9).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 0.0F));

		PartDefinition Dorsal_f = Body.addOrReplaceChild("Dorsal_f", CubeListBuilder.create().texOffs(14, -3).addBox(0.0F, -3.0F, 0.0F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 3.0F));

		PartDefinition Tail_f = Body.addOrReplaceChild("Tail_f", CubeListBuilder.create().texOffs(21, -3).addBox(0.0F, -1.0F, 0.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 6.0F));

		PartDefinition Pectoral_l = Body.addOrReplaceChild("Pectoral_l", CubeListBuilder.create().texOffs(1, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 2.0F, 2.0F));

		PartDefinition Pectoral_r = Body.addOrReplaceChild("Pectoral_r", CubeListBuilder.create().texOffs(1, 1).addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 2.0F, 2.0F));

		PartDefinition Head = Body.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(13, 8).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Jaw = Head.addOrReplaceChild("Jaw", CubeListBuilder.create().texOffs(20, 12).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.0F, 1.0F));

		PartDefinition Teeth = Jaw.addOrReplaceChild("Teeth", CubeListBuilder.create().texOffs(22, 6).addBox(-0.5F, -1.9F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.8F, 0.7854F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 16);
	}

	@Override
	public void setupAnim(Piranha entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float f = 0F + (-0.1F * Mth.sin(0.1F * ageInTicks));
		if (!entity.isInWater()) {
			f = 1.5F;
		}
		this.Body.x = Mth.sin(0.15F * ageInTicks);
		this.Body.z = 0.15F * Mth.sin(0.25F * ageInTicks) - 2.5F;
		this.Body.zRot = f;
		this.Body.xRot = headPitch* Mth.DEG_TO_RAD;
		this.Body.yRot = (netHeadYaw * Mth.DEG_TO_RAD) + (-0.075F * Mth.sin(0.15F * ageInTicks));
		this.Tail_f.yRot = 0.45F * Mth.sin(0.4F * ageInTicks);
		this.Pectoral_l.yRot = (0.325F * Mth.sin(0.15F * ageInTicks)) + 0.7854F;
		this.Pectoral_r.yRot = (-0.325F * Mth.sin(0.15F * ageInTicks)) - 0.7854F;
		if (entity.getTarget() != null) this.Jaw.xRot = Mth.abs(-0.45F * Mth.sin(0.4F * ageInTicks));
		else this.Jaw.xRot = 0.05F * Mth.sin(0.1F * ageInTicks) + 0.05F;
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public void translateHeldItem(PoseStack poseStack, Piranha entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
		//-F: translate to body
		poseStack.translate(this.Body.x / 16F, this.Body.y / 16F, this.Body.z / 16F);
		poseStack.mulPose(Axis.XP.rotationDegrees(headPitch));
		poseStack.mulPose(Axis.YP.rotationDegrees(netHeadYaw));
		//-F: apply custom offset
		poseStack.translate(0F, 2F / 16F, -0.225F);
		poseStack.mulPose(Axis.YP.rotationDegrees(22.5F));
		poseStack.mulPose(Axis.XP.rotationDegrees(90F));
	}
}
