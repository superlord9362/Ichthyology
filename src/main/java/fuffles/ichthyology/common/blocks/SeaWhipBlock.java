package fuffles.ichthyology.common.blocks;

import javax.annotation.Nullable;

import fuffles.ichthyology.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class SeaWhipBlock extends Block {
	protected static final float AABB_OFFSET = 6.0F;
	protected static final VoxelShape SHAPE = Block.box(2.0D, 0.0D, 2.0D, 14.0D, 13.0D, 14.0D);
	public static final IntegerProperty POSITION = IntegerProperty.create("position", 0, 2);

	public SeaWhipBlock(Properties pProperties) {
		super(pProperties);
	    this.registerDefaultState(this.stateDefinition.any().setValue(POSITION, 2));
	}
	
	public VoxelShape getShape(BlockState p_57336_, BlockGetter p_57337_, BlockPos p_57338_, CollisionContext p_57339_) {
		return SHAPE;
	}
	
	protected boolean mayPlaceOn(BlockState p_154539_, BlockGetter p_154540_, BlockPos p_154541_) {
		return (p_154539_.isFaceSturdy(p_154540_, p_154541_, Direction.UP) && !p_154539_.is(Blocks.MAGMA_BLOCK)) || p_154539_.is(this);
	}

	@Nullable
	public BlockState getStateForPlacement(BlockPlaceContext p_154503_) {
		FluidState fluidstate = p_154503_.getLevel().getFluidState(p_154503_.getClickedPos());
	    if (!(fluidstate.is(FluidTags.WATER) && fluidstate.getAmount() == 8)) return null;
	    return this.defaultBlockState().setValue(POSITION, calculateSeaWhipPosition(p_154503_.getLevel(), p_154503_.getClickedPos()));
	}
	


	public boolean canSurvive(BlockState pState, LevelReader pLevel, BlockPos pPos) {
		BlockPos blockpos = pPos.below();
		return this.mayPlaceOn(pLevel.getBlockState(blockpos), pLevel, blockpos);
	}

	@Override
	public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
	    if (!state.canSurvive(level, pos)) return Blocks.AIR.defaultBlockState();
	    level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
	    return state.setValue(POSITION, calculateSeaWhipPosition(level, pos));
	}

	public boolean propagatesSkylightDown(BlockState pState, BlockGetter pReader, BlockPos pPos) {
		return pState.getFluidState().isEmpty();
	}

	@SuppressWarnings("deprecation")
	public boolean isPathfindable(BlockState pState, BlockGetter pLevel, BlockPos pPos, PathComputationType pType) {
		return pType == PathComputationType.AIR && !this.hasCollision ? true : super.isPathfindable(pState, pLevel, pPos, pType);
	}

	public FluidState getFluidState(BlockState p_154537_) {
		return Fluids.WATER.getSource(false);
	}
	
	private static int calculateSeaWhipPosition(LevelReader level, BlockPos pos) {
		if (level.getBlockState(pos.above()).is(ModBlocks.SEA_WHIP)) {
			if (level.getBlockState(pos.below()).is(ModBlocks.SEA_WHIP)) return 1;
			else return 0;
		} else return 2;
	}
	
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> p_56329_) {
		p_56329_.add(POSITION);
	}

	public boolean canPlaceLiquid(BlockGetter p_154505_, BlockPos p_154506_, BlockState p_154507_, Fluid p_154508_) {
		return false;
	}

	public boolean placeLiquid(LevelAccessor p_154520_, BlockPos p_154521_, BlockState p_154522_, FluidState p_154523_) {
		return false;
	}

	public BlockBehaviour.OffsetType getOffsetType() {
		return BlockBehaviour.OffsetType.XYZ;
	}
	
}
