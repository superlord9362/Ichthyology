package fuffles.ichthyology.client.entity.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import fuffles.ichthyology.common.entity.AntarcticSilverfish;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class AntarcticSilverfishModel extends EntityModel<AntarcticSilverfish> {
	private final ModelPart body;
	private final ModelPart body_2;
	private final ModelPart tail;
	private final ModelPart pectoral_f_r;
	private final ModelPart pectoral_f_l;

	public AntarcticSilverfishModel(ModelPart root) {
		this.body = root.getChild("body");
		this.body_2 = this.body.getChild("body_2");
		this.tail = this.body_2.getChild("tail");
		this.pectoral_f_r = this.body.getChild("pectoral_f_r");
		this.pectoral_f_l = this.body.getChild("pectoral_f_l");
	}

	@SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -1.0F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(12, 4).addBox(0.0F, -2.0F, 0.0F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 11).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 12).addBox(-0.25F, 1.0F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 11).addBox(0.25F, 1.0F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 23.0F, -3.0F));

		PartDefinition body_2 = body.addOrReplaceChild("body_2", CubeListBuilder.create().texOffs(0, 6).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(7, 11).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(8, -4).addBox(0.0F, -2.0F, 0.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 2.0F));

		PartDefinition tail = body_2.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, -1.5F, 0.0F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.5F, 4.0F));

		PartDefinition pectoral_f_r = body.addOrReplaceChild("pectoral_f_r", CubeListBuilder.create().texOffs(0, 7).addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.0F, -0.6981F, 0.0F));

		PartDefinition pectoral_f_l = body.addOrReplaceChild("pectoral_f_l", CubeListBuilder.create().texOffs(0, 8).mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.0F, 0.0F, 0.0F, 0.6981F, 0.0F));

		return LayerDefinition.create(meshdefinition, 16, 16);
	}

	@Override
	public void setupAnim(AntarcticSilverfish entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float f = 0F;
		if (!entity.isInWater()) {
			f = 1.5F;
		}
		this.body.x = 0.5F * Mth.sin(0.3F * ageInTicks);
		this.body.z = 0.75F * Mth.sin(0.6F * ageInTicks) - 1.5F;
		this.body.zRot = f;
		this.body.xRot = headPitch * ((float)Math.PI / 180F);
		this.body.yRot = netHeadYaw * ((float)Math.PI / 180F);
		this.body_2.yRot = 0.225F * Mth.sin(0.75F * ageInTicks);
		this.tail.yRot = 0.45F * Mth.sin(0.75F * ageInTicks);
		this.pectoral_f_l.yRot = (0.425F * Mth.sin(0.4F * ageInTicks)) + 0.625F;
		this.pectoral_f_r.yRot = (-0.425F * Mth.sin(0.4F * ageInTicks)) - 0.625F;
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}