package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;
import pl.zzorin.Zzorin;
import net.minecraft.client.renderer.ScreenEffectRenderer;

@Mixin(ScreenEffectRenderer.class)
public class ScreenEffectMixin {
    @Inject(method = "renderFire", at = @At("HEAD"), cancellable = true)
    private static void zz_renderFire(CallbackInfo ci) { if (!Config.on("h.fire")) ci.cancel(); }
    @Inject(method = "renderWater", at = @At("HEAD"), cancellable = true)
    private static void zz_renderWater(CallbackInfo ci) { if (!Config.on("h.water")) ci.cancel(); }
}
