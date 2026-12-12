package zinc.tdxs;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import zinc.tdxs.datagen.ModEnUsLangProvider;
import zinc.tdxs.datagen.ModRecipesProvider;
import zinc.tdxs.datagen.ModZhCnLangProvider;

public class TraditionXiushuiDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(ModEnUsLangProvider::new);
		pack.addProvider(ModZhCnLangProvider::new);
		pack.addProvider(ModRecipesProvider::new);
	}
}
