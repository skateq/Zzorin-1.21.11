package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;
import pl.zzorin.Zzorin;
import net.minecraft.client.gui.components.BossHealthOverlay;

@Mixin(BossHealthOverlay.class)
public class BossMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void zz_render(CallbackInfo ci) { if (!Config.get.bossBar) ci.cancel(); }
}
