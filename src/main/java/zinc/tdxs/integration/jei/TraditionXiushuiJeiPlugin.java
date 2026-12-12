package zinc.tdxs.integration.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import zinc.tdxs.TraditionXiushui;
import zinc.tdxs.block.ModBlocks;
import zinc.tdxs.item.ModMaterials;
import zinc.tdxs.screen.XiushuiRenScreen;

import java.util.List;

@JeiPlugin
public class TraditionXiushuiJeiPlugin implements IModPlugin {
    public static final RecipeType<TofuJeiRecipe> TOFU_MAKING = RecipeType.create(
            TraditionXiushui.MOD_ID, "tofu_making", TofuJeiRecipe.class);

    @Override
    public Identifier getPluginUid() {
        return new Identifier(TraditionXiushui.MOD_ID, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new TofuJeiRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        List<ItemStack> fuels = List.of(
                new ItemStack(Items.COAL), new ItemStack(Items.CHARCOAL),
                new ItemStack(Items.STICK), new ItemStack(Items.OAK_PLANKS),
                new ItemStack(Items.OAK_LOG), new ItemStack(Items.LAVA_BUCKET));
        TofuJeiRecipe recipe = new TofuJeiRecipe(
                new ItemStack(ModMaterials.SOYBEAN), new ItemStack(Items.WATER_BUCKET),
                new ItemStack(Items.SLIME_BALL), fuels, new ItemStack(ModMaterials.TOFU, 2));
        registration.addRecipes(TOFU_MAKING, List.of(recipe));
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(ModBlocks.XIUSHUIREN_ITEM, TOFU_MAKING);
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(XiushuiRenScreen.class, 96, 19, 22, 16, TOFU_MAKING);
    }
}
