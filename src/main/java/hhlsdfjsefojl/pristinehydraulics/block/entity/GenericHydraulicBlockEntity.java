package hhlsdfjsefojl.pristinehydraulics.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import static hhlsdfjsefojl.pristinehydraulics.PristineHydraulics.FACING_PROPERTIES;

public class GenericHydraulicBlockEntity extends BlockEntity implements HydraulicInterface {

    public int fluidCapacity = 1_000_000;
    public float flowPortion = 0.1f;

    public int fluidQty = 0;
    public int[] flowRate = {0,0,0,0,0,0};

    public GenericHydraulicBlockEntity(BlockEntityType blockType, BlockPos pos, BlockState state) {
        super(blockType, pos, state);
    }

    // Serialize the BlockEntity
    @Override
    public void writeNbt(NbtCompound nbt) {
        // Save the current value of the number to the nbt
        nbt.putInt("fluidQty", fluidQty);
        NbtCompound flowRates = new NbtCompound();

        Direction[] dirs = Direction.values();
        for (int i = 0; i < dirs.length; i++) {
            flowRates.putInt(dirs[i].getName(),flowRate[i]);
            dirs[i].getName();
        }
        nbt.put("flowRates",flowRates);

        super.writeNbt(nbt);
    }

    @Override
    public void readNbt(NbtCompound nbt) {
        super.readNbt(nbt);

        fluidQty = nbt.getInt("fluidQty");
        NbtCompound flowRates = (NbtCompound) nbt.get("flowRates");
        Direction[] dirs = Direction.values();
        for (int i = 0; i < dirs.length; i++) {
            flowRate[i] = flowRates.getInt(dirs[i].getName());
        }
    }

    public static void tick(World world, BlockPos pos, BlockState state, GenericHydraulicBlockEntity be) {
        if(world.isReceivingRedstonePower(pos)){
            be.fluidQty = world.getReceivedRedstonePower(pos)/15 * be.fluidCapacity;
        }

        Direction[] dirs = Direction.values();
        for (int i = 0; i < dirs.length; i++) {
            Direction dir = dirs[i];
            BlockState targetState = world.getBlockState(pos.add(dir.getVector()));
            BlockEntity targetEntity = world.getBlockEntity(pos.add(dir.getVector()));
            if(
                    (boolean) state.get(FACING_PROPERTIES.get(dir))
                        && targetEntity instanceof HydraulicInterface
                        && ((HydraulicInterface) targetEntity).acceptsFluid(targetState,dir.getOpposite())){

                float targetFlow = Math.round(
                        (
                                be.getPressure(state,dir) -
                                (((HydraulicInterface) targetEntity).getPressure(targetState, dir.getOpposite()))
                        ) * be.fluidCapacity * be.flowPortion
                );

                be.flowRate[i] = (int) (be.flowRate[i] + (targetFlow - be.flowRate[i]) * 0.5f);
                be.fluidQty -= ((HydraulicInterface) targetEntity).sendFluid(targetState, dir.getOpposite(), Math.max(Math.min(be.flowRate[i], be.fluidQty),0));

            } else {
                be.flowRate[i] = 0;
            };

        }

    }

    @Override
    public int sendFluid(BlockState block, Direction side, int fluid){
        int transferAmount = Math.min(fluidQty + fluid, fluidCapacity) - fluidQty;
        fluidQty += transferAmount;
        return fluid - transferAmount;
    }

    public boolean acceptsFluid(BlockState block, Direction side) {
        return (boolean) block.get(FACING_PROPERTIES.get(side));
    }

    public float getPressure(BlockState block, Direction side){
        return this.fluidQty / fluidCapacity;
    }

    @Override
    public void markDirty() {
        world.updateListeners(pos, getCachedState(), getCachedState(), 3);
        super.markDirty();
    }

    @Nullable
    @Override
    public Packet<ClientPlayPacketListener> toUpdatePacket() {
        return BlockEntityUpdateS2CPacket.create(this);
    }

    @Override
    public NbtCompound toInitialChunkDataNbt() {
        return createNbt();
    }
}
