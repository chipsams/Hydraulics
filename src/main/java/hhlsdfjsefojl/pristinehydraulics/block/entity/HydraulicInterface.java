package hhlsdfjsefojl.pristinehydraulics.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.Direction;

interface HydraulicInterface {
    int sendFluid(BlockState block, Direction side, int fluid);
    boolean acceptsFluid(BlockState block, Direction side);
    float getPressure(BlockState block, Direction side);
}
