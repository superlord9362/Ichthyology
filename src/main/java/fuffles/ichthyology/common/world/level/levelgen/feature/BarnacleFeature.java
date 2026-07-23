package fuffles.ichthyology.common.world.level.levelgen.feature;

import java.util.ArrayList;
import java.util.List;

import com.mojang.serialization.Codec;

import fuffles.ichthyology.common.blocks.BarnacleBlock;
import fuffles.ichthyology.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class BarnacleFeature extends Feature<NoneFeatureConfiguration> {

	private static final int SEARCH_DEPTH = 8;
	private static final int EXTRA_FACE_ODDS = 3;
	
	public BarnacleFeature(Codec<NoneFeatureConfiguration> pCodec) {
		super(pCodec);
	}

	@Override
	public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
		WorldGenLevel level = context.level();
		RandomSource random = context.random();	
		BlockPos.MutableBlockPos pos = context.origin().mutable();
		
		BlockPos target = null;
		List<Direction> attachable = null;
		
		for (int i = 0; i < SEARCH_DEPTH && pos.getY() > level.getMinBuildHeight(); i++, pos.move(Direction.DOWN)) {
			BlockState state = level.getBlockState(pos);
			if (!isReplaceableSpace(state)) continue;
			List<Direction> faces = attachableFaces(level, pos);
			if (!faces.isEmpty()) {
				target = pos.immutable();
				attachable = faces;
				break;
			}
		}
		if (target == null) {
			return false;
		}
		BlockState here = level.getBlockState(target);
		boolean waterlogged = here.getFluidState().is(FluidTags.WATER);
		int stage = 1 + random.nextInt(4);
		
		BlockState barnacle = ModBlocks.BARNACLE.defaultBlockState().setValue(BarnacleBlock.STAGE, stage).setValue(BarnacleBlock.WATERLOGGED, waterlogged);
		
		for (int i = 0; i < attachable.size(); i++) {
			Direction dir = attachable.get(i);
			if (i == 0 || random.nextInt(EXTRA_FACE_ODDS) == 0) {
				barnacle = barnacle.setValue(BarnacleBlock.faceProperty(dir), true);
			}
		}
		level.setBlock(target, barnacle, 2);
		return true;
	}
	
    private static List<Direction> attachableFaces(WorldGenLevel level, BlockPos pos) {
        List<Direction> result = new ArrayList<>(6);
        for (Direction dir : Direction.values()) {
            BlockPos support = pos.relative(dir);
            BlockState supportState = level.getBlockState(support);
            if (isValidSurface(supportState) && BarnacleBlock.canAttach(level, pos, dir)) {
                result.add(dir);
            }
        }
        return result;
    }
	
	private static boolean isReplaceableSpace(BlockState state) {
		return state.isAir() || state.getFluidState().is(FluidTags.WATER);
	}
	
	private static boolean isValidSurface(BlockState state) {
		return state.is(BlockTags.BASE_STONE_OVERWORLD) || state.is(Blocks.MANGROVE_ROOTS) || state.is(BlockTags.LOGS) || state.is(BlockTags.PLANKS);
	}

}
