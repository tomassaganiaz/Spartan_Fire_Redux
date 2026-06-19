package com.chaosbuffalo.spartanfire.mixin.spartanweaponry;

import com.oblivioussp.spartanweaponry.entity.projectile.EntityBolt;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value = EntityBolt.class)
public abstract class EntityBoltMixin extends EntityArrow {

    @Shadow(remap = false) public abstract float getArmorPiercingFactor();

    public EntityBoltMixin(World worldIn) { super(worldIn); }

    @Overwrite(remap = false)
    protected void onHit(RayTraceResult raytrace) {
        if (raytrace.entityHit instanceof EntityLivingBase) {
            EntityLivingBase entity = (EntityLivingBase) raytrace.entityHit;
            EntityLivingBase shooter = (EntityLivingBase) this.shootingEntity;
            if (shooter == null) shooter = entity;
            float f = (float) this.getDamage();
            if (this.getIsCritical()) f += f / 2.0F;
            entity.hurtResistantTime = 0;
            if (entity.attackEntityFrom(DamageSource.causeArrowDamage(this, shooter != null ? shooter : this), f)) {
                entity.hurtResistantTime = 0;
                float armorPiercingFactor = this.getArmorPiercingFactor();
                if (armorPiercingFactor > 0.0F) {
                    entity.hurtResistantTime = 0;
                    entity.attackEntityFrom(DamageSource.causeArrowDamage(this, shooter != null ? shooter : this), f * armorPiercingFactor);
                }
                this.arrowHit(entity);
            }
            else f = MathHelper.clamp(f, 0.0F, entity.getHealth());
        }
        this.setDead();
    }
}
