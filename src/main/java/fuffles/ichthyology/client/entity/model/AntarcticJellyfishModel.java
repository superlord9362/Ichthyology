package fuffles.ichthyology.client.entity.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import fuffles.ichthyology.common.entity.AntarcticJellyfish;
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
public class AntarcticJellyfishModel extends EntityModel<AntarcticJellyfish> {
	private final ModelPart root;
	private final ModelPart gut;
	private final ModelPart Oral_arm;
	private final ModelPart Oral_arm3;
	private final ModelPart Oral_arm2;
	private final ModelPart Oral_arm4;
	private final ModelPart bell;
	private final ModelPart bell_bottom;
	private final ModelPart bell_top;
	private final ModelPart tentacle_R_P1_1;
	private final ModelPart tentacle_R_P2_1;
	private final ModelPart tentacle_R_P3_1;
	private final ModelPart tentacle_R_P1_2;
	private final ModelPart tentacle_R_P2_2;
	private final ModelPart tentacle_R_P3_2;
	private final ModelPart tentacle_R_P1_3;
	private final ModelPart tentacle_R_P2_3;
	private final ModelPart tentacle_R_P3_3;
	private final ModelPart tentacle_L_P1_1;
	private final ModelPart tentacle_L_P2_1;
	private final ModelPart tentacle_L_P3_1;
	private final ModelPart tentacle_L_P1_2;
	private final ModelPart tentacle_L_P2_2;
	private final ModelPart tentacle_L_P3_2;
	private final ModelPart tentacle_L_P1_3;
	private final ModelPart tentacle_L_P2_3;
	private final ModelPart tentacle_L_P3_3;
	private final ModelPart tentacle_B_P1_1;
	private final ModelPart tentacle_B_P2_1;
	private final ModelPart tentacle_B_P3_1;
	private final ModelPart tentacle_B_P1_2;
	private final ModelPart tentacle_B_P2_2;
	private final ModelPart tentacle_B_P3_2;
	private final ModelPart tentacle_B_P1_3;
	private final ModelPart tentacle_B_P2_3;
	private final ModelPart tentacle_B_P3_3;
	private final ModelPart tentacle_F_P1_1;
	private final ModelPart tentacle_F_P2_1;
	private final ModelPart tentacle_F_P3_1;
	private final ModelPart tentacle_F_P1_2;
	private final ModelPart tentacle_F_P2_2;
	private final ModelPart tentacle_F_P3_2;
	private final ModelPart tentacle_F_P1_3;
	private final ModelPart tentacle_F_P2_3;
	private final ModelPart tentacle_F_P3_3;

	public AntarcticJellyfishModel(ModelPart root) {
		this.root = root.getChild("root");
		this.gut = this.root.getChild("gut");
		this.Oral_arm = this.gut.getChild("Oral_arm");
		this.Oral_arm3 = this.gut.getChild("Oral_arm3");
		this.Oral_arm2 = this.gut.getChild("Oral_arm2");
		this.Oral_arm4 = this.gut.getChild("Oral_arm4");
		this.bell = this.root.getChild("bell");
		this.bell_bottom = this.bell.getChild("bell_bottom");
		this.bell_top = this.bell_bottom.getChild("bell_top");
		this.tentacle_R_P1_1 = this.bell_bottom.getChild("tentacle_R_P1_1");
		this.tentacle_R_P2_1 = this.tentacle_R_P1_1.getChild("tentacle_R_P2_1");
		this.tentacle_R_P3_1 = this.tentacle_R_P2_1.getChild("tentacle_R_P3_1");
		this.tentacle_R_P1_2 = this.bell_bottom.getChild("tentacle_R_P1_2");
		this.tentacle_R_P2_2 = this.tentacle_R_P1_2.getChild("tentacle_R_P2_2");
		this.tentacle_R_P3_2 = this.tentacle_R_P2_2.getChild("tentacle_R_P3_2");
		this.tentacle_R_P1_3 = this.bell_bottom.getChild("tentacle_R_P1_3");
		this.tentacle_R_P2_3 = this.tentacle_R_P1_3.getChild("tentacle_R_P2_3");
		this.tentacle_R_P3_3 = this.tentacle_R_P2_3.getChild("tentacle_R_P3_3");
		this.tentacle_L_P1_1 = this.bell_bottom.getChild("tentacle_L_P1_1");
		this.tentacle_L_P2_1 = this.tentacle_L_P1_1.getChild("tentacle_L_P2_1");
		this.tentacle_L_P3_1 = this.tentacle_L_P2_1.getChild("tentacle_L_P3_1");
		this.tentacle_L_P1_2 = this.bell_bottom.getChild("tentacle_L_P1_2");
		this.tentacle_L_P2_2 = this.tentacle_L_P1_2.getChild("tentacle_L_P2_2");
		this.tentacle_L_P3_2 = this.tentacle_L_P2_2.getChild("tentacle_L_P3_2");
		this.tentacle_L_P1_3 = this.bell_bottom.getChild("tentacle_L_P1_3");
		this.tentacle_L_P2_3 = this.tentacle_L_P1_3.getChild("tentacle_L_P2_3");
		this.tentacle_L_P3_3 = this.tentacle_L_P2_3.getChild("tentacle_L_P3_3");
		this.tentacle_B_P1_1 = this.bell_bottom.getChild("tentacle_B_P1_1");
		this.tentacle_B_P2_1 = this.tentacle_B_P1_1.getChild("tentacle_B_P2_1");
		this.tentacle_B_P3_1 = this.tentacle_B_P2_1.getChild("tentacle_B_P3_1");
		this.tentacle_B_P1_2 = this.bell_bottom.getChild("tentacle_B_P1_2");
		this.tentacle_B_P2_2 = this.tentacle_B_P1_2.getChild("tentacle_B_P2_2");
		this.tentacle_B_P3_2 = this.tentacle_B_P2_2.getChild("tentacle_B_P3_2");
		this.tentacle_B_P1_3 = this.bell_bottom.getChild("tentacle_B_P1_3");
		this.tentacle_B_P2_3 = this.tentacle_B_P1_3.getChild("tentacle_B_P2_3");
		this.tentacle_B_P3_3 = this.tentacle_B_P2_3.getChild("tentacle_B_P3_3");
		this.tentacle_F_P1_1 = this.bell_bottom.getChild("tentacle_F_P1_1");
		this.tentacle_F_P2_1 = this.tentacle_F_P1_1.getChild("tentacle_F_P2_1");
		this.tentacle_F_P3_1 = this.tentacle_F_P2_1.getChild("tentacle_F_P3_1");
		this.tentacle_F_P1_2 = this.bell_bottom.getChild("tentacle_F_P1_2");
		this.tentacle_F_P2_2 = this.tentacle_F_P1_2.getChild("tentacle_F_P2_2");
		this.tentacle_F_P3_2 = this.tentacle_F_P2_2.getChild("tentacle_F_P3_2");
		this.tentacle_F_P1_3 = this.bell_bottom.getChild("tentacle_F_P1_3");
		this.tentacle_F_P2_3 = this.tentacle_F_P1_3.getChild("tentacle_F_P2_3");
		this.tentacle_F_P3_3 = this.tentacle_F_P2_3.getChild("tentacle_F_P3_3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition gut = root.addOrReplaceChild("gut", CubeListBuilder.create().texOffs(20, 11).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.5F, 0.0F));

		PartDefinition Oral_arm = gut.addOrReplaceChild("Oral_arm", CubeListBuilder.create().texOffs(28, 0).addBox(-2.0F, 0.0F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, 1.0F, 0.25F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Oral_arm3 = gut.addOrReplaceChild("Oral_arm3", CubeListBuilder.create().texOffs(28, 0).addBox(-2.0F, 0.0F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, 1.0F, -0.25F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Oral_arm2 = gut.addOrReplaceChild("Oral_arm2", CubeListBuilder.create().texOffs(28, 0).mirror().addBox(0.0F, 0.0F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.25F, 1.0F, 0.25F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Oral_arm4 = gut.addOrReplaceChild("Oral_arm4", CubeListBuilder.create().texOffs(28, 0).mirror().addBox(0.0F, 0.0F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.25F, 1.0F, -0.25F, 0.0F, 0.7854F, 0.0F));

		PartDefinition bell = root.addOrReplaceChild("bell", CubeListBuilder.create(), PartPose.offset(0.0F, -2.0F, 0.0F));

		PartDefinition bell_bottom = bell.addOrReplaceChild("bell_bottom", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -2.0F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.0F, 0.0F));

		PartDefinition bell_top = bell_bottom.addOrReplaceChild("bell_top", CubeListBuilder.create().texOffs(0, 10).addBox(-2.5F, -0.5F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.5F, 0.0F));

		PartDefinition tentacle_R_P1_1 = bell_bottom.addOrReplaceChild("tentacle_R_P1_1", CubeListBuilder.create().texOffs(0, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.75F, 0.0F, 2.0F));

		PartDefinition tentacle_R_P2_1 = tentacle_R_P1_1.addOrReplaceChild("tentacle_R_P2_1", CubeListBuilder.create().texOffs(19, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_R_P3_1 = tentacle_R_P2_1.addOrReplaceChild("tentacle_R_P3_1", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, 0.0F, -0.5F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_R_P1_2 = bell_bottom.addOrReplaceChild("tentacle_R_P1_2", CubeListBuilder.create().texOffs(0, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.75F, 0.0F, 0.0F));

		PartDefinition tentacle_R_P2_2 = tentacle_R_P1_2.addOrReplaceChild("tentacle_R_P2_2", CubeListBuilder.create().texOffs(19, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_R_P3_2 = tentacle_R_P2_2.addOrReplaceChild("tentacle_R_P3_2", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, 0.0F, -0.5F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_R_P1_3 = bell_bottom.addOrReplaceChild("tentacle_R_P1_3", CubeListBuilder.create().texOffs(0, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.75F, 0.0F, -2.0F));

		PartDefinition tentacle_R_P2_3 = tentacle_R_P1_3.addOrReplaceChild("tentacle_R_P2_3", CubeListBuilder.create().texOffs(19, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_R_P3_3 = tentacle_R_P2_3.addOrReplaceChild("tentacle_R_P3_3", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, 0.0F, -0.5F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_L_P1_1 = bell_bottom.addOrReplaceChild("tentacle_L_P1_1", CubeListBuilder.create().texOffs(0, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.75F, 0.0F, 2.0F));

		PartDefinition tentacle_L_P2_1 = tentacle_L_P1_1.addOrReplaceChild("tentacle_L_P2_1", CubeListBuilder.create().texOffs(19, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_L_P3_1 = tentacle_L_P2_1.addOrReplaceChild("tentacle_L_P3_1", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, 0.0F, -0.5F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_L_P1_2 = bell_bottom.addOrReplaceChild("tentacle_L_P1_2", CubeListBuilder.create().texOffs(0, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.75F, 0.0F, 0.0F));

		PartDefinition tentacle_L_P2_2 = tentacle_L_P1_2.addOrReplaceChild("tentacle_L_P2_2", CubeListBuilder.create().texOffs(19, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_L_P3_2 = tentacle_L_P2_2.addOrReplaceChild("tentacle_L_P3_2", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, 0.0F, -0.5F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_L_P1_3 = bell_bottom.addOrReplaceChild("tentacle_L_P1_3", CubeListBuilder.create().texOffs(0, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.75F, 0.0F, -2.0F));

		PartDefinition tentacle_L_P2_3 = tentacle_L_P1_3.addOrReplaceChild("tentacle_L_P2_3", CubeListBuilder.create().texOffs(19, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_L_P3_3 = tentacle_L_P2_3.addOrReplaceChild("tentacle_L_P3_3", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, 0.0F, -0.5F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_B_P1_1 = bell_bottom.addOrReplaceChild("tentacle_B_P1_1", CubeListBuilder.create().texOffs(0, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, 2.75F, 0.0F, -1.5708F, 0.0F));

		PartDefinition tentacle_B_P2_1 = tentacle_B_P1_1.addOrReplaceChild("tentacle_B_P2_1", CubeListBuilder.create().texOffs(19, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_B_P3_1 = tentacle_B_P2_1.addOrReplaceChild("tentacle_B_P3_1", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, 0.0F, -0.5F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_B_P1_2 = bell_bottom.addOrReplaceChild("tentacle_B_P1_2", CubeListBuilder.create().texOffs(0, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.75F, 0.0F, -1.5708F, 0.0F));

		PartDefinition tentacle_B_P2_2 = tentacle_B_P1_2.addOrReplaceChild("tentacle_B_P2_2", CubeListBuilder.create().texOffs(19, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_B_P3_2 = tentacle_B_P2_2.addOrReplaceChild("tentacle_B_P3_2", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, 0.0F, -0.5F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_B_P1_3 = bell_bottom.addOrReplaceChild("tentacle_B_P1_3", CubeListBuilder.create().texOffs(0, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 2.75F, 0.0F, -1.5708F, 0.0F));

		PartDefinition tentacle_B_P2_3 = tentacle_B_P1_3.addOrReplaceChild("tentacle_B_P2_3", CubeListBuilder.create().texOffs(19, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_B_P3_3 = tentacle_B_P2_3.addOrReplaceChild("tentacle_B_P3_3", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, 0.0F, -0.5F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_F_P1_1 = bell_bottom.addOrReplaceChild("tentacle_F_P1_1", CubeListBuilder.create().texOffs(0, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, -2.75F, 0.0F, -1.5708F, 0.0F));

		PartDefinition tentacle_F_P2_1 = tentacle_F_P1_1.addOrReplaceChild("tentacle_F_P2_1", CubeListBuilder.create().texOffs(19, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_F_P3_1 = tentacle_F_P2_1.addOrReplaceChild("tentacle_F_P3_1", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, 0.0F, -0.5F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_F_P1_2 = bell_bottom.addOrReplaceChild("tentacle_F_P1_2", CubeListBuilder.create().texOffs(0, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -2.75F, 0.0F, -1.5708F, 0.0F));

		PartDefinition tentacle_F_P2_2 = tentacle_F_P1_2.addOrReplaceChild("tentacle_F_P2_2", CubeListBuilder.create().texOffs(19, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_F_P3_2 = tentacle_F_P2_2.addOrReplaceChild("tentacle_F_P3_2", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, 0.0F, -0.5F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_F_P1_3 = bell_bottom.addOrReplaceChild("tentacle_F_P1_3", CubeListBuilder.create().texOffs(0, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, -2.75F, 0.0F, -1.5708F, 0.0F));

		PartDefinition tentacle_F_P2_3 = tentacle_F_P1_3.addOrReplaceChild("tentacle_F_P2_3", CubeListBuilder.create().texOffs(19, -1).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition tentacle_F_P3_3 = tentacle_F_P2_3.addOrReplaceChild("tentacle_F_P3_3", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, 0.0F, -0.5F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 16);
	}
	
	public float interpolatedPulsePhase;

	@Override
	public void setupAnim(AntarcticJellyfish entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		 int idHash = entity.getId();
		    float entityPhase = (idHash % 100) * 0.0628F;

		    float pulseAmt = this.interpolatedPulsePhase;

		    this.root.xRot = headPitch * Mth.DEG_TO_RAD;
		    this.root.yRot = (netHeadYaw * Mth.DEG_TO_RAD) + (-0.05F * Mth.sin(0.1F * ageInTicks));

		    float scaleXZ = 1.0F - 0.15F * pulseAmt;
		    float scaleY  = 1.0F + 0.20F * pulseAmt;
		    bell_bottom.xScale = scaleXZ;
		    bell_bottom.zScale = scaleXZ;
		    bell_bottom.yScale = scaleY;
		    bell_top.xScale = scaleXZ;
		    bell_top.zScale = scaleXZ;

		    bell.y = -2.0F - pulseAmt * 1.0F;

		    float armSwing = pulseAmt * 0.35F;
		    Oral_arm.yRot  = 0.7854F + armSwing;
		    Oral_arm3.yRot = -0.7854F - armSwing;
		    Oral_arm2.yRot = -0.7854F - armSwing;
		    Oral_arm4.yRot = 0.7854F + armSwing;

		    float speedFactor = Mth.clamp(limbSwingAmount * 4.0F, 0.3F, 1.0F);

		    animateTentacle(tentacle_R_P1_1, tentacle_R_P2_1, tentacle_R_P3_1, ageInTicks, speedFactor, pulseAmt, entityPhase + 0.00F);
		    animateTentacle(tentacle_R_P1_2, tentacle_R_P2_2, tentacle_R_P3_2, ageInTicks, speedFactor, pulseAmt, entityPhase + 2.10F);
		    animateTentacle(tentacle_R_P1_3, tentacle_R_P2_3, tentacle_R_P3_3, ageInTicks, speedFactor, pulseAmt, entityPhase + 4.20F);

		    animateTentacle(tentacle_L_P1_1, tentacle_L_P2_1, tentacle_L_P3_1, ageInTicks, speedFactor, pulseAmt, entityPhase + 1.05F);
		    animateTentacle(tentacle_L_P1_2, tentacle_L_P2_2, tentacle_L_P3_2, ageInTicks, speedFactor, pulseAmt, entityPhase + 3.15F);
		    animateTentacle(tentacle_L_P1_3, tentacle_L_P2_3, tentacle_L_P3_3, ageInTicks, speedFactor, pulseAmt, entityPhase + 5.25F);

		    animateTentacle(tentacle_B_P1_1, tentacle_B_P2_1, tentacle_B_P3_1, ageInTicks, speedFactor, pulseAmt, entityPhase + 1.57F);
		    animateTentacle(tentacle_B_P1_2, tentacle_B_P2_2, tentacle_B_P3_2, ageInTicks, speedFactor, pulseAmt, entityPhase + 3.67F);
		    animateTentacle(tentacle_B_P1_3, tentacle_B_P2_3, tentacle_B_P3_3, ageInTicks, speedFactor, pulseAmt, entityPhase + 5.77F);

		    animateTentacle(tentacle_F_P1_1, tentacle_F_P2_1, tentacle_F_P3_1, ageInTicks, speedFactor, pulseAmt, entityPhase + 0.52F);
		    animateTentacle(tentacle_F_P1_2, tentacle_F_P2_2, tentacle_F_P3_2, ageInTicks, speedFactor, pulseAmt, entityPhase + 2.62F);
		    animateTentacle(tentacle_F_P1_3, tentacle_F_P2_3, tentacle_F_P3_3, ageInTicks, speedFactor, pulseAmt, entityPhase + 4.72F);
	}
	
	private float tentacleWave(float ageInTicks, float speedFactor, float phase, float delay, float amp) {
	    float t = ageInTicks * (0.10F + 0.05F * speedFactor) + phase - delay;
	    return Mth.sin(t) * amp;
	}

	private void animateTentacle(ModelPart p1, ModelPart p2, ModelPart p3, float ageInTicks, float speedFactor, float pulseAmt, float phase) {
	    p1.xRot = tentacleWave(ageInTicks, speedFactor, phase, 0.0F, 0.12F) + pulseAmt * 0.10F;
	    p1.zRot = tentacleWave(ageInTicks, speedFactor, phase + 1.7F, 0.0F, 0.08F);

	    p2.xRot = tentacleWave(ageInTicks, speedFactor, phase, 3.0F, 0.22F) + pulseAmt * 0.05F;
	    p2.zRot = tentacleWave(ageInTicks, speedFactor, phase + 1.7F, 3.0F, 0.14F);

	    p3.xRot = tentacleWave(ageInTicks, speedFactor, phase, 6.0F, 0.34F);
	    p3.zRot = tentacleWave(ageInTicks, speedFactor, phase + 1.7F, 6.0F, 0.20F);
	}
	
	private static final float PULSE_PERIOD = 40.0F; 
	private static final float CONTRACT_FRACTION = 0.28F; 

	private float bellPulsePhase(float ageInTicks, float speedFactor) {
	    float period = PULSE_PERIOD / (0.7F + 0.3F * speedFactor);
	    float t = (ageInTicks % period) / period;
	    if (t < CONTRACT_FRACTION) {
	        float ct = t / CONTRACT_FRACTION;
	        float f = 1.0F - ct;
	        return 1.0F - f * f * f;
	    } else {
	        float rt = (t - CONTRACT_FRACTION) / (1.0F - CONTRACT_FRACTION);
	        return 1.0F - (-(Mth.cos(Mth.PI * rt) - 1.0F) / 2.0F);
	    }
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
