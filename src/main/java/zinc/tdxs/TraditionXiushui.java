package zinc.tdxs;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import zinc.tdxs.block.BBlock.Steamer;
import zinc.tdxs.block.ModBlocks;
import zinc.tdxs.block.entity.XiushuiRenBlockEntity;
import zinc.tdxs.block.entity.StoneMillBlockEntity;
import zinc.tdxs.item.ItemsGroupTDXS;
import zinc.tdxs.item.ModCrops;
import zinc.tdxs.item.ModFoods;
import zinc.tdxs.item.ModMaterials;
import zinc.tdxs.screen.XiushuiRenScreenHandler;
import zinc.tdxs.recipe.ModRecipeSerializers;

public class TraditionXiushui implements ModInitializer {
    public static final String MOD_ID = "tradition-xiushui";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final BlockEntityType<XiushuiRenBlockEntity> XIUSHUIREN_BLOCK_ENTITY =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(MOD_ID, "xiushui_ren"),
                    BlockEntityType.Builder.create(XiushuiRenBlockEntity::new, ModBlocks.XIUSHUIREN).build(null));
    public static final BlockEntityType<StoneMillBlockEntity> STONE_MILL_BLOCK_ENTITY =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(MOD_ID, "stone_mill"),
                    BlockEntityType.Builder.create(StoneMillBlockEntity::new, ModBlocks.STONE_MILL).build(null));
    public static final ScreenHandlerType<XiushuiRenScreenHandler> XIUSHUIREN_SCREEN_HANDLER =
            Registry.register(Registries.SCREEN_HANDLER, new Identifier(MOD_ID, "xiushui_ren"),
                    new ScreenHandlerType<>((syncId, inv) -> new XiushuiRenScreenHandler(syncId, inv), FeatureSet.of(FeatureFlags.VANILLA)));

    @Override
    public void onInitialize() {
        ModBlocks.registerModBlocks();
        ModFoods.registerItems();
        ModCrops.registerItems();
        ModMaterials.registerItems();
        ModRecipeSerializers.register();
        ItemsGroupTDXS.registerGroups();
        Steamer.registerModBlocks();
        registerWolfMilking();
        LOGGER.info("Registered tradition-xiushui content.");
    }

    private static void registerWolfMilking() {
        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            ItemStack heldStack = player.getStackInHand(hand);
            if (!(entity instanceof WolfEntity) || !heldStack.isOf(Items.BUCKET)) {
                return ActionResult.PASS;
            }

            if (!world.isClient) {
                if (!player.getAbilities().creativeMode) {
                    heldStack.decrement(1);
                }

                ItemStack milk = new ItemStack(ModMaterials.WILD_DOG_MILK);
                if (!player.getInventory().insertStack(milk)) {
                    player.dropItem(milk, false);
                }
            }

            return ActionResult.success(world.isClient);
        });
    }
}
