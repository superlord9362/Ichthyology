package fuffles.ichthyology.common.entity.block;

import fuffles.ichthyology.init.ModBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class StomphiaBlockEntity extends BlockEntity {

	public StomphiaBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntityTypes.STOMPHIA.get(), pos, state);
	}
	
}
