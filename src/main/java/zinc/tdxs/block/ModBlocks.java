package zinc.tdxs.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import zinc.tdxs.TraditionXiushui;
import zinc.tdxs.block.BBlock.IronPotBlock;
import zinc.tdxs.block.BBlock.PeanutCropBlock;
import zinc.tdxs.block.BBlock.SoybeanCropBlock;
import zinc.tdxs.block.BBlock.XiushuiRenBlock;
import zinc.tdxs.block.BBlock.StoneMillBlock;
import zinc.tdxs.block.BBlock.SweetPotatoCropBlock;
import zinc.tdxs.block.BBlock.TaroCropBlock;
import zinc.tdxs.block.BBlock.TeaCupBlock;
import zinc.tdxs.item.TeaCupBlockItem;

public class ModBlocks {
    public static final Block TARO_CROP = registerBlock("taro_crop",
            new TaroCropBlock(AbstractBlock.Settings.copy(Blocks.POTATOES).noCollision().ticksRandomly().breakInstantly()));
    public static final Block SWEET_POTATO_CROP = registerBlock("sweet_potato_crop",
            new SweetPotatoCropBlock(AbstractBlock.Settings.copy(Blocks.POTATOES).noCollision().ticksRandomly().breakInstantly()));
    public static final Block PEANUT_CROP = registerBlock("peanut_crop",
            new PeanutCropBlock(AbstractBlock.Settings.copy(Blocks.POTATOES).noCollision().ticksRandomly().breakInstantly()));
    public static final Block SOYBEAN_CROP = registerBlock("soybean_crop",
            new SoybeanCropBlock(AbstractBlock.Settings.copy(Blocks.WHEAT).noCollision().ticksRandomly().breakInstantly()));
    public static final Block STONE_MILL = registerBlock("stone_mill",
            new StoneMillBlock(AbstractBlock.Settings.copy(Blocks.STONE).strength(2.0F).nonOpaque()));
    public static final Item STONE_MILL_ITEM = registerItem("stone_mill", new BlockItem(STONE_MILL, new Item.Settings()));
    public static final Block IRON_POT = registerBlock("iron_pot",
            new IronPotBlock(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).strength(2.0F)));
    public static final Item IRON_POT_ITEM = registerItem("iron_pot", new BlockItem(IRON_POT, new Item.Settings()));
    public static final Block XIUSHUIREN = registerBlock("xiushui_ren",
            new XiushuiRenBlock(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).strength(3.0F)));
    public static final Item XIUSHUIREN_ITEM = registerItem("xiushui_ren", new BlockItem(XIUSHUIREN, new Item.Settings()));
    public static final Block CHRYSANTHEMUM_TEA_CUP = registerBlock("chrysanthemum_tea_cup",
            new TeaCupBlock(AbstractBlock.Settings.copy(Blocks.GLASS).strength(0.3F).nonOpaque()));
    public static final Block SALTY_CHRYSANTHEMUM_TEA_CUP = registerBlock("salty_chrysanthemum_tea_cup",
            new TeaCupBlock(AbstractBlock.Settings.copy(Blocks.GLASS).strength(0.3F).nonOpaque()));
    public static final Item CHRYSANTHEMUM_TEA_ITEM = registerItem("chrysanthemum_tea",
            new TeaCupBlockItem(CHRYSANTHEMUM_TEA_CUP, new Item.Settings().maxCount(16)));
    public static final Item SALTY_CHRYSANTHEMUM_TEA_ITEM = registerItem("salty_chrysanthemum_tea",
            new TeaCupBlockItem(SALTY_CHRYSANTHEMUM_TEA_CUP, new Item.Settings().maxCount(16)));

    private static Block registerBlock(String id, Block block) {
        return Registry.register(Registries.BLOCK, new Identifier(TraditionXiushui.MOD_ID, id), block);
    }

    private static Item registerItem(String id, Item item) {
        return Registry.register(Registries.ITEM, RegistryKey.of(Registries.ITEM.getKey(), new Identifier(TraditionXiushui.MOD_ID, id)), item);
    }

    public static void registerModBlocks() {
    }
}

