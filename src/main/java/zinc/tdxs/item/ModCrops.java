package zinc.tdxs.item;

import net.minecraft.item.AliasedBlockItem;
import net.minecraft.item.FoodComponents;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import zinc.tdxs.TraditionXiushui;
import zinc.tdxs.block.ModBlocks;

public class ModCrops {

    public static final Item Taro = registerItems("taro", new AliasedBlockItem(ModBlocks.TARO_CROP, new Item.Settings().food(FoodComponents.POTATO)));
    public static final Item Sweet_Potato = registerItems("sweet_potato", new AliasedBlockItem(ModBlocks.SWEET_POTATO_CROP, new Item.Settings().food(FoodComponents.POTATO)));
    public static final Item Baked_Taro = registerItems("baked_taro", new Item(new Item.Settings().food(FoodComponents.BAKED_POTATO)));

    public static Item registerItems(String id, Item item) {
        return Registry.register(Registries.ITEM, RegistryKey.of(Registries.ITEM.getKey(), new Identifier(TraditionXiushui.MOD_ID, id)), item);
    }

    public static void registerItems() {
    }
}
