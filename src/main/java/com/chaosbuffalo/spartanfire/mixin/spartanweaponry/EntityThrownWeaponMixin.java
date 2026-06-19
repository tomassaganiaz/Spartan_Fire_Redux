package com.chaosbuffalo.spartanfire.mixin.spartanweaponry;

import com.oblivioussp.spartanweaponry.entity.projectile.EntityThrownWeapon;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.RayTraceResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = EntityThrownWeapon.class)
public abstract class EntityThrownWeaponMixin extends EntityArrow {

    @Shadow(remap = false)
    public abstract ItemStack getWeaponStack();

    public EntityThrownWeaponMixin(net.minecraft.world.World worldIn) {
        super(worldIn);
    }

    @Inject(method = "onHit", at = @At("HEAD"))
    private void spartanFire_onHit(RayTraceResult raytrace, CallbackInfo ci) {
        ItemStack weapon = getWeaponStack();
        if (weapon.isEmpty()) return;
        String regName = weapon.getItem().getRegistryName() != null ? weapon.getItem().getRegistryName().getPath() : "";
        boolean isDragonsteel = regName.contains("fire_dragonsteel")
                || regName.contains("ice_dragonsteel")
                || regName.contains("lightning_dragonsteel");
        if (isDragonsteel) {
            this.setDamage(this.getDamage() * 3.1);
        }
    }
}
