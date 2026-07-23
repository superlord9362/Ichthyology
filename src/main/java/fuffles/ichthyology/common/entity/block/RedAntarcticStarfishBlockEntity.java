package fuffles.ichthyology.common.entity.block;

import fuffles.ichthyology.init.ModBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class RedAntarcticStarfishBlockEntity extends BlockEntity {

	public RedAntarcticStarfishBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntityTypes.RED_ANTARCTIC_STARFISH.get(), pos, state);
	}
	
}
