package hhlsdfjsefojl.pristinehydraulics.block.custom;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import hhlsdfjsefojl.pristinehydraulics.block.entity.HydraulicPipeBlockEntity;
import hhlsdfjsefojl.pristinehydraulics.block.entity.HydraulicTankBlockEntity;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Map;

import static hhlsdfjsefojl.pristinehydraulics.block.entity.ModBlockEntities.HYDRAULIC_PIPE_BLOCK_ENTITY;
import static hhlsdfjsefojl.pristinehydraulics.block.entity.ModBlockEntities.HYDRAULIC_TANK_BLOCK_ENTITY;

public class HydraulicTankBlock extends GenericHydraulicBlock {

    public HydraulicTankBlock(Settings settings) {
        super(settings);
        this.CENTER = Block.createCuboidShape(2,2,2,14,14,14);
    }

    public BlockState updateState(BlockState oldState,WorldAccess world, BlockPos pos){

        ArrayList<Direction> sides = new ArrayList<>();
        for(Direction checkSide : DIRECTIONS){
            BlockState block = world.getBlockState((pos.offset(checkSide)));
            if(block.getBlock() instanceof GenericHydraulicBlock hydraulicBlock){
                boolean locked = hydraulicBlock.isLocked(block,world,pos.offset(checkSide));
                boolean connects = !locked || block.get(DIRECTION_BOOLEAN_PROPERTY_MAP.get(checkSide.getOpposite()));
                if(connects) sides.add(checkSide);
            }
        }

        BlockState newState = oldState;
        for(Direction setSide : DIRECTIONS) {
            newState = newState.with(DIRECTION_BOOLEAN_PROPERTY_MAP.get(setSide),sides.contains(setSide));
        }
        return newState;
    }

    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return checkType(type, HYDRAULIC_TANK_BLOCK_ENTITY, (world1, pos, state1, be) -> HydraulicTankBlockEntity.tick(world1, pos, state1, be));
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        BlockState state = this.getDefaultState();
        state = updateState(state,ctx.getWorld(),ctx.getBlockPos());
        return state;
    }

    @Override
    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        //return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
        return updateState(state,world,pos);
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new HydraulicPipeBlockEntity(pos, state);
    }
}
