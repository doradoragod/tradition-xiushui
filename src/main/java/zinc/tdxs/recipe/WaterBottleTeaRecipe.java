package zinc.tdxs.recipe;

import com.google.gson.JsonObject;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.potion.PotionUtil;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.ShapedRecipe;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;

public class WaterBottleTeaRecipe implements CraftingRecipe {
    private final Identifier id;
    private final Ingredient flower;
    private final ItemStack output;

    public WaterBottleTeaRecipe(Identifier id, Ingredient flower, ItemStack output) {
        this.id = id;
        this.flower = flower;
        this.output = output;
    }

    @Override
    public boolean matches(RecipeInputInventory inventory, World world) {
        boolean foundWater = false;
        boolean foundFlower = false;

        for (int slot = 0; slot < inventory.size(); slot++) {
            ItemStack stack = inventory.getStack(slot);
            if (stack.isEmpty()) {
                continue;
            }
            if (!foundWater && stack.isOf(Items.POTION) && PotionUtil.getPotion(stack) == Potions.WATER) {
                foundWater = true;
            } else if (!foundFlower && flower.test(stack)) {
                foundFlower = true;
            } else {
                return false;
            }
        }
        return foundWater && foundFlower;
    }

    @Override
    public ItemStack craft(RecipeInputInventory inventory, DynamicRegistryManager registryManager) {
        return output.copy();
    }

    @Override
    public boolean fits(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public ItemStack getOutput(DynamicRegistryManager registryManager) {
        return output;
    }

    @Override
    public DefaultedList<ItemStack> getRemainder(RecipeInputInventory inventory) {
        return DefaultedList.ofSize(inventory.size(), ItemStack.EMPTY);
    }

    @Override
    public DefaultedList<Ingredient> getIngredients() {
        DefaultedList<Ingredient> ingredients = DefaultedList.of();
        ingredients.add(Ingredient.ofItems(Items.POTION));
        ingredients.add(flower);
        return ingredients;
    }

    @Override
    public Identifier getId() {
        return id;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipeSerializers.WATER_BOTTLE_TEA;
    }

    @Override
    public CraftingRecipeCategory getCategory() {
        return CraftingRecipeCategory.MISC;
    }

    public static class Serializer implements RecipeSerializer<WaterBottleTeaRecipe> {
        @Override
        public WaterBottleTeaRecipe read(Identifier id, JsonObject json) {
            Ingredient flower = Ingredient.fromJson(json.get("ingredient"));
            ItemStack output = ShapedRecipe.outputFromJson(json.getAsJsonObject("result"));
            return new WaterBottleTeaRecipe(id, flower, output);
        }

        @Override
        public WaterBottleTeaRecipe read(Identifier id, PacketByteBuf buf) {
            return new WaterBottleTeaRecipe(id, Ingredient.fromPacket(buf), buf.readItemStack());
        }

        @Override
        public void write(PacketByteBuf buf, WaterBottleTeaRecipe recipe) {
            recipe.flower.write(buf);
            buf.writeItemStack(recipe.output);
        }
    }
}
