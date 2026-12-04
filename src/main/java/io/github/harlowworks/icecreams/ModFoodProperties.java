package io.github.harlowworks.icecreams;

import net.minecraft.world.food.FoodProperties;

public class ModFoodProperties {

    public static final FoodProperties CREAM = new FoodProperties.Builder().nutrition(1).saturationModifier(0.3F).build();
    public static final FoodProperties ICE_CREAM_CONE = new FoodProperties.Builder().nutrition(6).saturationModifier(0.3F).build();
    public static final FoodProperties CONE = new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build();

}
