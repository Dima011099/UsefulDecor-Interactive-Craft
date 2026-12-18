package com.dweb.useful_interactive.block.barometer;

import org.jspecify.annotations.Nullable;

import com.dweb.useful_interactive.registry.blockentites.ModBlockEntites;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

@SuppressWarnings("null")
public class BarometerBlock extends HorizontalDirectionalBlock implements EntityBlock {

    protected static final VoxelShape NORTH_SHAPE = Block.box(2.0, 4.0, 15.0, 14.0, 12.0, 16.0);
    protected static final VoxelShape SOUTH_SHAPE = Block.box(2.0, 4.0, 0.0, 14.0, 12.0, 1.0);
    protected static final VoxelShape EAST_SHAPE = Block.box(0.0, 4.0, 2.0, 1.0, 12.0, 14.0);
    protected static final VoxelShape WEST_SHAPE = Block.box(15.0, 4.0, 2.0, 16.0, 12.0, 14.0);

    public BarometerBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BarometerBlockEntity(pos, state);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (type == ModBlockEntites.BAROMETER_ENTITY_TYPE) {
            return (lvl, pos, st, be) -> {
                if (be instanceof BarometerBlockEntity barometer) {
                    BarometerBlockEntity.tick(lvl, pos, st, barometer);
                }
            };
        }
        return null;
    }

    private VoxelShape facingShape(BlockState state) {
        return switch (state.getValue(FACING)) {
            case NORTH -> NORTH_SHAPE;
            case SOUTH -> SOUTH_SHAPE;
            case EAST -> EAST_SHAPE;
            default -> WEST_SHAPE;
        };
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return facingShape(state);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return facingShape(state);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
    }
}
