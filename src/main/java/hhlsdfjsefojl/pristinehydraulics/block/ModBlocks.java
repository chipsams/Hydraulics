package hhlsdfjsefojl.pristinehydraulics.block;

import hhlsdfjsefojl.pristinehydraulics.PristineHydraulics;
import hhlsdfjsefojl.pristinehydraulics.block.custom.HydraulicPipeBlock;
import hhlsdfjsefojl.pristinehydraulics.block.custom.HydraulicTankBlock;
import hhlsdfjsefojl.pristinehydraulics.block.entity.HydraulicPipeBlockEntity;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import static hhlsdfjsefojl.pristinehydraulics.PristineHydraulics.MOD_ID;

public class ModBlocks {

    public static final Block HYDRAULIC_PIPE = registerBlock("hydraulic_pipe",
            new HydraulicPipeBlock(FabricBlockSettings.copyOf(Blocks.COPPER_BLOCK).nonOpaque()));
    public static final Block HYDRAULIC_TANK = registerBlock("hydraulic_tank",
            new HydraulicTankBlock(FabricBlockSettings.copyOf(Blocks.COPPER_BLOCK).nonOpaque()));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, new Identifier(MOD_ID, name), block);
    }

    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(Registries.ITEM, new Identifier(MOD_ID, name),
                new BlockItem(block, new FabricItemSettings()));
    }

    public static void registerModBlocks() {
        PristineHydraulics.LOGGER.info("Registering ModBlocks for " + MOD_ID);
    }
}
