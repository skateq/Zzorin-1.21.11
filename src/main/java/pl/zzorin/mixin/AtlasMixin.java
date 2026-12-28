package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;

@Mixin(net.minecraft.client.renderer.texture.TextureManager.class)
public class AtlasMixin {
    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void zz_tick(CallbackInfo ci) { if (!Config.get.animations) ci.cancel(); }
}
