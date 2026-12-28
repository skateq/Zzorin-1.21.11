package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.injection.Coerce;

@Mixin(net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher.class)
public class BlockEntityMixin {
    @Inject(method = "tryExtractRenderState", at = @At("HEAD"), cancellable = true)
    private void zz_cull(BlockEntity be, float tick, @Coerce Object overlay, CallbackInfoReturnable<Object> cir) {
        String id = net.minecraft.core.registries.BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(be.getType()).getPath();
        var cam = net.minecraft.client.Minecraft.getInstance().gameRenderer.getMainCamera().position();
        double max = Config.get.blockEntityDistance;
        if (be.getBlockPos().getCenter().distanceToSqr(cam) > max * max
                || (!Config.on("b.chest") && (id.equals("chest") || id.equals("trapped_chest")))
                || (!Config.on("b.ender") && (id.equals("ender_chest")))
                || (!Config.on("b.shulker") && (id.equals("shulker_box")))
                || (!Config.on("b.sign") && (id.equals("sign") || id.equals("hanging_sign")))
                || (!Config.on("b.banner") && (id.equals("banner")))
                || (!Config.on("b.bed") && (id.equals("bed")))
                || (!Config.on("b.skull") && (id.equals("skull")))
                || (!Config.on("b.beacon") && (id.equals("beacon")))
                || (!Config.on("b.enchant") && (id.equals("enchanting_table")))
                || (!Config.on("b.campfire") && (id.equals("campfire")))
                || (!Config.on("b.bell") && (id.equals("bell")))
                || (!Config.on("b.conduit") && (id.equals("conduit")))
                || (!Config.on("b.pot") && (id.equals("decorated_pot")))
        ) cir.setReturnValue(null);
    }
}
