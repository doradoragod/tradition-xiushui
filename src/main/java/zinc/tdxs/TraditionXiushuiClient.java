package zinc.tdxs;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.RenderLayer;
import zinc.tdxs.block.ModBlocks;
import zinc.tdxs.screen.XiushuiRenScreen;
import zinc.tdxs.screen.XiushuiRenScreenHandler;

public class TraditionXiushuiClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HandledScreens.register(TraditionXiushui.XIUSHUIREN_SCREEN_HANDLER, XiushuiRenScreen::new);
        BlockRenderLayerMap.INSTANCE.putBlocks(
                RenderLayer.getCutout(),
                ModBlocks.TARO_CROP,
                ModBlocks.SWEET_POTATO_CROP,
                ModBlocks.PEANUT_CROP,
                ModBlocks.SOYBEAN_CROP,
                ModBlocks.STONE_MILL
        );
        BlockRenderLayerMap.INSTANCE.putBlocks(
                RenderLayer.getTranslucent(),
                ModBlocks.CHRYSANTHEMUM_TEA_CUP,
                ModBlocks.SALTY_CHRYSANTHEMUM_TEA_CUP
        );
    }
}
