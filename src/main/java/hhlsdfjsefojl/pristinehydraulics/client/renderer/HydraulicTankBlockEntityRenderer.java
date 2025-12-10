package hhlsdfjsefojl.pristinehydraulics.client.renderer;

import hhlsdfjsefojl.pristinehydraulics.block.entity.HydraulicTankBlockEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.AnvilBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.BlockModelRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.*;
import org.apache.commons.compress.harmony.unpack200.IMatcher;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

@Environment(EnvType.CLIENT)
public class HydraulicTankBlockEntityRenderer implements BlockEntityRenderer<HydraulicTankBlockEntity> {

    private final BlockEntityRendererFactory.Context context;
    private ItemStack itemStack = new ItemStack(Items.WHITE_CONCRETE);

    public HydraulicTankBlockEntityRenderer(BlockEntityRendererFactory.Context context) {
        this.context = context;
    }

    @Override
    public void render(@NotNull HydraulicTankBlockEntity entity, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        ItemRenderer itemRenderer = MinecraftClient.getInstance().getItemRenderer();

        matrices.push();
        matrices.translate(0.5f, 1.5f, 0.5f);

        matrices.push();
        matrices.translate(0f, 1.0f, 0f);
        matrices.push();
        Float s = (float)entity.fluidQty/(float)entity.fluidCapacity;
        itemRenderer.renderItem(new ItemStack(Items.GLASS), ModelTransformationMode.GROUND, light, OverlayTexture.DEFAULT_UV, matrices, vertexConsumers, entity.getWorld(), 1);
        matrices.scale(s,s,s);
        itemRenderer.renderItem(itemStack, ModelTransformationMode.GROUND, light, OverlayTexture.DEFAULT_UV, matrices, vertexConsumers, entity.getWorld(), 1);
        matrices.pop();
        matrices.pop();

        Direction[] dirs = Direction.values();
        for (int i = 0; i < dirs.length; i++) {
            Direction dir = dirs[i];
            Integer rate = entity.flowRate[i];
            matrices.push();
            Vector3f vecbase = dir.getUnitVector();
            Vector3f vec = vecbase.mul(0.2f);
            matrices.translate(vec.x,vec.y,vec.z);
            matrices.scale(0.25f,0.25f,0.25f);
            itemRenderer.renderItem(new ItemStack(Items.GLASS), ModelTransformationMode.GROUND, light, OverlayTexture.DEFAULT_UV, matrices, vertexConsumers, entity.getWorld(), 1);
            vec = vecbase.mul((float)rate/(float)entity.fluidCapacity * 16.0f);
            matrices.push();
            matrices.translate(vec.x,vec.y,vec.z);
            itemRenderer.renderItem(itemStack, ModelTransformationMode.GROUND, light, OverlayTexture.DEFAULT_UV, matrices, vertexConsumers, entity.getWorld(), 1);
            matrices.pop();
            matrices.pop();
        }
        matrices.pop();

    }

    @Override
    public boolean rendersOutsideBoundingBox(HydraulicTankBlockEntity blockEntity) {
        return true;
    }

    @Override
    public int getRenderDistance() {
        return BlockEntityRenderer.super.getRenderDistance();
    }

    @Override
    public boolean isInRenderDistance(HydraulicTankBlockEntity blockEntity, Vec3d pos) {
        return BlockEntityRenderer.super.isInRenderDistance(blockEntity, pos);
    }
}
