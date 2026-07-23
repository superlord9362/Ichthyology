package fuffles.ichthyology.common.world.level.levelgen.feature;

import com.mojang.serialization.Codec;

import fuffles.ichthyology.common.blocks.RedAntarcticStarfishBlock;
import fuffles.ichthyology.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.CountConfiguration;

public class AntarcticBrittleStarFeature extends Feature<CountConfiguration> {

	public AntarcticBrittleStarFeature(Codec<CountConfiguration> codec) {
		super(codec);
	}
	
	@Override
	public boolean place(FeaturePlaceContext<CountConfiguration> context) {
	    int placed = 0;
	    RandomSource random = context.random();
	    WorldGenLevel level = context.level();
	    BlockPos origin = context.origin();
	    int count = context.config().count().sample(random);
	    int chunkMinX = origin.getX() & ~15;
	    int chunkMinZ = origin.getZ() & ~15;
	    for (int i = 0; i < count; i++) {
	        int x = chunkMinX + random.nextInt(16);
	        int z = chunkMinZ + random.nextInt(16);
	        int y = level.getHeight(Heightmap.Types.OCEAN_FLOOR, x, z);
	        BlockPos pos = new BlockPos(x, y, z);
			BlockState blockstate = ModBlocks.ANTARCTIC_BRITTLE_STAR.defaultBlockState().setValue(RedAntarcticStarfishBlock.ROTATION, random.nextInt(16));
	        if (level.getBlockState(pos).is(Blocks.WATER) && blockstate.canSurvive(level, pos)) {
	            level.setBlock(pos, blockstate, 2);
	            placed++;
	        }
	    }
	    return placed > 0;
	}
}