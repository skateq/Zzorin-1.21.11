package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;

@Mixin(net.minecraft.client.renderer.entity.EntityRenderer.class)
public class NameTagMixin {
    @Inject(method = "submitNameTag", at = @At("HEAD"), cancellable = true)
    private void zz_submitNameTag(CallbackInfo ci) { if (!Config.get.nameTags) ci.cancel(); }
}
