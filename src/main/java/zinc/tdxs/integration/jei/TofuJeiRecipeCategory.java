package zinc.tdxs.integration.jei;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import zinc.tdxs.block.ModBlocks;

public class TofuJeiRecipeCategory implements IRecipeCategory<TofuJeiRecipe> {
    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable arrow;

    public TofuJeiRecipeCategory(IGuiHelper guiHelper) {
        background = guiHelper.createBlankDrawable(154, 55);
        icon = guiHelper.createDrawableItemStack(new ItemStack(ModBlocks.XIUSHUIREN_ITEM));
        arrow = guiHelper.getRecipeArrow();
    }

    @Override
    public RecipeType<TofuJeiRecipe> getRecipeType() {
        return TraditionXiushuiJeiPlugin.TOFU_MAKING;
    }

    @Override
    public Text getTitle() {
        return Text.translatable("jei.tradition-xiushui.tofu_making");
    }

    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, TofuJeiRecipe recipe, IFocusGroup focuses) {
        builder.addInputSlot(1, 1).setStandardSlotBackground().addItemStack(recipe.soybean());
        builder.addInputSlot(23, 1).setStandardSlotBackground().addItemStack(recipe.water());
        builder.addInputSlot(45, 1).setStandardSlotBackground().addItemStack(recipe.coagulant());
        builder.addInputSlot(67, 1).setStandardSlotBackground().addItemStacks(recipe.fuels());
        builder.addOutputSlot(132, 1).setOutputSlotBackground().addItemStack(recipe.output());
    }

    @Override
    public void draw(TofuJeiRecipe recipe, mezz.jei.api.gui.ingredient.IRecipeSlotsView recipeSlotsView,
                     DrawContext context, double mouseX, double mouseY) {
        arrow.draw(context, 99, 2);
        context.drawText(MinecraftClient.getInstance().textRenderer,
                Text.translatable("jei.tradition-xiushui.processing_time", 20),
                1, 30, 0xFF404040, false);
        context.drawText(MinecraftClient.getInstance().textRenderer,
                Text.translatable("jei.tradition-xiushui.water_uses", 16),
                1, 42, 0xFF404040, false);
    }
}
