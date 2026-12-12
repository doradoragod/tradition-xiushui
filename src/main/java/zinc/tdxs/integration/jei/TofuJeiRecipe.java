package zinc.tdxs.integration.jei;

import net.minecraft.item.ItemStack;

import java.util.List;

public record TofuJeiRecipe(ItemStack soybean, ItemStack water, ItemStack coagulant,
                            List<ItemStack> fuels, ItemStack output) {
}
