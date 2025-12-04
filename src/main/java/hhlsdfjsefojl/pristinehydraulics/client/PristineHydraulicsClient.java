package hhlsdfjsefojl.pristinehydraulics.client;

import hhlsdfjsefojl.pristinehydraulics.PristineHydraulics;
import hhlsdfjsefojl.pristinehydraulics.block.ModBlocks;
import hhlsdfjsefojl.pristinehydraulics.block.entity.ModBlockEntities;
import hhlsdfjsefojl.pristinehydraulics.client.renderer.HydraulicTankBlockEntityRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;

@net.fabricmc.api.Environment(net.fabricmc.api.EnvType.CLIENT)
public class PristineHydraulicsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.HYDRAULIC_PIPE, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.HYDRAULIC_TANK, RenderLayer.getCutout());

        BlockEntityRendererFactories.register(ModBlockEntities.HYDRAULIC_TANK_BLOCK_ENTITY, HydraulicTankBlockEntityRenderer::new);

    }
}
