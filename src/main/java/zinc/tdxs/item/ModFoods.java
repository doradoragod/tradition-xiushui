package zinc.tdxs.item;

import net.minecraft.item.FoodComponents;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import zinc.tdxs.TraditionXiushui;

public class ModFoods {

    public static final Item Shao_Zi = registerItems("shaozi", new Item(new Item.Settings().food(ModFoodComponents.SHAOZI)));
    public static final Item Sweet_Potato_Shao_Zi = registerItems("sweet_potato_shaozi", new Item(new Item.Settings().food(ModFoodComponents.SHAOZI)));
    public static final Item Raw_Shao_Zi = registerItems("raw_shaozi", new Item(new Item.Settings().food(FoodComponents.POTATO)));
    public static final Item CoCo = registerItems("coco", new Item(new Item.Settings().food(FoodComponents.GOLDEN_APPLE)));

    public static Item registerItems(String id, Item item) {
        return Registry.register(Registries.ITEM, RegistryKey.of(Registries.ITEM.getKey(), new Identifier(TraditionXiushui.MOD_ID, id)), item);
    }

    public static void registerItems() {
    }
}
