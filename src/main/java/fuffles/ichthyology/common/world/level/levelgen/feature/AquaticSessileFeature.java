package fuffles.ichthyology.common.world.level.levelgen.feature;

import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.CountConfiguration;

public class AquaticSessileFeature extends Feature<CountConfiguration> {

	Block sessileBlock;

	public AquaticSessileFeature(Codec<CountConfiguration> p_66754_, Block sessileBlock) {
		super(p_66754_);
		this.sessileBlock = sessileBlock;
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
	        BlockState state = sessileBlock.defaultBlockState();
	        if (level.getBlockState(pos).is(Blocks.WATER) && state.canSurvive(level, pos)) {
	            level.setBlock(pos, state, 2);
	            placed++;
	        }
	    }
	    return placed > 0;
	}
}