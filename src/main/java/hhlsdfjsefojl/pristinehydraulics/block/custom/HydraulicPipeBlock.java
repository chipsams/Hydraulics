package hhlsdfjsefojl.pristinehydraulics.block.custom;

import hhlsdfjsefojl.pristinehydraulics.block.entity.HydraulicPipeBlockEntity;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;

import static hhlsdfjsefojl.pristinehydraulics.block.entity.ModBlockEntities.HYDRAULIC_PIPE_BLOCK_ENTITY;

public class HydraulicPipeBlock extends GenericHydraulicBlock {


    public HydraulicPipeBlock(Settings settings) {
        super(settings);
        this.CENTER = Block.createCuboidShape(5,5,5,11,11,11);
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

        if(sides.size() == 1) sides.add(sides.get(0).getOpposite());

        if(!this.isLocked(oldState,world,pos)) while(sides.size()>2) sides.remove(2);
        if(sides.size() == 2){
            BlockState newState = oldState;
            for(Direction setSide : DIRECTIONS) {
                newState = newState.with(DIRECTION_BOOLEAN_PROPERTY_MAP.get(setSide),sides.contains(setSide));
            }
            return newState;
        }

        return oldState;
    }

    @Override
    public boolean isLocked(BlockState oldState, WorldAccess world, BlockPos pos) {
        // if there's a single open side to the pipe, it should desperately try to reconnect
        for(Direction checkSide : DIRECTIONS){
            BlockState block = world.getBlockState((pos.offset(checkSide)));
            if(!oldState.get(DIRECTION_BOOLEAN_PROPERTY_MAP.get(checkSide))) continue;

            boolean isHydraulic = block.getBlock() instanceof GenericHydraulicBlock;
            if(!isHydraulic) return false;

            if(block.get(DIRECTION_BOOLEAN_PROPERTY_MAP.get(checkSide.getOpposite()))) continue;

            return false;
        }
        return true;
    }

    public BlockState getPlacementState(ItemPlacementContext ctx) {
        Direction side = ctx.getPlayerLookDirection();
        BlockState state = this.getDefaultState()
            .with(DIRECTION_BOOLEAN_PROPERTY_MAP.get(side),true)
            .with(DIRECTION_BOOLEAN_PROPERTY_MAP.get(side.getOpposite()),true);
        state = updateState(state,ctx.getWorld(),ctx.getBlockPos());
        return state;
    }

    @Override
    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {

        return  updateState(state,world,pos);

        //return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return checkType(type, HYDRAULIC_PIPE_BLOCK_ENTITY, (world1, pos, state1, be) -> HydraulicPipeBlockEntity.tick(world1, pos, state1, be));
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new HydraulicPipeBlockEntity(pos, state);
    }
}
