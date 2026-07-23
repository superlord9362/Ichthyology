package fuffles.ichthyology.common.world.level.levelgen.feature;

import com.mojang.serialization.Codec;

import fuffles.ichthyology.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class IceAlgaeFeature extends Feature<NoneFeatureConfiguration> {

    public IceAlgaeFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel world = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        int chunkX = origin.getX();
        int chunkZ = origin.getZ();

        boolean placedAny = false;

        int attempts = 64;

        for (int i = 0; i < attempts; i++) {
            int x = chunkX + random.nextInt(16);
            int z = chunkZ + random.nextInt(16);

            int surfaceY = world.getHeight( Heightmap.Types.WORLD_SURFACE, x, z);
            if (random.nextFloat() < 0.35f) continue;
            for (int y = surfaceY; y > surfaceY - 20; y--) {
                BlockPos pos = new BlockPos(x, y, z);
                BlockPos above = pos.above();
                boolean isIceAbove = world.getBlockState(above).is(Blocks.ICE) || world.getBlockState(above).is(Blocks.PACKED_ICE)  || world.getBlockState(above).is(Blocks.BLUE_ICE);
                if (world.isWaterAt(pos) && isIceAbove) {
                    float density = 0.65f - (y - (surfaceY - 20)) * 0.02f;
                    if (random.nextFloat() > density) break;
                    world.setBlock(pos, ModBlocks.ICE_ALGAE.defaultBlockState(), 2);
                    placedAny = true;
                    break;
                }
            }
        }

        return placedAny;
    }
}