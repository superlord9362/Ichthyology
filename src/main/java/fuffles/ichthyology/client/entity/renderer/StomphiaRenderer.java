package fuffles.ichthyology.client.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.client.ClientEvents;
import fuffles.ichthyology.client.entity.model.AquaticSessileModelBase;
import fuffles.ichthyology.client.entity.model.OneStomphiaModel;
import fuffles.ichthyology.client.entity.model.ThreeStomphiaModel;
import fuffles.ichthyology.client.entity.model.TwoStomphiaModel;
import fuffles.ichthyology.common.blocks.StomphiaBlock;
import fuffles.ichthyology.common.entity.block.StomphiaBlockEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;

public class StomphiaRenderer implements BlockEntityRenderer<StomphiaBlockEntity> {

	public static final ResourceLocation SKIN = new ResourceLocation(Ichthyology.ID, "textures/block/stomphia.png");

	private final AquaticSessileModelBase model1;
	private final AquaticSessileModelBase model2;
	private final AquaticSessileModelBase model3;

	public StomphiaRenderer(BlockEntityRendererProvider.Context ctx) {
		this.model1 = new OneStomphiaModel(ctx.bakeLayer(ClientEvents.ONE_STOMPHIA));
		this.model2 = new TwoStomphiaModel(ctx.bakeLayer(ClientEvents.TWO_STOMPHIA));
		this.model3 = new ThreeStomphiaModel(ctx.bakeLayer(ClientEvents.THREE_STOMPHIA));
	}

	@Override
	public void render(StomphiaBlockEntity pBlockEntity, float pPartialTick, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, int pPackedOverlay) {
	    BlockState blockState = pBlockEntity.getBlockState();
	    int stage = blockState.getValue(StomphiaBlock.STOMPHIA);

	    AquaticSessileModelBase model = getModel(stage);
	    RenderType renderType = getRenderType();

	    float rotation = (pBlockEntity.getBlockPos().hashCode() & 3) * 90.0F;
	    renderStomphia(pPoseStack, pBuffer, pPackedLight, model, renderType, rotation);
	}

	private AquaticSessileModelBase getModel(int stage) {
		return switch (stage) {
		case 2  -> model2;
		case 3  -> model3;
		default -> model1;
		};
	}

	public static RenderType getRenderType() {
		return RenderType.entityCutoutNoCullZOffset(SKIN);
	}

	public static void renderStomphia(PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, AquaticSessileModelBase model, RenderType renderType, float rotation) {
	    pPoseStack.pushPose();
	    pPoseStack.translate(0.5F, 1.5F, 0.5F);
	    pPoseStack.scale(-1F, -1F, 1F);
	    VertexConsumer vertexConsumer = pBuffer.getBuffer(renderType);
	    model.setupAnim(0.0F, rotation, 0.0F);
	    model.renderToBuffer(pPoseStack, vertexConsumer, pPackedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
	    pPoseStack.popPose();
	}
}