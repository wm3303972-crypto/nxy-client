package de.nxy.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class NxyHomeScreen extends Screen {
    public NxyHomeScreen() { super(Text.literal("NXY Client")); }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        int x = width / 2 - 190, y = height / 2 - 90;
        ctx.fill(x, y, x + 380, y + 180, 0xEE171A22);
        ctx.drawCenteredTextWithShadow(textRenderer, "NXY CLIENT", width / 2, y + 24, 0xFF9B78E8);
        ctx.drawCenteredTextWithShadow(textRenderer, "Right Shift: Hauptmenü", width / 2, y + 68, 0xFFE5E5EE);
        ctx.drawCenteredTextWithShadow(textRenderer, "P: Module", width / 2, y + 91, 0xFFE5E5EE);
        ctx.drawCenteredTextWithShadow(textRenderer, "Survival QoL", width / 2, y + 132, 0xFFAAAEBB);
        super.render(ctx, mouseX, mouseY, delta);
    }
    @Override public boolean shouldPause() { return false; }
}
