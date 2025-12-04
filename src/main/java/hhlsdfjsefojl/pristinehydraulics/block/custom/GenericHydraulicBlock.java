package hhlsdfjsefojl.pristinehydraulics.block.custom;

import hhlsdfjsefojl.pristinehydraulics.block.entity.HydraulicPipeBlockEntity;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

import static hhlsdfjsefojl.pristinehydraulics.block.entity.ModBlockEntities.HYDRAULIC_PIPE_BLOCK_ENTITY;

public class GenericHydraulicBlock extends BlockWithEntity implements BlockEntityProvider {

    public VoxelShape CENTER;

    public static Map<Direction,VoxelShape> CONNECTION_SHAPES = Map.of(
            Direction.NORTH, Block.createCuboidShape(5,5,0,11,11,5),
            Direction.EAST, Block.createCuboidShape(11,5,5,15,11,11),
            Direction.SOUTH, Block.createCuboidShape(5,5,11,11,11,15),
            Direction.WEST, Block.createCuboidShape(0,5,5,5,11,11),
            Direction.DOWN, Block.createCuboidShape(5,0,5,11,5,11),
            Direction.UP, Block.createCuboidShape(5,11,5,11,15,11)
    );
    public static final Map<Direction,BooleanProperty> DIRECTION_BOOLEAN_PROPERTY_MAP = Map.of(
            Direction.NORTH,Properties.NORTH,
            Direction.EAST,Properties.EAST,
            Direction.SOUTH,Properties.SOUTH,
            Direction.WEST,Properties.WEST,
            Direction.DOWN,Properties.DOWN,
            Direction.UP,Properties.UP
    );

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        VoxelShape result = this.CENTER;

        for(Direction dir : DIRECTIONS) {
            if(state.get(DIRECTION_BOOLEAN_PROPERTY_MAP.get(dir))) result = VoxelShapes.combine(result, CONNECTION_SHAPES.get(dir), BooleanBiFunction.OR);
        }

        return result;
    }

    public boolean isLocked(BlockState oldState, WorldAccess world, BlockPos pos){
        return false;
    }


    public GenericHydraulicBlock(Settings settings) {
        super(settings);
        this.setDefaultState(
                getDefaultState()
                        .with(Properties.NORTH, false)
                        .with(Properties.EAST, false)
                        .with(Properties.SOUTH, false)
                        .with(Properties.WEST, false)
                        .with(Properties.DOWN, false)
                        .with(Properties.UP, false)
        );
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(Properties.UP);
        builder.add(Properties.DOWN);
        builder.add(Properties.NORTH);
        builder.add(Properties.EAST);
        builder.add(Properties.SOUTH);
        builder.add(Properties.WEST);
    }

    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return checkType(type, HYDRAULIC_PIPE_BLOCK_ENTITY, (world1, pos, state1, be) -> HydraulicPipeBlockEntity.tick(world1, pos, state1, be));
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new HydraulicPipeBlockEntity(pos, state);
    }

    @Override
    public BlockRenderType getRenderType(BlockState state) {
        // With inheriting from BlockWithEntity this defaults to INVISIBLE, so we need to change that!
        return BlockRenderType.MODEL;
    }
}
