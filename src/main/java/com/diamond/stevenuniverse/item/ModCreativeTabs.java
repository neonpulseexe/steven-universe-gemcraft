package com.diamond.stevenuniverse.item;

import com.diamond.stevenuniverse.StevenUniverse;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, StevenUniverse.MOD_ID);

    public static final RegistryObject<CreativeModeTab> STEVEN_UNIVERSE_TAB = CREATIVE_MODE_TABS.register("steven_universe_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.PINK_DIAMOND.get()))
                    .title(Component.translatable("creativetab.steven_universe_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.PINK_DIAMOND.get());
                        output.accept(ModItems.ROSE_SWORD.get());
                    })
                    .build());

    public static final RegistryObject<CreativeModeTab> STEVEN_UNIVERSE_ARMOR_TAB = CREATIVE_MODE_TABS.register("steven_universe_armor_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.PINK_DIAMOND_CHESTPLATE.get()))
                    .title(Component.translatable("creativetab.steven_universe_armor_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.PINK_DIAMOND_HELMET.get());
                        output.accept(ModItems.PINK_DIAMOND_CHESTPLATE.get());
                        output.accept(ModItems.PINK_DIAMOND_LEGGINGS.get());
                        output.accept(ModItems.PINK_DIAMOND_BOOTS.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}