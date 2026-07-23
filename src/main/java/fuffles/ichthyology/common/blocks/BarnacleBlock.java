package fuffles.ichthyology.common.blocks;

import java.util.EnumMap;
import java.util.Map;

import javax.annotation.Nullable;

import fuffles.ichthyology.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BarnacleBlock extends Block implements SimpleWaterloggedBlock {
    public static final IntegerProperty STAGE = IntegerProperty.create("stage", 1, 4);
    public static final BooleanProperty NORTH = BlockStateProperties.NORTH;
    public static final BooleanProperty EAST = BlockStateProperties.EAST;
    public static final BooleanProperty SOUTH = BlockStateProperties.SOUTH;
    public static final BooleanProperty WEST = BlockStateProperties.WEST;
    public static final BooleanProperty UP = BlockStateProperties.UP;
    public static final BooleanProperty DOWN = BlockStateProperties.DOWN;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
 
    private static final Map<Direction, BooleanProperty> FACE_PROPERTIES = new EnumMap<>(Direction.class);
 
    static {
        FACE_PROPERTIES.put(Direction.NORTH, NORTH);
        FACE_PROPERTIES.put(Direction.EAST, EAST);
        FACE_PROPERTIES.put(Direction.SOUTH, SOUTH);
        FACE_PROPERTIES.put(Direction.WEST, WEST);
        FACE_PROPERTIES.put(Direction.UP, UP);
        FACE_PROPERTIES.put(Direction.DOWN, DOWN);
    }
 
    private static final VoxelShape DOWN_SHAPE = box(1, 0, 1, 15, 3, 15);
    private static final VoxelShape UP_SHAPE = box(1, 13, 1, 15, 16, 15);
    private static final VoxelShape NORTH_SHAPE = box(1, 1, 0, 15, 15, 3);
    private static final VoxelShape SOUTH_SHAPE = box(1, 1, 13, 15, 15, 16);
    private static final VoxelShape WEST_SHAPE = box(0, 1, 1, 3, 15, 15);
    private static final VoxelShape EAST_SHAPE = box(13, 1, 1, 16, 15, 15);
 
    private static final int GROWTH_ODDS = 12;
    private static final int SPREAD_ODDS = 20;
 
    public BarnacleBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(STAGE, 1).setValue(NORTH, false).setValue(EAST, false).setValue(SOUTH, false).setValue(WEST, false).setValue(UP, false).setValue(DOWN, false).setValue(WATERLOGGED, false));
    }
 
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(STAGE, NORTH, EAST, SOUTH, WEST, UP, DOWN, WATERLOGGED);
    }
    
    @SuppressWarnings("deprecation")
	public boolean canBeReplaced(BlockState pState, BlockPlaceContext pUseContext) {
        return (!pUseContext.isSecondaryUseActive() && pUseContext.getItemInHand().is(this.asItem()) && pState.getValue(STAGE) < 4 ? true : super.canBeReplaced(pState, pUseContext));
     }
 
    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos pos = context.getClickedPos();
        BlockState existing = context.getLevel().getBlockState(pos);
        Direction face = context.getClickedFace().getOpposite();
 
        if (existing.is(this)) {
            if (!existing.getValue(FACE_PROPERTIES.get(face))) {
                return canAttach(context.getLevel(), pos, face) ? existing.setValue(FACE_PROPERTIES.get(face), true) : null;
            }
            int stage = existing.getValue(STAGE);
            return stage < 4 ? existing.setValue(STAGE, stage + 1) : existing;
        }
 
        if (!canAttach(context.getLevel(), pos, face)) {
            return null;
        }
        boolean waterlogged = context.getLevel().getFluidState(pos).getType() == Fluids.WATER;
        return this.defaultBlockState().setValue(FACE_PROPERTIES.get(face), true).setValue(WATERLOGGED, waterlogged);
    }
    
    @SuppressWarnings("deprecation")
	@Override
    public FluidState getFluidState(BlockState state) {
    	return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }
 
    public static boolean canAttach(BlockGetter level, BlockPos pos, Direction face) {
        BlockPos support = pos.relative(face);
        BlockState supportState = level.getBlockState(support);
        return Block.isFaceFull(supportState.getCollisionShape(level, support), face.getOpposite()) || supportState.is(BlockTags.LOGS) || supportState.is(Blocks.MANGROVE_ROOTS);
    }
 
    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        for (Map.Entry<Direction, BooleanProperty> entry : FACE_PROPERTIES.entrySet()) {
            if (state.getValue(entry.getValue()) && canAttach(level, pos, entry.getKey())) {
                return true;
            }
        }
        return false;
    }
    
    public static BooleanProperty faceProperty(Direction direction) {
    	return FACE_PROPERTIES.get(direction);
    }
 
    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        BooleanProperty prop = FACE_PROPERTIES.get(direction);
        if (state.getValue(WATERLOGGED)) {
        	level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        if (state.getValue(prop) && !canAttach(level, pos, direction)) {
            state = state.setValue(prop, false);
        }
        return hasAnyFace(state) ? state : (state.getValue(WATERLOGGED) ? Fluids.WATER.defaultFluidState().createLegacyBlock() : Blocks.AIR.defaultBlockState());
    }
 
    private static boolean hasAnyFace(BlockState state) {
        for (BooleanProperty p : FACE_PROPERTIES.values()) {
            if (state.getValue(p)) return true;
        }
        return false;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = Shapes.empty();
        if (state.getValue(DOWN)) shape = Shapes.or(shape, DOWN_SHAPE);
        if (state.getValue(UP)) shape = Shapes.or(shape, UP_SHAPE);
        if (state.getValue(NORTH)) shape = Shapes.or(shape, NORTH_SHAPE);
        if (state.getValue(SOUTH)) shape = Shapes.or(shape, SOUTH_SHAPE);
        if (state.getValue(WEST)) shape = Shapes.or(shape, WEST_SHAPE);
        if (state.getValue(EAST)) shape = Shapes.or(shape, EAST_SHAPE);
        return shape;
    }
 
    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(DOWN) ? DOWN_SHAPE : Shapes.empty();
    }
 

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return state.getValue(STAGE) < 4 || !hasAllFaces(state);
    }
 
    private static boolean hasAllFaces(BlockState state) {
        for (BooleanProperty p : FACE_PROPERTIES.values()) {
            if (!state.getValue(p)) return false;
        }
        return true;
    }
 
    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(STAGE) < 4 && random.nextInt(GROWTH_ODDS) == 0 && isOnGrowthBooster(level, pos, state)) {
            level.setBlock(pos, state.setValue(STAGE, state.getValue(STAGE) + 1), 2);
            return;
        }
 
        if (random.nextInt(SPREAD_ODDS) == 0) {
            trySpreadToNewFace(state, level, pos, random);
        }
    }
 
    private void trySpreadToNewFace(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        java.util.List<Direction> missing = new java.util.ArrayList<>();
        for (Direction dir : Direction.values()) {
            if (!state.getValue(FACE_PROPERTIES.get(dir)) && canAttach(level, pos, dir)) {
                missing.add(dir);
            }
        }
        if (missing.isEmpty()) return;
        Direction chosen = missing.get(random.nextInt(missing.size()));
        level.setBlock(pos, state.setValue(FACE_PROPERTIES.get(chosen), true), 2);
    }
 
    private boolean isOnGrowthBooster(Level level, BlockPos pos, BlockState state) {
        for (Map.Entry<Direction, BooleanProperty> entry : FACE_PROPERTIES.entrySet()) {
            if (!state.getValue(entry.getValue())) continue;
            BlockPos support = pos.relative(entry.getKey());
            if (level.getBlockState(support).is(ModBlocks.Tags.BARNACLE_GROWTH_BLOCKS)) {
                return true;
            }
        }
        return false;
    }
}
