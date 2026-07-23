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
public class ToothfishModel extends EntityModel<Toothfish> {
	private final ModelPart Body;
	private final ModelPart dorsal_f;
	private final ModelPart bone;
	private final ModelPart bone2;
	private final ModelPart pectoral_f_l;
	private final ModelPart pectoral_f_r;
	private final ModelPart head;
	private final ModelPart mouth;
	private final ModelPart jaw;
	private final ModelPart body_back;
	private final ModelPart tail;
	private final ModelPart tail_tip;
	private final ModelPart tail_f;

	public ToothfishModel(ModelPart root) {
		this.Body = root.getChild("Body");
		this.dorsal_f = this.Body.getChild("dorsal_f");
		this.bone = this.Body.getChild("bone");
		this.bone2 = this.Body.getChild("bone2");
		this.pectoral_f_l = this.Body.getChild("pectoral_f_l");
		this.pectoral_f_r = this.Body.getChild("pectoral_f_r");
		this.head = this.Body.getChild("head");
		this.mouth = this.head.getChild("mouth");
		this.jaw = this.mouth.getChild("jaw");
		this.body_back = this.Body.getChild("body_back");
		this.tail = this.body_back.getChild("tail");
		this.tail_tip = this.tail.getChild("tail_tip");
		this.tail_f = this.tail_tip.getChild("tail_f");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -1.0F, 0.0F, 4.0F, 5.0F, 7.0F, new CubeDeformation(0.001F)), PartPose.offset(0.0F, 20.0F, -3.0F));

		PartDefinition dorsal_f = Body.addOrReplaceChild("dorsal_f", CubeListBuilder.create(), PartPose.offset(0.0F, -1.0F, 1.0F));

		PartDefinition cube_r1 = dorsal_f.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(4, 45).addBox(-1.0F, -4.0F, 0.0F, 0.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, -0.2618F, 0.0F, 0.0F));

		PartDefinition bone = Body.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(59, 39).addBox(0.0F, 0.0F, 0.0F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 4.0F, 0.0F));

		PartDefinition bone2 = Body.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(59, 39).addBox(0.0F, 0.0F, 0.0F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 4.0F, 0.0F));

		PartDefinition pectoral_f_l = Body.addOrReplaceChild("pectoral_f_l", CubeListBuilder.create().texOffs(51, 2).addBox(0.0F, -2.0F, 0.0F, 6.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 2.0F, 1.0F, 0.0F, -1.2654F, 0.0F));

		PartDefinition pectoral_f_r = Body.addOrReplaceChild("pectoral_f_r", CubeListBuilder.create().texOffs(51, 7).addBox(-6.0F, -2.0F, 0.0F, 6.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 2.0F, 1.0F, 0.0F, 1.2654F, 0.0F));

		PartDefinition head = Body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 13).addBox(-2.5F, 0.0F, -5.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.001F))
		.texOffs(23, 17).addBox(1.65F, 1.0F, -5.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.001F))
		.texOffs(23, 15).addBox(-2.65F, 1.0F, -5.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition mouth = head.addOrReplaceChild("mouth", CubeListBuilder.create().texOffs(1, 24).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -5.0F, 0.637F, 0.0F, 0.0F));

		PartDefinition teeth_r1 = mouth.addOrReplaceChild("teeth_r1", CubeListBuilder.create().texOffs(29, 28).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.25F, -2.7F, 0.0F, -0.7854F, 0.0F));

		PartDefinition jaw = mouth.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(17, 26).addBox(-2.5F, -4.0F, 0.0F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.02F)), PartPose.offsetAndRotation(0.0F, 4.0F, -3.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition teeth_r2 = jaw.addOrReplaceChild("teeth_r2", CubeListBuilder.create().texOffs(29, 28).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.7F, 0.75F, 0.0F, -0.7854F, 0.0F));

		PartDefinition body_back = Body.addOrReplaceChild("body_back", CubeListBuilder.create().texOffs(0, 31).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 5.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(33, 48).addBox(0.0F, -2.5F, 0.0F, 0.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(33, 53).addBox(0.0F, 5.0F, 0.0F, 0.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 7.0F));

		PartDefinition tail = body_back.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(23, 4).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(58, 44).addBox(0.0F, -2.5F, 0.0F, 0.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, 8.0F));

		PartDefinition tail_tip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create().texOffs(36, 3).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(26, 52).addBox(0.0F, -2.0F, 0.0F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, 3.0F));

		PartDefinition tail_f = tail_tip.addOrReplaceChild("tail_f", CubeListBuilder.create().texOffs(52, 51).addBox(0.0F, -2.0F, 0.0F, 0.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 5.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Toothfish entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float partialTick = ageInTicks - entity.tickCount;
		float attackProgress = entity.getMeleeProgress(partialTick);
		float f = 0F + (-0.05F * Mth.sin(0.1F * ageInTicks));
		this.Body.x = Mth.sin(0.15F * ageInTicks);
		this.Body.zRot = f;
		this.Body.xRot = headPitch * Mth.DEG_TO_RAD;
		this.Body.yRot = (netHeadYaw * Mth.DEG_TO_RAD) + (-0.05F * Mth.sin(0.15F * ageInTicks));
		this.pectoral_f_l.yRot = -0.45F * Mth.sin(0.15F * ageInTicks) - 0.9346F;
		this.pectoral_f_r.yRot = 0.45F * Mth.sin(-0.15F * ageInTicks) + 0.9346F;
		this.body_back.yRot = 0.225F * Mth.sin(0.2F * ageInTicks);
		this.tail.yRot = 0.225F * Mth.sin(0.2F * ageInTicks);
		this.tail_tip.yRot = 0.3F * Mth.sin(0.2F * ageInTicks);
		this.tail_f.yRot = 0.325F * Mth.sin(0.2F * ageInTicks);
		this.jaw.xRot = (0.1F * Mth.sin(0.1F * ageInTicks)) + (attackProgress * (float)Math.toRadians(50)) + 0.2346F;
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
