package zinc.tdxs.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LootPoolEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import zinc.tdxs.item.ModCrops;

public class ModLootTablesProvider extends FabricBlockLootTableProvider {
    public ModLootTablesProvider(FabricDataOutput dataOutput){
        super(dataOutput);
    }

    @Override
    public void generate() {
        addDrop(Blocks.GRASS,TaroDrops(Blocks.GRASS));
    }


    public LootTable.Builder TaroDrops(Block dropWithShears) {
        return dropsWithShears(
                dropWithShears,
                (LootPoolEntry.Builder<?>)this.applyExplosionDecay(
                        dropWithShears,
                        ItemEntry.builder(ModCrops.Taro)
                                .conditionally(RandomChanceLootCondition.builder(0.125F))
                                .apply(ApplyBonusLootFunction.uniformBonusCount(Enchantments.FORTUNE, 2))
                )
        );
    }
}
