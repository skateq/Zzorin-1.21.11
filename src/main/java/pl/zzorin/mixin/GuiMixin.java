package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;
import pl.zzorin.Zzorin;
import net.minecraft.client.gui.Gui;

@Mixin(Gui.class)
public class GuiMixin {
    @Inject(method = "renderEffects", at = @At("HEAD"), cancellable = true)
    private void zz_renderEffects(CallbackInfo ci) { if (!Config.get.effectIcons) ci.cancel(); }
    @Inject(method = "displayScoreboardSidebar", at = @At("HEAD"), cancellable = true)
    private void zz_displayScoreboardSidebar(CallbackInfo ci) { if (!Config.get.scoreboard) ci.cancel(); }
    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void zz_renderCrosshair(CallbackInfo ci) { if (!Config.on("h.crosshair")) ci.cancel(); }
    @Inject(method = "renderTitle", at = @At("HEAD"), cancellable = true)
    private void zz_renderTitle(CallbackInfo ci) { if (!Config.on("h.title")) ci.cancel(); }
    @Inject(method = "renderOverlayMessage", at = @At("HEAD"), cancellable = true)
    private void zz_renderOverlayMessage(CallbackInfo ci) { if (!Config.on("h.actionbar")) ci.cancel(); }
    @Inject(method = "renderSelectedItemName", at = @At("HEAD"), cancellable = true)
    private void zz_renderSelectedItemName(CallbackInfo ci) { if (!Config.on("h.itemname")) ci.cancel(); }
    @Inject(method = "renderPortalOverlay", at = @At("HEAD"), cancellable = true)
    private void zz_renderPortalOverlay(CallbackInfo ci) { if (!Config.on("h.portal")) ci.cancel(); }
    @Inject(method = "renderConfusionOverlay", at = @At("HEAD"), cancellable = true)
    private void zz_renderConfusionOverlay(CallbackInfo ci) { if (!Config.on("h.nausea")) ci.cancel(); }
}
