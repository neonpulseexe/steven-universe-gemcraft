package com.diamond.stevenuniverse.item;

import com.diamond.stevenuniverse.Config;
import com.diamond.stevenuniverse.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final String MOD_ID = "stevenuniverse";

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    public static final RegistryObject<CreativeModeTab> STEVEN_UNIVERSE_TAB =
            CREATIVE_MODE_TABS.register("steven_universe_tab", () ->
                    CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.PINK_DIAMOND.get()))
                            .title(Component.translatable("creativetab.steven_universe_tab"))
                            .displayItems((parameters, output) -> {
                                output.accept(ModItems.PINK_DIAMOND.get());
                                output.accept(ModBlocks.BEACH_CITY_WARP_PAD.get());
                            })
                            .build());

    public static final RegistryObject<CreativeModeTab> STEVEN_UNIVERSE_ARMOR_TAB =
            CREATIVE_MODE_TABS.register("steven_universe_armor_tab", () ->
                    CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.PINK_DIAMOND_CHESTPLATE.get()))
                            .title(Component.translatable("creativetab.steven_universe_armor_tab"))
                            .displayItems((parameters, output) -> {
                                if (Config.SHOW_ARMOR_CREATIVE_TAB.get()) {
                                    // Pink Diamond Armor Set
                                    output.accept(ModItems.PINK_DIAMOND_HELMET.get());
                                    output.accept(ModItems.PINK_DIAMOND_CHESTPLATE.get());
                                    output.accept(ModItems.PINK_DIAMOND_LEGGINGS.get());
                                    output.accept(ModItems.PINK_DIAMOND_BOOTS.get());

                                    // Steven Armor Set
                                    output.accept(ModItems.STEVEN_HELMET.get());
                                    output.accept(ModItems.STEVEN_CHESTPLATE.get());
                                    output.accept(ModItems.STEVEN_LEGGINGS.get());
                                    output.accept(ModItems.STEVEN_BOOTS.get());
                                }
                            })
                            .build());

    public static final RegistryObject<CreativeModeTab> STEVEN_UNIVERSE_COMBAT_TAB =
            CREATIVE_MODE_TABS.register("steven_universe_combat_tab", () ->
                    CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.STEVEN_SHIELD.get()))
                            .title(Component.translatable("creativetab.steven_universe_combat_tab"))
                            .displayItems((parameters, output) -> {
                                output.accept(ModItems.STEVEN_SHIELD.get());
                                output.accept(ModItems.ROSE_SWORD.get());
                                output.accept(ModItems.GEM_REJUVENATOR.get());
                                output.accept(ModItems.GEM_BUBBLE.get());
                            })
                            .build());

    public static final RegistryObject<CreativeModeTab> STEVEN_UNIVERSE_DISCS_TAB =
            CREATIVE_MODE_TABS.register("steven_universe_discs_tab", () ->
                    CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.FAVORITE_PART_OF_OTHER_FRIENDS_DISC.get()))
                            .title(Component.translatable("creativetab.steven_universe_discs_tab"))
                            .displayItems((parameters, output) ->
                                    output.accept(ModItems.FAVORITE_PART_OF_OTHER_FRIENDS_DISC.get()))
                            .build());

    public static final RegistryObject<CreativeModeTab> STEVEN_UNIVERSE_FOOD_TAB =
            CREATIVE_MODE_TABS.register("steven_universe_food_tab", () ->
                    CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.COOKIE_CAT.get()))
                            .title(Component.translatable("creativetab.steven_universe_food_tab"))
                            .displayItems((parameters, output) ->
                                    output.accept(ModItems.COOKIE_CAT.get()))
                            .build());

    public static final RegistryObject<CreativeModeTab> STEVEN_UNIVERSE_DECORATIVE_TAB =
            CREATIVE_MODE_TABS.register("steven_universe_decorative_tab", () ->
                    CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModBlocks.SPINELS_INJECTOR.get()))
                            .title(Component.translatable("creativetab.steven_universe_decorative_tab"))
                            .displayItems((parameters, output) ->
                                    output.accept(ModBlocks.SPINELS_INJECTOR.get()))
                            .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}