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

public class OneStomphiaModel extends AquaticSessileModelBase {
	private final ModelPart group2;

	public OneStomphiaModel(ModelPart root) {
		this.group2 = root.getChild("group2");
	}

	@SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition group2 = partdefinition.addOrReplaceChild("group2", CubeListBuilder.create(), PartPose.offset(2.0F, 24.0F, -4.0F));

		PartDefinition cube_r1 = group2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, 1.9619F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(3, 7).addBox(-1.5F, -1.5381F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -2.9619F, 4.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition group3 = group2.addOrReplaceChild("group3", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r2 = group3.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.995F, 0.7972F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, -0.3927F, -0.7854F, 0.0F));

		PartDefinition cube_r3 = group3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.9744F, -0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, -1.1781F, -0.7854F, 0.0F));

		PartDefinition cube_r4 = group3.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 8).addBox(-1.5F, -2.7972F, 1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, -1.1781F, 0.7854F, -3.1416F));

		PartDefinition cube_r5 = group3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -1.153F, -1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, -2.7489F, -0.7854F, 0.0F));

		PartDefinition group4 = group2.addOrReplaceChild("group4", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r6 = group4.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.995F, 0.7972F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, -0.3927F, 0.7854F, 0.0F));

		PartDefinition cube_r7 = group4.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.9744F, -0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, -1.1781F, 0.7854F, 0.0F));

		PartDefinition cube_r8 = group4.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 8).addBox(-1.5F, -2.7972F, 1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, -1.1781F, -0.7854F, -3.1416F));

		PartDefinition cube_r9 = group4.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -1.153F, -1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, -2.7489F, 0.7854F, 0.0F));

		PartDefinition group5 = group2.addOrReplaceChild("group5", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r10 = group5.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 5).mirror().addBox(-1.5F, -4.995F, -0.7972F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, 0.3927F, 0.7854F, 0.0F));

		PartDefinition cube_r11 = group5.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.9744F, 0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, 1.1781F, 0.7854F, 0.0F));

		PartDefinition cube_r12 = group5.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(0, 8).addBox(-1.5F, -2.7972F, -1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, 1.1781F, -0.7854F, -3.1416F));

		PartDefinition cube_r13 = group5.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -1.153F, 1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, 2.7489F, 0.7854F, 0.0F));

		PartDefinition group = group2.addOrReplaceChild("group", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r14 = group.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(0, 6).addBox(-1.5F, -3.995F, 0.7972F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, 2.7489F, 0.7854F, 3.1416F));

		PartDefinition cube_r15 = group.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(0, 6).addBox(-1.5F, -3.9744F, -0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, 1.9635F, 0.7854F, -3.1416F));

		PartDefinition cube_r16 = group.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(0, 8).mirror().addBox(-1.5F, -2.7972F, 1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, 1.9635F, -0.7854F, 0.0F));

		PartDefinition cube_r17 = group.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(0, 6).addBox(-1.5F, -1.153F, -1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5381F, 2.5F, 0.3927F, 0.7854F, 3.1416F));

		return LayerDefinition.create(meshdefinition, 16, 16);
	}

	@Override
	public void setupAnim(float p_170950_, float p_170951_, float p_170952_) {		
	    group2.yRot = p_170951_ * ((float) Math.PI / 180F);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		group2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}