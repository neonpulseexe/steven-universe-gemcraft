package com.diamond.stevenuniverse.item;

import com.diamond.stevenuniverse.StevenUniverse;
import com.diamond.stevenuniverse.sound.ModSounds;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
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

    public static final RegistryObject<Item> STEVEN_HELMET = ITEMS.register("steven_helmet",
            () -> new ArmorItem(ModArmorMaterials.STEVEN, ArmorItem.Type.HELMET,
                    new Item.Properties()));

    public static final RegistryObject<Item> STEVEN_CHESTPLATE = ITEMS.register("steven_chestplate",
            () -> new ArmorItem(ModArmorMaterials.STEVEN, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties()));

    public static final RegistryObject<Item> STEVEN_LEGGINGS = ITEMS.register("steven_leggings",
            () -> new ArmorItem(ModArmorMaterials.STEVEN, ArmorItem.Type.LEGGINGS,
                    new Item.Properties()));

    public static final RegistryObject<Item> STEVEN_BOOTS = ITEMS.register("steven_boots",
            () -> new ArmorItem(ModArmorMaterials.STEVEN, ArmorItem.Type.BOOTS,
                    new Item.Properties()));

    public static final RegistryObject<Item> STEVEN_SHIELD = ITEMS.register("steven_shield",
            () -> new ShieldItem(new Item.Properties().durability(500)));
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

    public static final RegistryObject<Item> FAVORITE_PART_OF_OTHER_FRIENDS_DISC =
            ITEMS.register("favorite_part_of_other_friends_disc",
                    () -> new RecordItem(
                            1,
                            ModSounds.FAVORITE_PART_OF_OTHER_FRIENDS,
                            new Item.Properties().stacksTo(1).rarity(Rarity.RARE),
                            600
                    ));

    public static final RegistryObject<Item> GEM_REJUVENATOR = ITEMS.register("gem_rejuvenator",
            () -> new GemRejuvenatorItem(Tiers.IRON, 4, -2.2f,
                    new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));

    public static final RegistryObject<Item> GEM_BUBBLE = ITEMS.register("gem_bubble",
            () -> new GemBubbleItem(new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));

    public static final RegistryObject<Item> COOKIE_CAT = ITEMS.register("cookie_cat",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationMod(0.6f)
                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 100, 0), 1.0f)
                    .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 160, 0), 1.0f)
                    .build())));
}
