package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;
import pl.zzorin.Zzorin;
import net.minecraft.client.MouseHandler;

@Mixin(MouseHandler.class)
public class MouseMixin {
    @Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
    private void zz_scroll(long window, double x, double y, CallbackInfo ci) {
        if (Config.get.scrollZoom && Zzorin.zooming() && y != 0) {
            Zzorin.scroll = Math.max(0.5, Math.min(8, Zzorin.scroll * (y > 0 ? 1.2 : 1 / 1.2)));
            ci.cancel();
        }
    }
    @Inject(method = "turnPlayer", at = @At("HEAD"))
    private void zz_turn(CallbackInfo ci) {
        var o = net.minecraft.client.Minecraft.getInstance().options;
        if (Config.get.cinematicZoom && Zzorin.zoomKey != null) {
            if (Zzorin.zooming()) { o.smoothCamera = true; zz_smooth = true; }
            else if (zz_smooth) { o.smoothCamera = false; zz_smooth = false; }
        }
    }
    @org.spongepowered.asm.mixin.Unique private boolean zz_smooth;
}
