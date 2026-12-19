package dev.bamboo.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class BambooScreen extends Screen {
    private static final int PURPLE = 0xFF8B45F7;
    private static final int PANEL = 0xF5100D1B;
    private static final int CARD = 0xFF171321;
    private static final int MUTED = 0xFFAAA2BC;
    private static final int WHITE = 0xFFF5F1FF;

    private final Map<String, List<BambooModule>> modules = new LinkedHashMap<>();
    private String category = "Combat";
    private String search = "";
    private int scroll;

    public BambooScreen() {
        super(Text.literal("Bamboo Client"));
        add("Combat", "Aim Assist", "Auto Totem", "Criticals", "KillAura", "Reach", "Velocity", "NoSlow", "Auto Clicker", "TriggerBot", "Sprint");
        add("Movement", "Sprint", "Safe Walk", "Step", "Elytra Helper");
        add("Visuals", "Fullbright", "Zoom", "Player Highlight", "Item ESP");
        add("DonutSMP", "Shop Helper", "Price Notes", "Waypoint Manager");
        add("Misc", "Auto Tool", "Fast Place", "Inventory Sort");
        add("Network", "Ping Display", "Server Info");
        add("Bots", "Practice Dummy");
        add("Social", "Friends List", "Chat Timestamps");
        add("Settings", "Notifications", "Performance Mode");
    }

    private void add(String category, String... names) {
        List<BambooModule> list = modules.computeIfAbsent(category, k -> new ArrayList<>());
        for (String name : names) list.add(new BambooModule(name, "Toggle " + name + " module."));
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        int w = width, h = height;
        ctx.fill(0, 0, w, h, 0xD9000000);
        int left = Math.max(16, (w - 1040) / 2);
        int top = Math.max(16, (h - 650) / 2);
        int panelW = Math.min(1040, w - 32);
        int panelH = Math.min(650, h - 32);

        ctx.fill(left, top, left + panelW, top + panelH, PANEL);
        ctx.fill(left, top, left + 1, top + panelH, 0xFF39234F);
        ctx.fill(left + 1, top, left + 220, top + panelH, 0xFF0D0A15);
        ctx.fill(left + 220, top, left + panelW, top + 1, 0xFF30243F);

        drawText(ctx, "BAMBOO", left + 24, top + 27, WHITE, 2);
        drawText(ctx, "CLIENT", left + 24, top + 49, PURPLE, 1);
        drawText(ctx, "MODULES", left + 25, top + 112, MUTED, 0);

        String[] cats = modules.keySet().toArray(String[]::new);
        int navY = top + 140;
        for (String c : cats) {
            boolean selected = c.equals(category);
            int y = navY;
            if (selected) {
                ctx.fill(left + 14, y - 7, left + 205, y + 27, 0xFF28183D);
                ctx.fill(left + 14, y - 7, left + 17, y + 27, PURPLE);
            }
            drawText(ctx, c, left + 30, y, selected ? PURPLE : WHITE, 0);
            navY += 39;
        }

        int contentX = left + 245;
        drawText(ctx, "Search modules: " + (search.isEmpty() ? " (press / to type)" : search), contentX, top + 30, MUTED, 0);
        drawText(ctx, category, contentX, top + 82, WHITE, 1);
        drawText(ctx, "Right Shift to close  •  Bamboo Client 1.0.0", contentX, top + panelH - 28, MUTED, 0);

        List<BambooModule> list = modules.getOrDefault(category, List.of());
        int cardW = (panelW - 285) / 2;
        int cardH = 68;
        int gap = 12;
        int startY = top + 125 - scroll;
        int shown = 0;
        for (BambooModule module : list) {
            if (!search.isEmpty() && !module.name().toLowerCase().contains(search.toLowerCase())) continue;
            int col = shown % 2;
            int row = shown / 2;
            int x = contentX + col * (cardW + gap);
            int y = startY + row * (cardH + gap);
            if (y + cardH > top + 20 && y < top + panelH - 45) {
                ctx.fill(x, y, x + cardW, y + cardH, CARD);
                ctx.fill(x, y, x + cardW, y + 1, module.enabled() ? PURPLE : 0xFF30283A);
                drawText(ctx, module.name(), x + 16, y + 17, WHITE, 0);
                drawText(ctx, module.description(), x + 16, y + 39, MUTED, 0);
                int sx = x + cardW - 48;
                int sy = y + 24;
                ctx.fill(sx, sy, sx + 31, sy + 17, module.enabled() ? PURPLE : 0xFF393442);
                ctx.fill(sx + (module.enabled() ? 16 : 2), sy + 2, sx + (module.enabled() ? 29 : 15), sy + 15, WHITE);
            }
            shown++;
        }
        super.render(ctx, mouseX, mouseY, delta);
    }

    private void drawText(DrawContext ctx, String value, int x, int y, int color, int scale) {
        if (scale == 2) {
            ctx.drawText(textRenderer, value, x, y, color, true);
            ctx.drawText(textRenderer, value, x + 1, y, color, true);
        } else {
            ctx.drawText(textRenderer, value, x, y, color, true);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int left = Math.max(16, (width - 1040) / 2);
        int top = Math.max(16, (height - 650) / 2);
        int navY = top + 140;
        for (String c : modules.keySet()) {
            if (mouseX >= left + 14 && mouseX <= left + 205 && mouseY >= navY - 7 && mouseY <= navY + 27) {
                category = c;
                scroll = 0;
                return true;
            }
            navY += 39;
        }
        int panelW = Math.min(1040, width - 32);
        int contentX = left + 245;
        int cardW = (panelW - 285) / 2;
        int cardH = 68, gap = 12, startY = top + 125 - scroll;
        List<BambooModule> list = modules.getOrDefault(category, List.of());
        int shown = 0;
        for (BambooModule module : list) {
            if (!search.isEmpty() && !module.name().toLowerCase().contains(search.toLowerCase())) continue;
            int col = shown % 2, row = shown / 2;
            int x = contentX + col * (cardW + gap), y = startY + row * (cardH + gap);
            if (mouseX >= x && mouseX <= x + cardW && mouseY >= y && mouseY <= y + cardH) {
                module.toggle();
                return true;
            }
            shown++;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        scroll = Math.max(0, Math.min(500, scroll - (int)(verticalAmount * 30)));
        return true;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 256) { close(); return true; }
        if (keyCode == 47) { search = search.isEmpty() ? " " : ""; return true; }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() { return false; }
}
