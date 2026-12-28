package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;

@Mixin(com.mojang.blaze3d.platform.FramerateLimitTracker.class)
public class MinecraftMixin {
    @Inject(method = "getFramerateLimit", at = @At("HEAD"), cancellable = true)
    private void zz_limit(CallbackInfoReturnable<Integer> cir) {
        if (Config.get.unfocusedLimit && !net.minecraft.client.Minecraft.getInstance().isWindowActive())
            cir.setReturnValue(Config.get.unfocusedFps);
    }
}
