package zinc.tdxs.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import zinc.tdxs.block.BBlock.Steamer;
import zinc.tdxs.block.ModBlocks;
import zinc.tdxs.item.ModCrops;
import zinc.tdxs.item.ModFoods;
import zinc.tdxs.item.ModMaterials;

public class ModEnUsLangProvider extends FabricLanguageProvider {
    public ModEnUsLangProvider(FabricDataOutput dataOutput) {
        super(dataOutput, "en_us");
    }

    @Override
    public void generateTranslations(TranslationBuilder translationBuilder) {
        translationBuilder.add(ModFoods.Raw_Shao_Zi, "Raw Shao Zi");
        translationBuilder.add(ModFoods.Shao_Zi, "Shao Zi");
        translationBuilder.add(ModFoods.CoCo, "CoCo Milk Tea");
        translationBuilder.add(ModCrops.Taro, "Taro");
        translationBuilder.add(ModCrops.Baked_Taro, "Baked Taro");
        translationBuilder.add(ModMaterials.Taro_Dough, "Taro Dough");
        translationBuilder.add(Steamer.STEAMER_BLOCK, "Steamer");
        translationBuilder.add(ModBlocks.XIUSHUIREN, "Xiushui Ultimate Tofu Maker");
        translationBuilder.add("container.tradition-xiushui.xiushui_ren", "Xiushui Ultimate Tofu Maker");
        translationBuilder.add("itemgroup.tdxs_group", "Tradition Xiushui");
    }
}
