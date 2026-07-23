package fuffles.ichthyology.common.world.level.levelgen.feature;

import com.mojang.serialization.Codec;

import fuffles.ichthyology.common.blocks.StomphiaBlock;
import fuffles.ichthyology.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.BlockStateConfiguration;

public class AnemoneFeature extends Feature<BlockStateConfiguration> {

    public AnemoneFeature(Codec<BlockStateConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<BlockStateConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        BlockState state = context.config().state;
        boolean placedAnything = false;
        int radius = 5;
        int maxPlacements = 2;
        int placed = 0;
        int chunkMinX = origin.getX() >> 4 << 4;
        int chunkMinZ = origin.getZ() >> 4 << 4;
        int chunkMaxX = chunkMinX + 15;
        int chunkMaxZ = chunkMinZ + 15;
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                if (placed >= maxPlacements) return placedAnything;
                if (random.nextFloat() > 0.35F) continue;
                BlockPos pos = origin.offset(x, 0, z);
                if (pos.getX() < chunkMinX || pos.getX() > chunkMaxX) continue;
                if (pos.getZ() < chunkMinZ || pos.getZ() > chunkMaxZ) continue;
                while (pos.getY() > level.getMinBuildHeight()) {
                    BlockState below = level.getBlockState(pos);
                    if (below.isFaceSturdy(level, pos, Direction.UP)) {
                        break;
                    }
                    pos = pos.below();
                }
                BlockPos ground = pos;
                BlockPos placePos = ground.above();
                if (!level.getFluidState(placePos).isSource()) continue;
                if (!level.getBlockState(ground).is(BlockTags.BASE_STONE_OVERWORLD)) continue; // only place on stone
                if (!state.canSurvive(level, placePos)) continue;
                if (!level.getBlockState(placePos).canBeReplaced()) continue;
                if (state.is(ModBlocks.STOMPHIA)) {
                	level.setBlock(placePos, state.setValue(StomphiaBlock.STOMPHIA, random.nextInt(3) + 1), 2);
                }
                else level.setBlock(placePos, state, 2);
                placedAnything = true;
                placed++;
            }
        }
        return placedAnything;
    }
}