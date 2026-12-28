package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(net.minecraft.client.renderer.fog.FogRenderer.class)
public class FogMixin {
    @ModifyArgs(method = "setupFog", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/fog/FogRenderer;updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"))
    private void zz_fog(Args args) {
        var cam = net.minecraft.client.Minecraft.getInstance().gameRenderer.getMainCamera();
        if (!Config.get.fog && cam.getFluidInCamera() == net.minecraft.world.level.material.FogType.NONE)
            for (int i = 3; i <= 6; i++) args.set(i, 1000000f + i);
    }
}
