package de.bynks;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public class Theme {
    static final String[] NAMES = {"Weihnachten", "Sterne", "Winter", "Kirschblüten", "Ohne"};
    private static final int[] BG = {0xE04A0F17, 0xE00D1438, 0xE012395C, 0xE02D1B47, 0xE01C1C1C};
    private static final String[] SYMBOL = {"❄", "★", "❄", "✿", ""};
    private static final int[] COLOR = {0xFFFFFFFF, 0xFFFFE27A, 0xFFBFE6FF, 0xFFFFB3D1, 0};

    static void draw(DrawContext c, TextRenderer t, int x, int y, int w, int h) {
        int i = Math.floorMod(Bynks.theme, NAMES.length);
        c.fill(x, y, x + w, y + h, BG[i]);
        if (SYMBOL[i].isEmpty()) return;
        long time = System.currentTimeMillis() / 60;
        for (int n = 0; n < 14; n++) {
            int px = x + 4 + (n * 53) % (w - 12);
            int py = y + 2 + (int) ((time + n * 37L) % (h - 12));
            c.drawText(t, SYMBOL[i], px, py, COLOR[i], false);
        }
    }
}
