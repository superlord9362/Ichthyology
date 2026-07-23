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

public class ThreeStomphiaModel extends AquaticSessileModelBase {
	private final ModelPart bone;

	public ThreeStomphiaModel(ModelPart root) {
		this.bone = root.getChild("bone");
	}

	@SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition group2 = bone.addOrReplaceChild("group2", CubeListBuilder.create(), PartPose.offset(2.0F, 0.0F, -4.0F));

		PartDefinition cube_r1 = group2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, 1.9619F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(3, 7).addBox(-1.5F, -1.5381F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -2.9619F, 6.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition group3 = group2.addOrReplaceChild("group3", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r2 = group3.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.995F, 0.7972F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, -0.3927F, -0.7854F, 0.0F));

		PartDefinition cube_r3 = group3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.9744F, -0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, -1.1781F, -0.7854F, 0.0F));

		PartDefinition cube_r4 = group3.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 8).addBox(-1.5F, -2.7972F, 1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, -1.1781F, 0.7854F, -3.1416F));

		PartDefinition cube_r5 = group3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -1.153F, -1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, -2.7489F, -0.7854F, 0.0F));

		PartDefinition group4 = group2.addOrReplaceChild("group4", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r6 = group4.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.995F, 0.7972F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, -0.3927F, 0.7854F, 0.0F));

		PartDefinition cube_r7 = group4.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.9744F, -0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, -1.1781F, 0.7854F, 0.0F));

		PartDefinition cube_r8 = group4.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 8).addBox(-1.5F, -2.7972F, 1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, -1.1781F, -0.7854F, -3.1416F));

		PartDefinition cube_r9 = group4.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -1.153F, -1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, -2.7489F, 0.7854F, 0.0F));

		PartDefinition group5 = group2.addOrReplaceChild("group5", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r10 = group5.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 5).mirror().addBox(-1.5F, -4.995F, -0.7972F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, 0.3927F, 0.7854F, 0.0F));

		PartDefinition cube_r11 = group5.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.9744F, 0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, 1.1781F, 0.7854F, 0.0F));

		PartDefinition cube_r12 = group5.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(0, 8).addBox(-1.5F, -2.7972F, -1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, 1.1781F, -0.7854F, -3.1416F));

		PartDefinition cube_r13 = group5.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -1.153F, 1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, 2.7489F, 0.7854F, 0.0F));

		PartDefinition group6 = group2.addOrReplaceChild("group6", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r14 = group6.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(0, 6).addBox(-1.5F, -3.995F, 0.7972F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, 2.7489F, 0.7854F, 3.1416F));

		PartDefinition cube_r15 = group6.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(0, 6).addBox(-1.5F, -3.9744F, -0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, 1.9635F, 0.7854F, -3.1416F));

		PartDefinition cube_r16 = group6.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(0, 8).mirror().addBox(-1.5F, -2.7972F, 1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, 1.9635F, -0.7854F, 0.0F));

		PartDefinition cube_r17 = group6.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(0, 6).addBox(-1.5F, -1.153F, -1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 1.5381F, 4.5F, 0.3927F, 0.7854F, 3.1416F));

		PartDefinition group12 = bone.addOrReplaceChild("group12", CubeListBuilder.create(), PartPose.offset(2.0F, 0.0F, -4.0F));

		PartDefinition cube_r18 = group12.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, 1.9619F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(3, 7).addBox(-1.5F, -1.5381F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -2.9619F, 8.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition group13 = group12.addOrReplaceChild("group13", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r19 = group13.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.995F, 0.7972F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, -0.3927F, -0.7854F, 0.0F));

		PartDefinition cube_r20 = group13.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.9744F, -0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, -1.1781F, -0.7854F, 0.0F));

		PartDefinition cube_r21 = group13.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(0, 8).addBox(-1.5F, -2.7972F, 1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, -1.1781F, 0.7854F, -3.1416F));

		PartDefinition cube_r22 = group13.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -1.153F, -1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, -2.7489F, -0.7854F, 0.0F));

		PartDefinition group14 = group12.addOrReplaceChild("group14", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r23 = group14.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.995F, 0.7972F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, -0.3927F, 0.7854F, 0.0F));

		PartDefinition cube_r24 = group14.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.9744F, -0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, -1.1781F, 0.7854F, 0.0F));

		PartDefinition cube_r25 = group14.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(0, 8).addBox(-1.5F, -2.7972F, 1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, -1.1781F, -0.7854F, -3.1416F));

		PartDefinition cube_r26 = group14.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -1.153F, -1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, -2.7489F, 0.7854F, 0.0F));

		PartDefinition group15 = group12.addOrReplaceChild("group15", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r27 = group15.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(0, 5).mirror().addBox(-1.5F, -4.995F, -0.7972F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, 0.3927F, 0.7854F, 0.0F));

		PartDefinition cube_r28 = group15.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.9744F, 0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, 1.1781F, 0.7854F, 0.0F));

		PartDefinition cube_r29 = group15.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(0, 8).addBox(-1.5F, -2.7972F, -1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, 1.1781F, -0.7854F, -3.1416F));

		PartDefinition cube_r30 = group15.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -1.153F, 1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, 2.7489F, 0.7854F, 0.0F));

		PartDefinition group = group12.addOrReplaceChild("group", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r31 = group.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(0, 6).addBox(-1.5F, -3.995F, 0.7972F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, 2.7489F, 0.7854F, 3.1416F));

		PartDefinition cube_r32 = group.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(0, 6).addBox(-1.5F, -3.9744F, -0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, 1.9635F, 0.7854F, -3.1416F));

		PartDefinition cube_r33 = group.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(0, 8).mirror().addBox(-1.5F, -2.7972F, 1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, 1.9635F, -0.7854F, 0.0F));

		PartDefinition cube_r34 = group.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(0, 6).addBox(-1.5F, -1.153F, -1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 1.5381F, 6.5F, 0.3927F, 0.7854F, 3.1416F));

		PartDefinition group7 = bone.addOrReplaceChild("group7", CubeListBuilder.create(), PartPose.offset(2.0F, 0.0F, -4.0F));

		PartDefinition cube_r35 = group7.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, 1.9619F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(3, 7).addBox(-1.5F, -1.5381F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -2.9619F, -0.5F, 0.0F, 1.5708F, 0.0F));

		PartDefinition group8 = group7.addOrReplaceChild("group8", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r36 = group8.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.995F, 0.7972F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r37 = group8.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.9744F, -0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, -1.1781F, 0.0F, 0.0F));

		PartDefinition cube_r38 = group8.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(0, 8).addBox(-1.5F, -2.7972F, 1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, -1.1781F, 0.0F, -3.1416F));

		PartDefinition cube_r39 = group8.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -1.153F, -1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, -2.7489F, 0.0F, 0.0F));

		PartDefinition group9 = group7.addOrReplaceChild("group9", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r40 = group9.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.995F, 0.7972F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, 0.0F, 1.5708F, 0.3927F));

		PartDefinition cube_r41 = group9.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.9744F, -0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, 0.0F, 1.5708F, 1.1781F));

		PartDefinition cube_r42 = group9.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(0, 8).addBox(-1.5F, -2.7972F, 1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, 0.0F, -1.5708F, 1.9635F));

		PartDefinition cube_r43 = group9.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -1.153F, -1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, 0.0F, 1.5708F, 2.7489F));

		PartDefinition group10 = group7.addOrReplaceChild("group10", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r44 = group10.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(0, 5).mirror().addBox(-1.5F, -4.995F, -0.7972F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, 0.0F, 1.5708F, -0.3927F));

		PartDefinition cube_r45 = group10.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -3.9744F, 0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, 0.0F, 1.5708F, -1.1781F));

		PartDefinition cube_r46 = group10.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(0, 8).addBox(-1.5F, -2.7972F, -1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, 0.0F, -1.5708F, -1.9635F));

		PartDefinition cube_r47 = group10.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-1.5F, -1.153F, 1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, 0.0F, 1.5708F, -2.7489F));

		PartDefinition group11 = group7.addOrReplaceChild("group11", CubeListBuilder.create(), PartPose.offset(-2.0F, -4.5F, 1.5F));

		PartDefinition cube_r48 = group11.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(0, 6).addBox(-1.5F, -3.995F, 0.7972F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, 2.7489F, 0.0F, 3.1416F));

		PartDefinition cube_r49 = group11.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(0, 6).addBox(-1.5F, -3.9744F, -0.847F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, 1.9635F, 0.0F, -3.1416F));

		PartDefinition cube_r50 = group11.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(0, 8).mirror().addBox(-1.5F, -2.7972F, 1.995F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, 1.9635F, 0.0F, 0.0F));

		PartDefinition cube_r51 = group11.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(0, 6).addBox(-1.5F, -1.153F, -1.9744F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.5381F, -2.0F, 0.3927F, 0.0F, 3.1416F));

		return LayerDefinition.create(meshdefinition, 16, 16);
	}

	@Override
	public void setupAnim(float p_170950_, float p_170951_, float p_170952_) {		
	    bone.yRot = p_170951_ * ((float) Math.PI / 180F);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}