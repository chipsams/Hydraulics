package hhlsdfjsefojl.pristinehydraulics.block.entity;

import hhlsdfjsefojl.pristinehydraulics.block.ModBlocks;
import hhlsdfjsefojl.pristinehydraulics.block.custom.HydraulicPipeBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import static hhlsdfjsefojl.pristinehydraulics.block.entity.ModBlockEntities.HYDRAULIC_PIPE_BLOCK_ENTITY;

public class HydraulicPipeBlockEntity extends GenericHydraulicBlockEntity {

    public HydraulicPipeBlockEntity(BlockPos pos, BlockState state) {
        super(HYDRAULIC_PIPE_BLOCK_ENTITY, pos, state);

        fluidCapacity = 1_000_000;
    }

    // Serialize the BlockEntity
    public static void tick(World world, BlockPos pos, BlockState state, HydraulicPipeBlockEntity be) {
        if (world.isClient()) {
            return;
        }
        GenericHydraulicBlockEntity.tick(world, pos, state, be);
    }
}
