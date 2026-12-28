package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;

@Mixin(net.minecraft.client.multiplayer.ClientLevel.class)
public class ClientLevelMixin {
    @Inject(method = "animateTick", at = @At("HEAD"), cancellable = true)
    private void zz_animateTick(CallbackInfo ci) { if (!Config.get.blockEffects) ci.cancel(); }
    @Inject(method = "addDestroyBlockEffect", at = @At("HEAD"), cancellable = true)
    private void zz_addDestroyBlockEffect(CallbackInfo ci) { if (!Config.on("p.block")) ci.cancel(); }
}
