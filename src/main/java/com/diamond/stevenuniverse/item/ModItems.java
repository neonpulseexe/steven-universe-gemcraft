package com.diamond.stevenuniverse.item;

import com.diamond.stevenuniverse.StevenUniverse;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, StevenUniverse.MOD_ID);

    public static final RegistryObject<Item> PINK_DIAMOND = ITEMS.register("pink_diamond",
            () -> new Item(new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> ROSE_SWORD = ITEMS.register("rose_sword",
            () -> new SwordItem(Tiers.NETHERITE, 6, -2.2F, new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> PINK_DIAMOND_HELMET = ITEMS.register("pink_diamond_helmet",
            () -> new ArmorItem(ModArmorMaterials.PINK_DIAMOND, ArmorItem.Type.HELMET,
                    new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> PINK_DIAMOND_CHESTPLATE = ITEMS.register("pink_diamond_chestplate",
            () -> new ArmorItem(ModArmorMaterials.PINK_DIAMOND, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> PINK_DIAMOND_LEGGINGS = ITEMS.register("pink_diamond_leggings",
            () -> new ArmorItem(ModArmorMaterials.PINK_DIAMOND, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> PINK_DIAMOND_BOOTS = ITEMS.register("pink_diamond_boots",
            () -> new ArmorItem(ModArmorMaterials.PINK_DIAMOND, ArmorItem.Type.BOOTS,
                    new Item.Properties().fireResistant()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
