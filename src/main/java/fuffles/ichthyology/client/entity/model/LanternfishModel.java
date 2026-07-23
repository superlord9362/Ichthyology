package fuffles.ichthyology.client.entity.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import fuffles.ichthyology.common.entity.Lanternfish;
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
public class LanternfishModel extends EntityModel<Lanternfish> {
	private final ModelPart Body;
	private final ModelPart bone3;
	private final ModelPart bone4;
	private final ModelPart bone5;
	private final ModelPart bone6;
	private final ModelPart bone8;
	private final ModelPart Pectoral_f_r;
	private final ModelPart Pectoral_f_l;
	private final ModelPart Tail_f;

	public LanternfishModel(ModelPart root) {
		this.Body = root.getChild("Body");
		this.bone3 = this.Body.getChild("bone3");
		this.bone4 = this.Body.getChild("bone4");
		this.bone5 = this.Body.getChild("bone5");
		this.bone6 = this.Body.getChild("bone6");
		this.bone8 = this.Body.getChild("bone8");
		this.Pectoral_f_r = this.Body.getChild("Pectoral_f_r");
		this.Pectoral_f_l = this.Body.getChild("Pectoral_f_l");
		this.Tail_f = this.Body.getChild("Tail_f");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 1).addBox(-0.5F, -1.0F, -2.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 23.0F, -2.0F));

		PartDefinition bone3 = Body.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(9, 2).addBox(0.0F, -1.5F, 0.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 0.5F));

		PartDefinition bone4 = Body.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(14, 3).addBox(0.0F, -0.5F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 3.0F));

		PartDefinition bone5 = Body.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(14, 5).addBox(0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, 3.0F));

		PartDefinition bone6 = Body.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(0, 4).addBox(0.053F, -0.128F, 0.0574F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.25F, 1.0F, 0.0F));

		PartDefinition bone8 = Body.addOrReplaceChild("bone8", CubeListBuilder.create().texOffs(0, 4).mirror().addBox(-0.053F, -0.128F, 0.0574F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-0.25F, 1.0F, 0.0F));

		PartDefinition Pectoral_f_r = Body.addOrReplaceChild("Pectoral_f_r", CubeListBuilder.create().texOffs(0, 3).addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.25F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Pectoral_f_l = Body.addOrReplaceChild("Pectoral_f_l", CubeListBuilder.create().texOffs(0, 3).mirror().addBox(-1.0F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.25F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Tail_f = Body.addOrReplaceChild("Tail_f", CubeListBuilder.create().texOffs(9, -3).addBox(0.0F, -1.5F, 0.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.5F, 4.0F));

		return LayerDefinition.create(meshdefinition, 16, 16);
	}

	@Override
	public void setupAnim(Lanternfish entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		float f = 0F;
		if (!entity.isInWater()) {
			f = 1.5F;
		}
		this.Body.x = 0.5F * Mth.sin(0.3F * ageInTicks);
		this.Body.z = 0.75F * Mth.sin(0.6F * ageInTicks) - 1.5F;
		this.Body.zRot = f;
		this.Body.xRot = headPitch * ((float)Math.PI / 180F);
		this.Body.yRot = netHeadYaw * ((float)Math.PI / 180F);
		this.Tail_f.yRot = 0.45F * Mth.sin(0.75F * ageInTicks);
		this.Pectoral_f_l.yRot = (0.425F * Mth.sin(0.4F * ageInTicks)) + 0.625F;
		this.Pectoral_f_r.yRot = (-0.425F * Mth.sin(0.4F * ageInTicks)) - 0.625F;
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}