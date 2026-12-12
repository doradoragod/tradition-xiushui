package zinc.tdxs.item;

import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import zinc.tdxs.TraditionXiushui;
import zinc.tdxs.block.BBlock.Steamer;
import zinc.tdxs.block.ModBlocks;


public class ItemsGroupTDXS {

    public static  final RegistryKey<ItemGroup> TDXS_GROUP = register("tdxs_group");

    private  static RegistryKey<ItemGroup> register(String id){
        return  RegistryKey.of(RegistryKeys.ITEM_GROUP,new Identifier(TraditionXiushui.MOD_ID, id));
    }

    public static void registerGroups(){
        Registry.register(
                Registries.ITEM_GROUP,
                TDXS_GROUP,
                ItemGroup.create(ItemGroup.Row.TOP, 7)
                        .displayName(Text.translatable("itemgroup.tdxs_group"))
                        .icon(() -> new ItemStack(ModFoods.Shao_Zi))
                        .entries((displayContext, entries) ->
                        {
                            // Crops and harvests
                            entries.add(ModCrops.Taro);
                            entries.add(ModCrops.Sweet_Potato);
                            entries.add(ModMaterials.SOYBEAN);
                            entries.add(ModMaterials.PEANUT);
                            entries.add(ModMaterials.WHOLE_CHRYSANTHEMUM);
                            entries.add(ModMaterials.PICKLED_CHRYSANTHEMUM);

                            // Ground and processed ingredients
                            entries.add(ModMaterials.Sweet_Potato_Flour);
                            entries.add(ModMaterials.Wheat_Flour);
                            entries.add(ModMaterials.CRUSHED_PEANUT);
                            entries.add(ModMaterials.PEANUT_OIL);
                            entries.add(ModMaterials.SOY_MILK);
                            entries.add(ModMaterials.Taro_Dough);
                            entries.add(ModMaterials.TARO_DOUGH_PIECE);
                            entries.add(ModMaterials.Sweet_Potato_Dough);
                            entries.add(ModFoods.Raw_Shao_Zi);

                            // Finished foods and drinks
                            entries.add(ModCrops.Baked_Taro);
                            entries.add(ModFoods.Shao_Zi);
                            entries.add(ModFoods.Sweet_Potato_Shao_Zi);
                            entries.add(ModMaterials.TOFU);
                            entries.add(ModFoods.CoCo);
                            entries.add(ModMaterials.CHRYSANTHEMUM_TEA);
                            entries.add(ModMaterials.SALTY_CHRYSANTHEMUM_TEA);

                            // Processing blocks and containers
                            entries.add(ModBlocks.STONE_MILL_ITEM);
                            entries.add(ModBlocks.IRON_POT_ITEM);
                            entries.add(ModBlocks.XIUSHUIREN_ITEM);
                            entries.add(Steamer.EMPTY_STEAMER_ITEM);
                            entries.add(Steamer.STEAMER_ITEM);

                            // Special item
                            entries.add(ModMaterials.WILD_DOG_MILK);

}
                        ).build());

    }
}


