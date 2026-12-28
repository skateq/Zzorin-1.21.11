package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;
import pl.zzorin.Zzorin;
import net.minecraft.client.particle.ParticleEngine;

@Mixin(ParticleEngine.class)
public class ParticleMixin {
    @Inject(method = "add", at = @At("HEAD"), cancellable = true)
    private void zz_add(CallbackInfo ci) {
        if (Math.random() * 100 >= Config.get.particlePercent) ci.cancel();
    }

    @Inject(method = "createParticle", at = @At("HEAD"), cancellable = true)
    private void zz_type(net.minecraft.core.particles.ParticleOptions options, double x, double y, double z,
                         double dx, double dy, double dz, CallbackInfoReturnable<net.minecraft.client.particle.Particle> cir) {
        var t = options.getType();
        if (!Config.on("p.smoke") && (t == net.minecraft.core.particles.ParticleTypes.SMOKE || t == net.minecraft.core.particles.ParticleTypes.LARGE_SMOKE || t == net.minecraft.core.particles.ParticleTypes.WHITE_SMOKE)) { cir.setReturnValue(null); return; }
        if (!Config.on("p.campfire") && (t == net.minecraft.core.particles.ParticleTypes.CAMPFIRE_COSY_SMOKE || t == net.minecraft.core.particles.ParticleTypes.CAMPFIRE_SIGNAL_SMOKE)) { cir.setReturnValue(null); return; }
        if (!Config.on("p.flame") && (t == net.minecraft.core.particles.ParticleTypes.FLAME || t == net.minecraft.core.particles.ParticleTypes.SMALL_FLAME || t == net.minecraft.core.particles.ParticleTypes.SOUL_FIRE_FLAME)) { cir.setReturnValue(null); return; }
        if (!Config.on("p.explosion") && (t == net.minecraft.core.particles.ParticleTypes.EXPLOSION || t == net.minecraft.core.particles.ParticleTypes.EXPLOSION_EMITTER || t == net.minecraft.core.particles.ParticleTypes.POOF)) { cir.setReturnValue(null); return; }
        if (!Config.on("p.water") && (t == net.minecraft.core.particles.ParticleTypes.RAIN || t == net.minecraft.core.particles.ParticleTypes.SPLASH || t == net.minecraft.core.particles.ParticleTypes.BUBBLE || t == net.minecraft.core.particles.ParticleTypes.DRIPPING_WATER || t == net.minecraft.core.particles.ParticleTypes.FALLING_WATER || t == net.minecraft.core.particles.ParticleTypes.UNDERWATER)) { cir.setReturnValue(null); return; }
        if (!Config.on("p.lava") && (t == net.minecraft.core.particles.ParticleTypes.LAVA || t == net.minecraft.core.particles.ParticleTypes.DRIPPING_LAVA || t == net.minecraft.core.particles.ParticleTypes.FALLING_LAVA)) { cir.setReturnValue(null); return; }
        if (!Config.on("p.portal") && (t == net.minecraft.core.particles.ParticleTypes.PORTAL || t == net.minecraft.core.particles.ParticleTypes.REVERSE_PORTAL)) { cir.setReturnValue(null); return; }
        if (!Config.on("p.effect") && (t == net.minecraft.core.particles.ParticleTypes.ENTITY_EFFECT || t == net.minecraft.core.particles.ParticleTypes.EFFECT || t == net.minecraft.core.particles.ParticleTypes.WITCH)) { cir.setReturnValue(null); return; }
        if (!Config.on("p.firework") && (t == net.minecraft.core.particles.ParticleTypes.FIREWORK || t == net.minecraft.core.particles.ParticleTypes.FLASH)) { cir.setReturnValue(null); return; }
        if (!Config.on("p.totem") && (t == net.minecraft.core.particles.ParticleTypes.TOTEM_OF_UNDYING)) { cir.setReturnValue(null); return; }
        if (!Config.on("p.enchant") && (t == net.minecraft.core.particles.ParticleTypes.ENCHANT)) { cir.setReturnValue(null); return; }
        if (!Config.on("p.crit") && (t == net.minecraft.core.particles.ParticleTypes.CRIT || t == net.minecraft.core.particles.ParticleTypes.ENCHANTED_HIT || t == net.minecraft.core.particles.ParticleTypes.SWEEP_ATTACK || t == net.minecraft.core.particles.ParticleTypes.DAMAGE_INDICATOR)) { cir.setReturnValue(null); return; }
        if (!Config.on("p.block") && (t == net.minecraft.core.particles.ParticleTypes.BLOCK)) { cir.setReturnValue(null); return; }
    }
}
