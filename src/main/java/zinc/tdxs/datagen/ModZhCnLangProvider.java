package zinc.tdxs.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import zinc.tdxs.block.BBlock.Steamer;
import zinc.tdxs.block.ModBlocks;
import zinc.tdxs.item.ModCrops;
import zinc.tdxs.item.ModFoods;
import zinc.tdxs.item.ModMaterials;

public class ModZhCnLangProvider extends FabricLanguageProvider {
    public ModZhCnLangProvider(FabricDataOutput dataOutput) {
        super(dataOutput, "zh_cn");
    }

    @Override
    public void generateTranslations(TranslationBuilder translationBuilder) {
        translationBuilder.add(ModFoods.Shao_Zi, "修水哨子");
        translationBuilder.add(ModFoods.Sweet_Potato_Shao_Zi, "红薯哨子");
        translationBuilder.add(ModFoods.Raw_Shao_Zi, "生哨子");
        translationBuilder.add(ModFoods.CoCo, "CoCo奶茶");
        translationBuilder.add(ModCrops.Taro, "芋头");
        translationBuilder.add(ModCrops.Sweet_Potato, "红薯");
        translationBuilder.add(ModCrops.Baked_Taro, "熟芋头");
        translationBuilder.add(ModMaterials.Taro_Dough, "芋头面团");
        translationBuilder.add(ModMaterials.Sweet_Potato_Dough, "红薯面团");
        translationBuilder.add(ModMaterials.Sweet_Potato_Flour, "红薯粉");
        translationBuilder.add(ModMaterials.Wheat_Flour, "小麦面粉");
        translationBuilder.add(ModMaterials.TOFU, "豆腐");
        translationBuilder.add(ModMaterials.PEANUT_OIL, "花生油");
        translationBuilder.add(ModMaterials.SOYBEAN, "大豆");
        translationBuilder.add(ModMaterials.PEANUT, "花生");
        translationBuilder.add(ModMaterials.SOY_MILK, "豆浆");
        translationBuilder.add(ModMaterials.CRUSHED_PEANUT, "花生碎");
        translationBuilder.add(Steamer.STEAMER_ITEM, "蒸笼物品");
        translationBuilder.add(Steamer.EMPTY_STEAMER_ITEM, "空蒸笼");
        translationBuilder.add(ModBlocks.STONE_MILL, "石磨");
        translationBuilder.add(ModBlocks.IRON_POT, "铁锅");
        translationBuilder.add(Steamer.STEAMER_BLOCK, "蒸笼");
        translationBuilder.add(ModBlocks.XIUSHUIREN, "修水人超绝豆腐制作机");
        translationBuilder.add("container.tradition-xiushui.xiushui_ren", "修水人超绝豆腐制作机");
        translationBuilder.add("itemgroup.tdxs_group", "修水传统");
    }
}
