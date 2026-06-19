package com.chaosbuffalo.spartanfire.recipes;

import com.github.Redux.iceandfire.item.IafItemRegistry;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraftforge.registries.IForgeRegistryEntry;

import javax.annotation.Nullable;
import java.util.*;

public class FlamedIcedShockedThrowingRecipes extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe {

    private static final Map<Item, Item> weaponMapFire;
    private static final Map<Item, Item> weaponMapIce;
    private static final Map<Item, Item> weaponMapLightning;

    static {
        Map<Item, Item> tempFireMap = new HashMap<>();
        tempFireMap.put(Item.getByNameOrId("spartanfire:throwing_knife_dragonbone"), Item.getByNameOrId("spartanfire:throwing_knife_fire_dragonbone"));
        tempFireMap.put(Item.getByNameOrId("spartanfire:javelin_dragonbone"), Item.getByNameOrId("spartanfire:javelin_fire_dragonbone"));
        tempFireMap.put(Item.getByNameOrId("spartanfire:boomerang_dragonbone"), Item.getByNameOrId("spartanfire:boomerang_fire_dragonbone"));
        weaponMapFire = Collections.unmodifiableMap(tempFireMap);

        Map<Item, Item> tempIceMap = new HashMap<>();
        tempIceMap.put(Item.getByNameOrId("spartanfire:throwing_knife_dragonbone"), Item.getByNameOrId("spartanfire:throwing_knife_ice_dragonbone"));
        tempIceMap.put(Item.getByNameOrId("spartanfire:javelin_dragonbone"), Item.getByNameOrId("spartanfire:javelin_ice_dragonbone"));
        tempIceMap.put(Item.getByNameOrId("spartanfire:boomerang_dragonbone"), Item.getByNameOrId("spartanfire:boomerang_ice_dragonbone"));
        weaponMapIce = Collections.unmodifiableMap(tempIceMap);

        Map<Item, Item> tempLightningMap = new HashMap<>();
        tempLightningMap.put(Item.getByNameOrId("spartanfire:throwing_knife_dragonbone"), Item.getByNameOrId("spartanfire:throwing_knife_lightning_dragonbone"));
        tempLightningMap.put(Item.getByNameOrId("spartanfire:javelin_dragonbone"), Item.getByNameOrId("spartanfire:javelin_lightning_dragonbone"));
        tempLightningMap.put(Item.getByNameOrId("spartanfire:boomerang_dragonbone"), Item.getByNameOrId("spartanfire:boomerang_lightning_dragonbone"));
        weaponMapLightning = Collections.unmodifiableMap(tempLightningMap);
    }

    @Override
    public boolean matches(InventoryCrafting inv, World worldIn) {
        return validInput(inv) != null;
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting inv) {
        RecipeResult result = validInput(inv);
        if (result == null) return ItemStack.EMPTY;

        return new ItemStack(result.output);
    }

    @Override
    public boolean canFit(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public ItemStack getRecipeOutput() {
        return ItemStack.EMPTY;
    }

    @Nullable
    private RecipeResult validInput(InventoryCrafting inv) {
        int numStacks = 0;
        int bloodSlot = -1;
        int weaponSlot = -1;
        List<Integer> occupiedSlots = new ArrayList<>();

        for (int i = 0; i < inv.getSizeInventory(); i++) {
            if (!inv.getStackInSlot(i).isEmpty()) {
                numStacks++;
                occupiedSlots.add(i);
            }
        }
        if (numStacks != 2) return null;

        for (int i : occupiedSlots) {
            ItemStack itemStack = inv.getStackInSlot(i);

            Item bloodItem = itemStack.getItem();
            if (bloodItem == IafItemRegistry.fire_dragon_blood
                    || bloodItem == IafItemRegistry.ice_dragon_blood
                    || bloodItem == IafItemRegistry.lightning_dragon_blood) {
                bloodSlot = i;
            } else if (weaponMapFire.containsKey(itemStack.getItem()) && !itemStack.isItemDamaged()) {
                NBTTagCompound compound = itemStack.getTagCompound();
                if (compound == null || compound.getByte("Original") != 1) return null;
                weaponSlot = i;
            } else {
                return null;
            }
        }
        if (bloodSlot == -1 || weaponSlot == -1) return null;

        Item bloodItem = inv.getStackInSlot(bloodSlot).getItem();
        Item inputWeapon = inv.getStackInSlot(weaponSlot).getItem();

        Item output;
        if (bloodItem == IafItemRegistry.fire_dragon_blood) {
            output = weaponMapFire.get(inputWeapon);
        } else if (bloodItem == IafItemRegistry.ice_dragon_blood) {
            output = weaponMapIce.get(inputWeapon);
        } else {
            output = weaponMapLightning.get(inputWeapon);
        }

        if (output == null) return null;
        return new RecipeResult(output);
    }

    private static class RecipeResult {
        final Item output;

        RecipeResult(Item output) {
            this.output = output;
        }
    }
}
