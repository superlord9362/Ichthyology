package fuffles.ichthyology.client.entity.renderer;

import java.util.Map;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import fuffles.ichthyology.Ichthyology;
import fuffles.ichthyology.client.ClientEvents;
import fuffles.ichthyology.client.entity.model.AntarcticBrittleStarModel;
import fuffles.ichthyology.client.entity.model.AquaticSessileModelBase;
import fuffles.ichthyology.client.entity.model.RedAntarcticStarfishModel;
import fuffles.ichthyology.common.blocks.RedAntarcticStarfishBlock;
import fuffles.ichthyology.common.entity.block.RedAntarcticStarfishBlockEntity;
import net.minecraft.Util;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RotationSegment;

public class RedAntarcticStarfishRenderer implements BlockEntityRenderer<RedAntarcticStarfishBlockEntity> {
	private final Map<RedAntarcticStarfishBlock.Type, AquaticSessileModelBase> starfishModelByType;
	public static final Map<RedAntarcticStarfishBlock.Type, ResourceLocation> SKIN_BY_TYPE = Util.make(Maps.newHashMap(), (type) -> {
		type.put(RedAntarcticStarfishBlock.Types.RED, new ResourceLocation(Ichthyology.ID, "textures/block/red_antarctic_starfish_red.png"));
		type.put(RedAntarcticStarfishBlock.Types.ORANGE, new ResourceLocation(Ichthyology.ID, "textures/block/red_antarctic_starfish_orange.png"));
		type.put(RedAntarcticStarfishBlock.Types.PINK, new ResourceLocation(Ichthyology.ID, "textures/block/red_antarctic_starfish_pink.png"));
		type.put(RedAntarcticStarfishBlock.Types.PURPLE, new ResourceLocation(Ichthyology.ID, "textures/block/red_antarctic_starfish_purple.png"));
		type.put(RedAntarcticStarfishBlock.Types.BRITTLE_STAR, new ResourceLocation(Ichthyology.ID, "textures/block/antarctic_brittle_star_1.png"));
	});
	public static final ResourceLocation[] BRITTLE_STAR_SKINS = new ResourceLocation[] {
		new ResourceLocation(Ichthyology.ID, "textures/block/antarctic_brittle_star_1.png"),
		new ResourceLocation(Ichthyology.ID, "textures/block/antarctic_brittle_star_2.png"),
		new ResourceLocation(Ichthyology.ID, "textures/block/antarctic_brittle_star_3.png"),
		new ResourceLocation(Ichthyology.ID, "textures/block/antarctic_brittle_star_4.png"),
		new ResourceLocation(Ichthyology.ID, "textures/block/antarctic_brittle_star_5.png"),
		new ResourceLocation(Ichthyology.ID, "textures/block/antarctic_brittle_star_6.png"),
	};

	public static Map<RedAntarcticStarfishBlock.Type, AquaticSessileModelBase> createStarfishRenderers(EntityModelSet p_173662_) {
		ImmutableMap.Builder<RedAntarcticStarfishBlock.Type, AquaticSessileModelBase> builder = ImmutableMap.builder();
		builder.put(RedAntarcticStarfishBlock.Types.RED, new RedAntarcticStarfishModel(p_173662_.bakeLayer(ClientEvents.RED_ANTARCTIC_STARFISH)));
		builder.put(RedAntarcticStarfishBlock.Types.ORANGE, new RedAntarcticStarfishModel(p_173662_.bakeLayer(ClientEvents.RED_ANTARCTIC_STARFISH)));
		builder.put(RedAntarcticStarfishBlock.Types.PINK, new RedAntarcticStarfishModel(p_173662_.bakeLayer(ClientEvents.RED_ANTARCTIC_STARFISH)));
		builder.put(RedAntarcticStarfishBlock.Types.PURPLE, new RedAntarcticStarfishModel(p_173662_.bakeLayer(ClientEvents.RED_ANTARCTIC_STARFISH)));
		builder.put(RedAntarcticStarfishBlock.Types.BRITTLE_STAR, new AntarcticBrittleStarModel(p_173662_.bakeLayer(ClientEvents.ANTARCTIC_BRITTLE_STAR)));
		return builder.build();
	}
	
	public RedAntarcticStarfishRenderer(BlockEntityRendererProvider.Context p_173660_) {
		this.starfishModelByType = createStarfishRenderers(p_173660_.getModelSet());
	}
	
	@Override
	public void render(RedAntarcticStarfishBlockEntity pBlockEntity, float pPartialTick, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, int pPackedOverlay) {
		float f = 0;
		BlockState blocktate = pBlockEntity.getBlockState();
		int i = blocktate.getValue(RedAntarcticStarfishBlock.ROTATION);
		float f1 = RotationSegment.convertToDegrees(i);
		RedAntarcticStarfishBlock.Type starfishblock$type = ((RedAntarcticStarfishBlock)blocktate.getBlock()).getType();
		AquaticSessileModelBase aquaticsessilemodelbase = this.starfishModelByType.get(starfishblock$type);
		RenderType rendertype = getStarfishRenderType(starfishblock$type, pBlockEntity.getBlockPos());
		renderStarfish(blocktate, f1, f, pPoseStack, pBuffer, pPackedLight, aquaticsessilemodelbase, rendertype);
	}
	
	public static RenderType getStarfishRenderType(RedAntarcticStarfishBlock.Type p_112524_, BlockPos pos) {
		if (p_112524_ == RedAntarcticStarfishBlock.Types.BRITTLE_STAR) {
			int index = Math.floorMod(pos.hashCode(), BRITTLE_STAR_SKINS.length);
			return RenderType.entityCutoutNoCullZOffset(BRITTLE_STAR_SKINS[index]);
		}
		ResourceLocation resourcelocation = SKIN_BY_TYPE.get(p_112524_);
		return RenderType.entityCutoutNoCullZOffset(resourcelocation);
	}

	public static RenderType getStarfishRenderType(RedAntarcticStarfishBlock.Type p_112524_) {
		return getStarfishRenderType(p_112524_, BlockPos.ZERO);
	}

	public static void renderStarfish(BlockState p_112534_, float p_173665_, float p_173666_, PoseStack p_173667_, MultiBufferSource p_173668_, int p_173669_, AquaticSessileModelBase p_173670_, RenderType p_173671_) {
	    p_173667_.pushPose();
	    p_173667_.translate(0.5F, 1.5F, 0.5F);
	    p_173667_.scale(-1F, -1F, 1F);
	    VertexConsumer vertexconsumer = p_173668_.getBuffer(p_173671_);
	    p_173670_.setupAnim(p_173666_, p_173665_, 0.0F);
	    p_173670_.renderToBuffer(p_173667_, vertexconsumer, p_173669_, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
	    p_173667_.popPose();
	}
	
}