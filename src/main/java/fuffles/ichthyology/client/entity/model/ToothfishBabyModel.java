package fuffles.ichthyology.client.entity.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import fuffles.ichthyology.common.entity.Toothfish;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

@SuppressWarnings("unused")
public class ToothfishBabyModel extends EntityModel<Toothfish> {
	private final ModelPart head;
	private final ModelPart pelvic_f_l;
	private final ModelPart pelvic_f_r;
	private final ModelPart dorsal_f_l;
	private final ModelPart dorsal_f_r;
	private final ModelPart body;
	private final ModelPart tail;
	private final ModelPart tail_f;

	public ToothfishBabyModel(ModelPart root) {
		this.head = root.getChild("head");
		this.pelvic_f_l = this.head.getChild("pelvic_f_l");
		this.pelvic_f_r = this.head.getChild("pelvic_f_r");
		this.dorsal_f_l = this.head.getChild("dorsal_f_l");
		this.dorsal_f_r = this.head.getChild("dorsal_f_r");
		this.body = this.head.getChild("body");
		this.tail = this.body.getChild("tail");
		this.tail_f = this.tail.getChild("tail_f");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(8, -1).addBox(0.0F, -2.0F, 2.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 23.0F, -6.0F));

		PartDefinition pelvic_f_l = head.addOrReplaceChild("pelvic_f_l", CubeListBuilder.create().texOffs(7, 11).addBox(0.0F, -0.5F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.25F, 1.0F, 2.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition pelvic_f_r = head.addOrReplaceChild("pelvic_f_r", CubeListBuilder.create().texOffs(7, 11).mirror().addBox(0.0F, -0.5F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.25F, 1.0F, 2.0F, 0.0F, 0.0F, 0.0873F));

		PartDefinition dorsal_f_l = head.addOrReplaceChild("dorsal_f_l", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, -1.0F, 0.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 2.0F, 0.0F, 0.48F, 0.0F));

		PartDefinition dorsal_f_r = head.addOrReplaceChild("dorsal_f_r", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(0.0F, -1.0F, 0.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.0F, 2.0F, 0.0F, -0.48F, 0.0F));

		PartDefinition body = head.addOrReplaceChild("body", CubeListBuilder.create().texOffs(8, 0).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(10, 9).addBox(0.0F, -1.0F, 0.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 4.0F));

		PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(6, 4).addBox(0.0F, -1.0F, 0.0F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 3.0F));

		PartDefinition tail_f = tail.addOrReplaceChild("tail_f", CubeListBuilder.create().texOffs(1, 6).addBox(0.0F, -1.5F, 0.0F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, 4.0F));

		return LayerDefinition.create(meshdefinition, 16, 16);
	}

	@Override
	public void setupAnim(Toothfish entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float f = 0F + (-0.05F * Mth.sin(0.1F * ageInTicks));
		this.head.zRot = f;
		this.head.xRot = headPitch * Mth.DEG_TO_RAD;
		this.head.yRot = (netHeadYaw * Mth.DEG_TO_RAD) + (-0.05F * Mth.sin(0.2F * ageInTicks));
		this.body.yRot = 0.225F * Mth.sin(0.2F * ageInTicks);
		this.dorsal_f_r.yRot = -0.45F * Mth.sin(0.25F * ageInTicks) - 0.9346F;
		this.dorsal_f_l.yRot = 0.45F * Mth.sin(-0.25F * ageInTicks) + 0.9346F;
		this.tail.yRot = 0.225F * Mth.sin(0.3F * ageInTicks);
		this.tail_f.yRot = 0.275F * Mth.sin(0.3F * ageInTicks);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
