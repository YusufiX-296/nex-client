package nex.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.input.MouseButtonEvent;

import java.awt.Color;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class NexClickScreen extends Screen {
    private static final Map<String, List<String>> CATEGORIES = new LinkedHashMap<>();
    private static final Map<String, Boolean> ENABLED = new LinkedHashMap<>();
    private static final List<String> SEARCHABLE = new ArrayList<>();
    private static String activeCategory = "HUD";
    private int scroll = 0;
    private int hue = 0;
    private String search = "";

    static {
        CATEGORIES.put("COMBAT", List.of("Practice Target Dummy", "Combat HUD"));
        CATEGORIES.put("MOVEMENT", List.of("Creative-only Flight", "Speed Test", "Spider Test", "Movement HUD"));
        CATEGORIES.put("RENDER", List.of("Fullbright", "Name Tags"));
        CATEGORIES.put("PLAYER", List.of("Local Name Protect", "Fake Name Preview", "Auto Tool", "No Weather"));
        CATEGORIES.put("HUD", List.of("FPS HUD", "CPS HUD", "Coordinates HUD", "Keystrokes HUD", "Armor Status", "Direction HUD", "Ping HUD"));
        CATEGORIES.put("WORLD", List.of("Waypoints", "World Information", "Block Information"));
        CATEGORIES.values().forEach(list -> list.forEach(name -> ENABLED.put(name, false)));
        SEARCHABLE.addAll(ENABLED.keySet());
    }

    public NexClickScreen() { super(Component.literal("NEX Client")); }

    public static boolean isEnabled(String module) { return ENABLED.getOrDefault(module, false); }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        this.renderBackground(g, mouseX, mouseY, delta);
        int w = Math.min(560, this.width - 24), h = Math.min(360, this.height - 24);
        int x = (this.width - w) / 2, y = (this.height - h) / 2;
        int accent = Color.HSBtoRGB((hue++ % 360) / 360f, .82f, 1f) | 0xFF000000;
        g.fill(x, y, x + w, y + h, 0xF00D0D14);
        g.fill(x, y, x + w, y + 3, accent);
        g.fill(x, y + 3, x + 142, y + h, 0xFF151520);
        g.drawString(font, "NEX CLIENT", x + 16, y + 15, 0xFFFFFFFF, false);
        g.drawString(font, "ULTIMATE 1.0.0", x + 16, y + 31, 0xFFAA8CFF, false);
        g.drawString(font, "ENTER THE VOID", x + 16, y + h - 18, 0xFF777487, false);

        int catY = y + 62;
        for (String category : CATEGORIES.keySet()) {
            boolean selected = category.equals(activeCategory);
            if (selected) g.fill(x + 9, catY - 4, x + 132, catY + 15, 0xFF30264A);
            g.drawString(font, category, x + 18, catY, selected ? accent : 0xFFB6B3C4, false);
            catY += 25;
        }

        int contentX = x + 158;
        g.drawString(font, activeCategory, contentX, y + 17, 0xFFEAE7F5, false);
        g.fill(contentX, y + 36, x + w - 16, y + 57, 0xFF1B1B27);
        g.drawString(font, search.isEmpty() ? "Search modules... (type to filter)" : "Search: " + search,
                contentX + 9, y + 43, 0xFF89869A, false);

        List<String> modules = CATEGORIES.getOrDefault(activeCategory, List.of()).stream()
                .filter(name -> name.toLowerCase().contains(search.toLowerCase())).toList();
        int rowY = y + 72;
        for (int i = scroll; i < modules.size() && rowY < y + h - 26; i++) {
            String name = modules.get(i);
            boolean enabled = isEnabled(name);
            g.fill(contentX, rowY, x + w - 16, rowY + 27, enabled ? 0xFF29233B : 0xFF1B1B26);
            g.drawString(font, name, contentX + 10, rowY + 9, 0xFFE6E3EF, false);
            int pillColor = enabled ? 0xFF7252D8 : 0xFF454452;
            g.fill(x + w - 65, rowY + 7, x + w - 28, rowY + 20, pillColor);
            g.drawString(font, enabled ? "ON" : "OFF", x + w - 60, rowY + 10, 0xFFFFFFFF, false);
            rowY += 33;
        }
        g.drawString(font, "RIGHT SHIFT / ESC  •  CLOSE", contentX, y + h - 17, 0xFF777487, false);
        super.render(g, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        int w = Math.min(560, this.width - 24), h = Math.min(360, this.height - 24);
        int x = (this.width - w) / 2, y = (this.height - h) / 2;
        int mx = (int) event.x(), my = (int) event.y();
        if (mx >= x + 8 && mx <= x + 138 && my >= y + 55 && my <= y + 220) {
            int index = (my - (y + 58)) / 25;
            if (index >= 0 && index < CATEGORIES.size()) activeCategory = new ArrayList<>(CATEGORIES.keySet()).get(index);
            scroll = 0;
            return true;
        }
        int contentX = x + 158;
        if (mx >= contentX && mx <= x + w - 16 && my >= y + 72 && my < y + h - 24) {
            List<String> modules = CATEGORIES.getOrDefault(activeCategory, List.of()).stream()
                    .filter(name -> name.toLowerCase().contains(search.toLowerCase())).toList();
            int index = scroll + (my - (y + 72)) / 33;
            if (index >= 0 && index < modules.size()) {
                String name = modules.get(index);
                ENABLED.put(name, !isEnabled(name));
            }
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean charTyped(net.minecraft.client.input.CharacterEvent event) {
        if (event.codepoint() == 8) {
            if (!search.isEmpty()) search = search.substring(0, search.length() - 1);
            return true;
        }
        if (!Character.isISOControl(event.codepoint()) && search.length() < 24) {
            search += Character.toString(event.codepoint());
            return true;
        }
        return super.charTyped(event);
    }

    @Override
    public boolean keyPressed(net.minecraft.client.input.KeyEvent event) {
        if (event.key() == 256) { onClose(); return true; }
        if (event.key() == 8 && !search.isEmpty()) { search = search.substring(0, search.length() - 1); return true; }
        if (event.key() == 264) { scroll = Math.min(scroll + 1, 20); return true; }
        if (event.key() == 265) { scroll = Math.max(0, scroll - 1); return true; }
        return super.keyPressed(event);
    }

    @Override public boolean isPauseScreen() { return false; }
}
