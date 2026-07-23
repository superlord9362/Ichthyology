package fuffles.ichthyology.common.world.level.levelgen.feature;

import com.mojang.serialization.Codec;

import fuffles.ichthyology.common.blocks.SeaWhipBlock;
import fuffles.ichthyology.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class SeaWhipFeature extends Feature<NoneFeatureConfiguration> {

	public SeaWhipFeature(Codec<NoneFeatureConfiguration> codec) {
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
		WorldGenLevel level = context.level();
		RandomSource random = context.random();
		BlockPos origin = context.origin();
		boolean placed = false;
		for (int i = 0; i < 25; i++) {
			BlockPos searchPos = origin.offset(random.nextInt(11) - 5, 0, random.nextInt(11) - 5);
			BlockPos ground = findGround(level, searchPos);
			if (ground == null) continue;
			BlockPos base = ground.above();
			if (!level.getFluidState(base).isSource()) continue;
			BlockState groundState = level.getBlockState(ground);
			if (groundState.is(net.minecraft.world.level.block.Blocks.MAGMA_BLOCK)) continue;
			if (level.getBlockState(base).is(ModBlocks.SEA_WHIP)) continue;
			if (!groundState.isFaceSturdy(level, ground, Direction.UP)) continue;
			int height = random.nextInt(3) + 1;
			boolean canPlace = true;
			for (int h = 0; h < height; h++) {
				BlockPos check = base.above(h);
				if (!level.getFluidState(check).isSource()) { 
					canPlace = false; 
					break; 
				}
				if (!level.getBlockState(check).canBeReplaced())  {
					canPlace = false; 
					break; 
				}
			}
			if (!canPlace) continue;
			for (int h = 0; h < height; h++) {
				BlockPos whipPos = base.above(h);
				int positionValue;
				if (height == 1) {
					positionValue = 2;
				} else if (h == height - 1) {
					positionValue = 2;
				} else if (h == 0) {
					positionValue = 0;
				} else {
					positionValue = 1;
				}
				level.setBlock(whipPos, ModBlocks.SEA_WHIP.defaultBlockState().setValue(SeaWhipBlock.POSITION, positionValue), 2);
				placed = true;
			}
		}
		return placed;
	}

	private BlockPos findGround(WorldGenLevel level, BlockPos start) {
		BlockPos.MutableBlockPos pos = start.mutable();
		for (int y = start.getY(); y > level.getMinBuildHeight(); y--) {
			pos.setY(y);
			BlockState state = level.getBlockState(pos);
			if (state.is(ModBlocks.SEA_WHIP)) continue;
			if (state.is(BlockTags.ICE)) continue;
			if (state.is(Blocks.PACKED_ICE)) continue;
			if (state.is(Blocks.BLUE_ICE)) continue;
			if (state.canBeReplaced() || !state.isFaceSturdy(level, pos, Direction.UP)) continue;
			return pos.immutable();
		}
		return null;
	}
}