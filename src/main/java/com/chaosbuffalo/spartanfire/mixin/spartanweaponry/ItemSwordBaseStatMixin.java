package com.chaosbuffalo.spartanfire.mixin.spartanweaponry;

import com.chaosbuffalo.spartanfire.util.DragonsteelStats;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.oblivioussp.spartanweaponry.item.ItemSwordBase;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(value = ItemSwordBase.class)
public abstract class ItemSwordBaseStatMixin {

    @Inject(method = "getAttackDamage", at = @At("HEAD"), cancellable = true, remap = false)
    private void spartanFire_getAttackDamage(CallbackInfoReturnable<Float> cir) {
        ItemSwordBase self = (ItemSwordBase)(Object)this;
        if (DragonsteelStats.isDragonsteelWeapon(self)) {
            String weaponType = DragonsteelStats.getWeaponType(self);
            if (weaponType != null) {
                Float custom = DragonsteelStats.DAMAGE_MAP.get(weaponType);
                if (custom != null) {
                    cir.setReturnValue(custom);
                }
            }
        }
    }

    @Inject(method = "getItemAttributeModifiers", at = @At("RETURN"), cancellable = true, remap = false)
    private void spartanFire_getItemAttributeModifiers(EntityEquipmentSlot slot, CallbackInfoReturnable<Multimap<String, AttributeModifier>> cir) {
        if (slot != EntityEquipmentSlot.MAINHAND) return;
        ItemSwordBase self = (ItemSwordBase)(Object)this;
        if (!DragonsteelStats.isDragonsteelWeapon(self)) return;
        String weaponType = DragonsteelStats.getWeaponType(self);
        if (weaponType == null) return;
        Double customSpeed = DragonsteelStats.SPEED_MAP.get(weaponType);
        if (customSpeed == null) return;

        Multimap<String, AttributeModifier> original = cir.getReturnValue();
        HashMultimap<String, AttributeModifier> map = HashMultimap.create();

        for (Map.Entry<String, AttributeModifier> entry : original.entries()) {
            String attrName = entry.getKey();
            AttributeModifier modifier = entry.getValue();
            if (attrName.equals("generic.attackSpeed") || attrName.contains("attackSpeed")) {
                AttributeModifier newMod = new AttributeModifier(
                        modifier.getID(),
                        modifier.getName(),
                        customSpeed,
                        modifier.getOperation()
                );
                map.put(attrName, newMod);
            } else if (attrName.equals("generic.attackDamage") || attrName.contains("attackDamage")) {
                Float customDamage = DragonsteelStats.DAMAGE_MAP.get(weaponType);
                if (customDamage != null) {
                    AttributeModifier newMod = new AttributeModifier(
                            modifier.getID(),
                            modifier.getName(),
                            customDamage,
                            modifier.getOperation()
                    );
                    map.put(attrName, newMod);
                } else {
                    map.put(attrName, modifier);
                }
            } else {
                map.put(attrName, modifier);
            }
        }
        cir.setReturnValue(map);
    }
}
