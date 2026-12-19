package de.nxy.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class NxyModulesScreen extends Screen {
    private static final int PURPLE = 0xFF9145D8;
    private static final int PANEL = 0xE91A1720;
    private static final int CARD = 0xC923202B;
    private static final int TEXT = 0xFFE8E5EF;
    private static final int MUTED = 0xFFB4ADBE;

    private final Map<String, List<String>> categories = new LinkedHashMap<>();
    private final Map<String, Integer> scroll = new LinkedHashMap<>();

    public NxyModulesScreen() {
        super(Text.literal("NXY Modules"));
        categories.put("Combat", List.of("Hitboxes", "Offhand", "Quiver"));
        categories.put("Player", List.of("Auto Tool", "Inventory Tweaks", "Auto Eat", "Auto Fish", "Middle Click Extra"));
        categories.put("Movement", List.of("Sprint", "Toggle Sneak", "Step Assist", "Safe Walk"));
        categories.put("Render", List.of("Fullbright", "Nametags", "Item Highlight", "Light Overlay", "Time Changer", "Trajectories"));
        categories.put("World", List.of("Biome", "Coordinates HUD", "Compass", "Timer", "Waypoint HUD"));
        categories.put("Misc", List.of("FPS", "CPS", "Keystrokes", "Zoom", "Chat Timestamps"));
        categories.put("Glazed", List.of("Admin HUD", "Better Tooltips", "Auto Reconnect"));
        categories.put("Glazed ESP", List.of("Dropped Items", "Container Labels"));
        categories.put("Glazed PVP", List.of("Armor Status", "Potion Status"));
    }

    @Override
    protected void init() {
        clearChildren();
        int panelW = Math.min(width - 28, 1500);
        int panelX = (width - panelW) / 2;
        int colW = Math.max(130, (panelW - 24) / categories.size());
        int top = Math.max(28, height / 2 - 280);
        int index = 0;

        for (var entry : categories.entrySet()) {
            int x = panelX + 8 + index * colW;
            int y = top + 36;
            int w = colW - 6;
            int visible = Math.max(3, Math.min(20, (height - top - 75) / 25));
            List<String> modules = entry.getValue();
            int offset = scroll.getOrDefault(entry.getKey(), 0);

            for (int j = offset; j < Math.min(modules.size(), offset + visible); j++) {
                String module = modules.get(j);
                int rowY = y + 28 + (j - offset) * 25;
                addDrawableChild(ButtonWidget.builder(
                        Text.literal((ModuleState.isEnabled(module) ? "✓  " : "   ") + module),
                        b -> { ModuleState.toggle(module); refreshButtons(); })
                        .dimensions(x, rowY, w, 23).build());
            }
            index++;
        }
    }

    private void refreshButtons() {
        // Rebuild visible toggle labels while retaining current scroll positions.
        clearChildren();
        init();
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        int panelW = Math.min(width - 28, 1500);
        int colW = Math.max(130, (panelW - 24) / categories.size());
        int panelX = (width - panelW) / 2;
        int idx = 0;
        for (String category : categories.keySet()) {
            int x = panelX + 8 + idx * colW;
            if (mouseX >= x && mouseX <= x + colW - 6) {
                int max = Math.max(0, categories.get(category).size() - 3);
                scroll.put(category, Math.max(0, Math.min(max,
                        scroll.getOrDefault(category, 0) + (verticalAmount < 0 ? 1 : -1))));
                clearChildren();
                init();
                return true;
            }
            idx++;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        int panelW = Math.min(width - 28, 1500);
        int panelX = (width - panelW) / 2;
        int top = Math.max(28, height / 2 - 280);
        int colW = Math.max(130, (panelW - 24) / categories.size());

        ctx.fill(panelX, top, panelX + panelW, Math.min(height - 20, top + 570), PANEL);
        ctx.drawTextWithShadow(textRenderer, "NXY  /  MODULES", panelX + 12, top + 10, PURPLE);

        int i = 0;
        for (var entry : categories.entrySet()) {
            int x = panelX + 8 + i * colW;
            int w = colW - 6;
            ctx.fill(x, top + 32, x + w, top + 57, PURPLE);
            ctx.drawCenteredTextWithShadow(textRenderer, entry.getKey(), x + w / 2, top + 40, 0xFFFFFFFF);
            ctx.fill(x, top + 58, x + w, Math.min(height - 24, top + 550), CARD);
            ctx.drawTextWithShadow(textRenderer, "Klick = AN/AUS", x + 5, Math.min(height - 35, top + 535), MUTED);
            i++;
        }
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override public boolean shouldPause() { return false; }
}
