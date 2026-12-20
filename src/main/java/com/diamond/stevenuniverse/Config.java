package com.diamond.stevenuniverse;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = StevenUniverse.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue FIRE_RESISTANT_ITEMS = BUILDER
            .comment("Whether Pink Diamond, Rose's Sword, and Pink Diamond armor resist fire and lava")
            .define("fireResistantItems", true);

    public static final ForgeConfigSpec.BooleanValue SHOW_ARMOR_CREATIVE_TAB = BUILDER
            .comment("Whether the Steven Universe: Armor creative tab is displayed")
            .define("showArmorCreativeTab", true);

    public static final ForgeConfigSpec.DoubleValue ROSE_SWORD_ATTACK_DAMAGE = BUILDER
            .comment("Base attack damage bonus applied to Rose's Sword")
            .defineInRange("roseSwordAttackDamage", 6.0D, 1.0D, 100.0D);

    static final ForgeConfigSpec SPEC = BUILDER.build();
}