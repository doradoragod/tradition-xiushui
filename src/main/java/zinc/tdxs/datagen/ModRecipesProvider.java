package zinc.tdxs.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.CookingRecipeJsonBuilder;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import zinc.tdxs.item.ModCrops;
import zinc.tdxs.item.ModFoods;
import zinc.tdxs.item.ModMaterials;

import java.util.function.Consumer;

public class ModRecipesProvider extends FabricRecipeProvider {
    public ModRecipesProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModCrops.Taro)
                .pattern("A")
                .input('A', Items.POTATO)
                .criterion(hasItem(Items.POTATO), conditionsFromItem(Items.POTATO))
                .offerTo(exporter);

        CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItems(ModCrops.Taro), RecipeCategory.FOOD, ModCrops.Baked_Taro, 0.35f, 200)
                .criterion(hasItem(ModCrops.Taro), conditionsFromItem(ModCrops.Taro))
                .offerTo(exporter, getRecipeName(ModCrops.Baked_Taro));

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModMaterials.Taro_Dough, 3)
                .pattern("AAA")
                .pattern(" B ")
                .input('A', ModCrops.Baked_Taro)
                .input('B', Items.WATER_BUCKET)
                .criterion(hasItem(ModCrops.Baked_Taro), conditionsFromItem(ModCrops.Baked_Taro))
                .offerTo(exporter, "tradition-xiushui:taro_dough1");

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModMaterials.Taro_Dough, 3)
                .pattern("BA ")
                .pattern("AA ")
                .input('A', ModCrops.Baked_Taro)
                .input('B', Items.WATER_BUCKET)
                .criterion(hasItem(ModCrops.Baked_Taro), conditionsFromItem(ModCrops.Baked_Taro))
                .offerTo(exporter, "tradition-xiushui:taro_dough2");

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModMaterials.Sweet_Potato_Dough, 3)
                .pattern("AAA")
                .pattern(" B ")
                .input('A', ModCrops.Sweet_Potato)
                .input('B', Items.WATER_BUCKET)
                .criterion(hasItem(ModCrops.Sweet_Potato), conditionsFromItem(ModCrops.Sweet_Potato))
                .offerTo(exporter, "tradition-xiushui:sweet_potato_dough1");

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModMaterials.Sweet_Potato_Dough, 3)
                .pattern("BA ")
                .pattern("AA ")
                .input('A', ModCrops.Sweet_Potato)
                .input('B', Items.WATER_BUCKET)
                .criterion(hasItem(ModCrops.Sweet_Potato), conditionsFromItem(ModCrops.Sweet_Potato))
                .offerTo(exporter, "tradition-xiushui:sweet_potato_dough2");

        ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModFoods.Raw_Shao_Zi)
                .pattern(" B ")
                .pattern("AAA")
                .input('A', ModMaterials.Taro_Dough)
                .input('B', Items.COOKED_PORKCHOP)
                .criterion(hasItem(ModMaterials.Taro_Dough), conditionsFromItem(ModMaterials.Taro_Dough))
                .offerTo(exporter);

        CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItems(ModFoods.Raw_Shao_Zi), RecipeCategory.FOOD, ModFoods.Shao_Zi, 0.35f, 200)
                .criterion(hasItem(ModFoods.Raw_Shao_Zi), conditionsFromItem(ModFoods.Raw_Shao_Zi))
                .offerTo(exporter, getRecipeName(ModFoods.Shao_Zi));
    }
}
