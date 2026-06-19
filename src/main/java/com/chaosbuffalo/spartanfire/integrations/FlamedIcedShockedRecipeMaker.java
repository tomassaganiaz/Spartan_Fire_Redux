package com.chaosbuffalo.spartanfire.integrations;

import com.github.Redux.iceandfire.item.IafItemRegistry;
import net.minecraft.item.Item;

import java.util.ArrayList;
import java.util.List;

public abstract class FlamedIcedShockedRecipeMaker {

    public static List<ShapelessCatalystRecipeWrapper> getFlamedIcedShockedRecipes() {
        List<ShapelessCatalystRecipeWrapper> recipes = new ArrayList<>();

        addRecipes(recipes, "throwing_knife", IafItemRegistry.fire_dragon_blood, "_fire_dragonbone");
        addRecipes(recipes, "throwing_knife", IafItemRegistry.ice_dragon_blood, "_ice_dragonbone");
        addRecipes(recipes, "throwing_knife", IafItemRegistry.lightning_dragon_blood, "_lightning_dragonbone");

        addRecipes(recipes, "javelin", IafItemRegistry.fire_dragon_blood, "_fire_dragonbone");
        addRecipes(recipes, "javelin", IafItemRegistry.ice_dragon_blood, "_ice_dragonbone");
        addRecipes(recipes, "javelin", IafItemRegistry.lightning_dragon_blood, "_lightning_dragonbone");

        addRecipes(recipes, "boomerang", IafItemRegistry.fire_dragon_blood, "_fire_dragonbone");
        addRecipes(recipes, "boomerang", IafItemRegistry.ice_dragon_blood, "_ice_dragonbone");
        addRecipes(recipes, "boomerang", IafItemRegistry.lightning_dragon_blood, "_lightning_dragonbone");

        return recipes;
    }

    private static void addRecipes(List<ShapelessCatalystRecipeWrapper> recipes, String weapon, Item catalyst, String suffix) {
        Item input = Item.getByNameOrId("spartanfire:" + weapon + "_dragonbone");
        Item output = Item.getByNameOrId("spartanfire:" + weapon + suffix);
        recipes.add(new ShapelessCatalystRecipeWrapper(input, output, catalyst));
    }
}
