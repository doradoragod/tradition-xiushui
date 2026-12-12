package zinc.tdxs.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import zinc.tdxs.TraditionXiushui;

public class XiushuiRenScreen extends HandledScreen<XiushuiRenScreenHandler> {
    private static final int TEXTURE_WIDTH = 176;
    private static final int TEXTURE_HEIGHT = 166;
    private static final Identifier TEXTURE = new Identifier(TraditionXiushui.MOD_ID, "textures/gui/xiushui_ren.png");
    private static final Identifier ARROW_TEXTURE = new Identifier(TraditionXiushui.MOD_ID, "textures/gui/xiushui_ren_arrow.png");
    private static final Identifier FLAME_TEXTURE = new Identifier(TraditionXiushui.MOD_ID, "textures/gui/xiushui_ren_flame.png");

    public XiushuiRenScreen(XiushuiRenScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int x = (width - backgroundWidth) / 2;
        int y = (height - backgroundHeight) / 2;
        context.drawTexture(
                TEXTURE,
                x,
                y,
                0,
                0,
                backgroundWidth,
                backgroundHeight,
                TEXTURE_WIDTH,
                TEXTURE_HEIGHT
        );

        // Draw progress arrow
        int progress = handler.getProgress();
        int arrowWidth = (int) (22.0f * progress / 400.0f);
        if (arrowWidth > 0) {
            context.drawTexture(ARROW_TEXTURE, x + 96, y + 19, 0, 0, arrowWidth, 16, 22, 16);
        }

        // Draw fuel flame
        int fuelTime = handler.getFuelBurnTime();
        int fuelTotal = handler.getFuelTotalTime();
        if (fuelTotal > 0) {
            int flameHeight = (int) (14.0f * fuelTime / fuelTotal);
            context.drawTexture(FLAME_TEXTURE, x + 52, y + 36 + (14 - flameHeight), 0, 14 - flameHeight, 14, flameHeight, 14, 14);
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);
        super.render(context, mouseX, mouseY, delta);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }

    @Override
    protected void init() {
        super.init();
        titleX = (backgroundWidth - textRenderer.getWidth(title)) / 2;
    }
}
