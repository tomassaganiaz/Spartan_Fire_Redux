package com.chaosbuffalo.spartanfire.util;

import com.oblivioussp.spartanweaponry.item.ItemSwordBase;

import java.util.HashMap;
import java.util.Map;

public class DragonsteelStats {

    public static final Map<String, Float> DAMAGE_MAP = new HashMap<>();
    public static final Map<String, Double> SPEED_MAP = new HashMap<>();

    static {
        DAMAGE_MAP.put("katana", 17.5f);
        DAMAGE_MAP.put("longsword", 36f);
        DAMAGE_MAP.put("rapier", 13.5f);
        DAMAGE_MAP.put("saber", 15f);
        DAMAGE_MAP.put("greatsword", 35.5f);
        DAMAGE_MAP.put("hammer", 47f);
        DAMAGE_MAP.put("staff", 34.5f);
        DAMAGE_MAP.put("glaive", 35.5f);
        DAMAGE_MAP.put("warhammer", 35.5f);
        DAMAGE_MAP.put("scythe", 36f);
        DAMAGE_MAP.put("halberd", 36.5f);
        DAMAGE_MAP.put("pike", 25f);
        DAMAGE_MAP.put("spear", 17f);
        DAMAGE_MAP.put("lance", 25f);
        DAMAGE_MAP.put("javelin", 22.5f);
        DAMAGE_MAP.put("throwing_axe", 24.5f);
        DAMAGE_MAP.put("throwing_knife", 23.5f);
        DAMAGE_MAP.put("battleaxe", 46f);
        DAMAGE_MAP.put("mace", 34.5f);
        DAMAGE_MAP.put("dagger", 23.5f);
        DAMAGE_MAP.put("parrying_dagger", 23.5f);

        SPEED_MAP.put("katana", -1.4);
        SPEED_MAP.put("longsword", -2.6);
        SPEED_MAP.put("rapier", -1.6);
        SPEED_MAP.put("saber", -2.4);
        SPEED_MAP.put("greatsword", -2.6);
        SPEED_MAP.put("hammer", -3.2);
        SPEED_MAP.put("staff", -2.6);
        SPEED_MAP.put("glaive", -3.0);
        SPEED_MAP.put("warhammer", -2.9);
        SPEED_MAP.put("scythe", -3.0);
        SPEED_MAP.put("halberd", -2.8);
        SPEED_MAP.put("pike", -2.6);
        SPEED_MAP.put("spear", -2.6);
        SPEED_MAP.put("lance", -2.75);
        SPEED_MAP.put("javelin", -2.8);
        SPEED_MAP.put("throwing_axe", -3.0);
        SPEED_MAP.put("throwing_knife", -1.5);
        SPEED_MAP.put("battleaxe", -3.0);
        SPEED_MAP.put("mace", -2.8);
        SPEED_MAP.put("dagger", -1.5);
        SPEED_MAP.put("parrying_dagger", -1.5);
    }

    public static boolean isDragonsteelWeapon(ItemSwordBase item) {
        if (item == null || item.getRegistryName() == null) return false;
        String name = item.getRegistryName().getPath();
        return name.endsWith("_fire_dragonsteel")
                || name.endsWith("_ice_dragonsteel")
                || name.endsWith("_lightning_dragonsteel");
    }

    public static String getWeaponType(ItemSwordBase item) {
        if (item == null || item.getRegistryName() == null) return null;
        String name = item.getRegistryName().getPath();
        for (String key : DAMAGE_MAP.keySet()) {
            if (name.startsWith(key + "_")) {
                return key;
            }
        }
        return null;
    }
}
