package fuffles.ichthyology.client.entity.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class AntarcticBrittleStarModel extends AquaticSessileModelBase {
	private final ModelPart group;

	public AntarcticBrittleStarModel(ModelPart root) {
		this.group = root.getChild("group");
	}

	@SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition group = partdefinition.addOrReplaceChild("group", CubeListBuilder.create(), PartPose.offset(0.0F, 22.0F, -0.5F));

		PartDefinition group2 = group.addOrReplaceChild("group2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = group2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.0F, 1.75F, 1.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition group3 = group.addOrReplaceChild("group3", CubeListBuilder.create(), PartPose.offset(6.5F, 2.0F, -7.5F));

		PartDefinition cube_r2 = group3.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(6, 9).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -0.1F, 8.5F, 0.0F, -0.6283F, 0.0F));

		PartDefinition group7 = group.addOrReplaceChild("group7", CubeListBuilder.create(), PartPose.offset(6.5F, 2.0F, -7.5F));

		PartDefinition cube_r3 = group7.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 9).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -0.1F, 8.5F, 0.0F, 0.6283F, 0.0F));

		PartDefinition group5 = group.addOrReplaceChild("group5", CubeListBuilder.create().texOffs(-6, 9).addBox(-8.0F, -0.1F, 2.5F, 3.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(6.5F, 2.0F, -7.5F));

		PartDefinition group4 = group.addOrReplaceChild("group4", CubeListBuilder.create(), PartPose.offset(6.5F, 2.0F, -7.5F));

		PartDefinition cube_r4 = group4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(-3, 6).addBox(-6.0F, 0.0F, -1.5F, 6.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -0.1F, 8.5F, 0.0F, -0.3142F, 0.0F));

		PartDefinition group6 = group.addOrReplaceChild("group6", CubeListBuilder.create(), PartPose.offset(6.5F, 2.0F, -7.5F));

		PartDefinition cube_r5 = group6.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(-3, 3).addBox(0.0F, 0.0F, -1.5F, 6.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, -0.1F, 8.5F, 0.0F, 0.3142F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(float p_170950_, float p_170951_, float p_170952_) {		
		this.group.yRot = p_170951_ * ((float)Math.PI / 180F);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		group.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}