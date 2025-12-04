package hhlsdfjsefojl.pristinehydraulics.block.entity;

import hhlsdfjsefojl.pristinehydraulics.PristineHydraulics;
import hhlsdfjsefojl.pristinehydraulics.block.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {
    public static final BlockEntityType<HydraulicPipeBlockEntity> HYDRAULIC_PIPE_BLOCK_ENTITY =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(PristineHydraulics.MOD_ID, "pressure_pipe_be"),
                    FabricBlockEntityTypeBuilder.create(HydraulicPipeBlockEntity::new,
                            ModBlocks.HYDRAULIC_PIPE).build());
    public static final BlockEntityType<HydraulicTankBlockEntity> HYDRAULIC_TANK_BLOCK_ENTITY =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(PristineHydraulics.MOD_ID, "pressure_tank_be"),
                    FabricBlockEntityTypeBuilder.create(HydraulicTankBlockEntity::new,
                            ModBlocks.HYDRAULIC_TANK).build());

    public static void registerBlockEntities() {
        PristineHydraulics.LOGGER.info("Registering Block Entities for " + PristineHydraulics.MOD_ID);
    }
}