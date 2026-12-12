package zinc.tdxs.recipe;

import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import zinc.tdxs.TraditionXiushui;

public final class ModRecipeSerializers {
    public static final RecipeSerializer<WaterBottleTeaRecipe> WATER_BOTTLE_TEA = Registry.register(
            Registries.RECIPE_SERIALIZER,
            new Identifier(TraditionXiushui.MOD_ID, "water_bottle_tea"),
            new WaterBottleTeaRecipe.Serializer());

    private ModRecipeSerializers() {
    }

    public static void register() {
    }
}
