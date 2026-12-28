package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;

@Mixin(net.minecraft.client.renderer.WeatherEffectRenderer.class)
public class LevelRendererMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void zz_render(CallbackInfo ci) { if (!Config.get.weather) ci.cancel(); }
    @Inject(method = "tickRainParticles", at = @At("HEAD"), cancellable = true)
    private void zz_tickRainParticles(CallbackInfo ci) { if (!Config.get.weather) ci.cancel(); }
}
