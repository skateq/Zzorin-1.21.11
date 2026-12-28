package pl.zzorin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.zzorin.Config;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobCategory;

@Mixin(net.minecraft.client.renderer.entity.EntityRenderDispatcher.class)
public class EntityCullMixin {
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void zz_cull(Entity e, net.minecraft.client.renderer.culling.Frustum f, double x, double y, double z,
                         CallbackInfoReturnable<Boolean> cir) {
        String id = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).getPath();
        if (id.equals("player")) return;
        Config c = Config.get;
        var group = e.getType().getCategory();
        double max = c.entityDistance;
        if (e.distanceToSqr(x, y, z) > max * max
                || (!c.armorStands && id.equals("armor_stand"))
                || (!c.itemFrames && id.endsWith("item_frame"))
                || (!c.droppedItems && id.equals("item"))
                || (!c.paintings && id.equals("painting"))
                || (!c.xpOrbs && id.equals("experience_orb"))
                || (!Config.on("e.monster") && group == MobCategory.MONSTER)
                || (!Config.on("e.animal") && group == MobCategory.CREATURE)
                || (!Config.on("e.minecart") && id.endsWith("minecart"))
                || (!Config.on("e.boat") && (id.endsWith("boat") || id.endsWith("raft")))
                || (!Config.on("e.villager") && (id.equals("villager") || id.equals("wandering_trader")))
                || (!Config.on("e.fish") && (id.equals("cod") || id.equals("salmon") || id.equals("tropical_fish") || id.equals("pufferfish") || id.equals("squid") || id.equals("glow_squid")))
                || (!Config.on("e.bat") && (id.equals("bat")))
                || (!Config.on("e.falling") && (id.equals("falling_block")))
                || (!Config.on("e.tnt") && (id.equals("tnt")))
                || (!Config.on("e.arrow") && (id.equals("arrow") || id.equals("spectral_arrow") || id.equals("trident") || id.equals("snowball") || id.equals("egg") || id.equals("ender_pearl") || id.equals("fireball") || id.equals("small_fireball") || id.equals("wind_charge")))
        ) cir.setReturnValue(false);
    }
}
