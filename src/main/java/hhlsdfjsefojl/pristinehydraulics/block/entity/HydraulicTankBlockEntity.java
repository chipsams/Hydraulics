package hhlsdfjsefojl.pristinehydraulics.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.RedstoneTorchBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

import static hhlsdfjsefojl.pristinehydraulics.block.entity.ModBlockEntities.HYDRAULIC_PIPE_BLOCK_ENTITY;
import static hhlsdfjsefojl.pristinehydraulics.block.entity.ModBlockEntities.HYDRAULIC_TANK_BLOCK_ENTITY;

public class HydraulicTankBlockEntity extends GenericHydraulicBlockEntity {

    public HydraulicTankBlockEntity(BlockPos pos, BlockState state) {
        super(HYDRAULIC_TANK_BLOCK_ENTITY, pos, state);

        fluidCapacity = 10_000_000;
    }

    // Serialize the BlockEntity
    public static void tick(World world, BlockPos pos, BlockState state, HydraulicTankBlockEntity be) {
        if (world.isClient()) {
            return;
        }

        GenericHydraulicBlockEntity.tick(world, pos, state, be);
    }
}
