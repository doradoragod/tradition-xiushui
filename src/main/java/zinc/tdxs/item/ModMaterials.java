package zinc.tdxs.item;

import net.minecraft.item.Item;
import net.minecraft.item.FoodComponents;
import net.minecraft.item.AliasedBlockItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import zinc.tdxs.TraditionXiushui;
import zinc.tdxs.block.ModBlocks;

public class ModMaterials {

    public static final Item Taro_Dough = registerItems("taro_dough", new Item(new Item.Settings()));
    public static final Item TARO_DOUGH_PIECE = registerItems("taro_dough_piece", new Item(new Item.Settings()));
    public static final Item Sweet_Potato_Dough = registerItems("sweet_potato_dough", new Item(new Item.Settings()));
    public static final Item Sweet_Potato_Flour = registerItems("sweet_potato_flour", new Item(new Item.Settings()));
    public static final Item Wheat_Flour = registerItems("wheat_flour", new Item(new Item.Settings()));
    public static final Item TOFU = registerItems("tofu", new Item(new Item.Settings().food(FoodComponents.COOKED_BEEF)));
    public static final Item PEANUT_OIL = registerItems("peanut_oil", new Item(new Item.Settings()));
    public static final Item SOYBEAN = registerItems("soybean",
            new AliasedBlockItem(ModBlocks.SOYBEAN_CROP, new Item.Settings()));
    public static final Item PEANUT = registerItems("peanut",
            new AliasedBlockItem(ModBlocks.PEANUT_CROP, new Item.Settings()));
    public static final Item SOY_MILK = registerItems("soy_milk", new Item(new Item.Settings()));
    public static final Item CRUSHED_PEANUT = registerItems("crushed_peanut", new Item(new Item.Settings()));
    public static final Item WILD_DOG_MILK = registerItems("wild_dog_milk",
            new WildDogMilkItem(new Item.Settings().maxCount(1)));
    public static final Item WHOLE_CHRYSANTHEMUM = registerItems("whole_chrysanthemum", new Item(new Item.Settings()));
    public static final Item PICKLED_CHRYSANTHEMUM = registerItems("pickled_chrysanthemum", new Item(new Item.Settings()));
    public static final Item CHRYSANTHEMUM_TEA = ModBlocks.CHRYSANTHEMUM_TEA_ITEM;
    public static final Item SALTY_CHRYSANTHEMUM_TEA = ModBlocks.SALTY_CHRYSANTHEMUM_TEA_ITEM;

    public static Item registerItems(String id, Item item) {
        return Registry.register(Registries.ITEM, RegistryKey.of(Registries.ITEM.getKey(), new Identifier(TraditionXiushui.MOD_ID, id)), item);
    }

    public static void registerItems() {
    }
}


