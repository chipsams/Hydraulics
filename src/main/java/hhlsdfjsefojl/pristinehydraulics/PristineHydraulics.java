package hhlsdfjsefojl.pristinehydraulics;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import hhlsdfjsefojl.pristinehydraulics.block.ModBlocks;
import net.fabricmc.api.ModInitializer;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.Util;
import net.minecraft.util.math.Direction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

import static hhlsdfjsefojl.pristinehydraulics.block.entity.ModBlockEntities.registerBlockEntities;

public class PristineHydraulics implements ModInitializer {

    public static Map<Direction, Property> FACING_PROPERTIES = ImmutableMap.copyOf((Map) Util.make(Maps.newEnumMap(Direction.class), (directions) -> {
        directions.put(Direction.NORTH, Properties.NORTH);
        directions.put(Direction.EAST, Properties.EAST);
        directions.put(Direction.SOUTH, Properties.SOUTH);
        directions.put(Direction.WEST, Properties.WEST);
        directions.put(Direction.UP, Properties.UP);
        directions.put(Direction.DOWN, Properties.DOWN);
    }));

    public static String MOD_ID = "hydraulics";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {

        ModBlocks.registerModBlocks();
        registerBlockEntities();



    }
}