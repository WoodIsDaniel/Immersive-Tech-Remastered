package woodisdaniel.immersivetechremastered.gui.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import woodisdaniel.immersivetechremastered.ImmersiveTechRemastered;
import woodisdaniel.immersivetechremastered.gui.menu.AdvancedCokeOvenMenu;

import static blusunrize.immersiveengineering.api.IEApi.ieLoc;

public class AdvancedCokeOvenScreen extends AbstractContainerScreen<AdvancedCokeOvenMenu> {
    private static final ResourceLocation GUI_TEXTURE =
            ResourceLocation.fromNamespaceAndPath("immersiveengineering", "textures/gui/coke_oven.png");
    private static final ResourceLocation TANK_TEXTURE =
            ResourceLocation.fromNamespaceAndPath("immersiveengineering", "textures/gui/sprites/coke_oven/tank_overlay.png");
    private static final ResourceLocation FLAME_TEXTURE =
            ResourceLocation.fromNamespaceAndPath("immersiveengineering", "textures/gui/sprites/coke_oven/flame.png");

    public AdvancedCokeOvenScreen(AdvancedCokeOvenMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float pPartialTick, int pMouseX, int pMouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, GUI_TEXTURE);

        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        guiGraphics.blit(GUI_TEXTURE, x, y, 0, 0, imageWidth, imageHeight);

        renderProgressFlame(guiGraphics, x, y);
    }

    private void renderProgressFlame(GuiGraphics guiGraphics, int x, int y) {
        if(menu.isCrafting()) {
            int progressheight = menu.getScaledFlameProgress();

            guiGraphics.blit(
                    FLAME_TEXTURE,
                    x + 59,
                    y + 37 + (12 - progressheight),
                    0,
                    12 - progressheight,
                    9,
                    progressheight,
                    9,
                    12
            );

            /*
            guiGraphics.blit(FLAME_TEXTURE,
                    x + 9,
                    y + 12,
                    0,
                    0,
                    9,
                    progressheight,
                    9,
                    12
            );
            */
        }
    }

    @Override
    public void render(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        super.render(pGuiGraphics, pMouseX, pMouseY, pPartialTick);
        this.renderTooltip(pGuiGraphics, pMouseX, pMouseY);
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
    }
}