package dev.znxki.metrosim.util;

import java.awt.*;

public final class ColorPalette {
    public ColorPalette() {
        throw new IllegalStateException("Util classes must not be initialize.");
    }

    public static final Color BACKGROUND = new Color(18, 22, 36);
    public static final Color GRID_LINE = new Color(40, 50, 70);
    public static final Color TRACK_COLOR = new Color(80, 100, 130);
    public static final Color STATION_FILL = new Color(55, 65, 90);
    public static final Color STATION_BORDER = new Color(130, 160, 200);
    public static final Color STATION_LABEL = new Color(200, 220, 255);

    public static final Color LINE_RED = new Color(220, 50, 50);
    public static final Color LINE_BLUE = new Color(50, 120, 220);
    public static final Color LINE_GREEN = new Color(50, 180, 80);
    public static final Color LINE_YELLOW = new Color(220, 200, 40);
    public static final Color LINE_PURPLE = new Color(150, 60, 200);

    public static final Color PANEL_BG = new Color(12, 16, 28);
    public static final Color STATUS_TEXT = new Color(180, 200, 230);
    public static final Color HIGHLIGHT = new Color(255, 220, 80);
    public static final Color STOPPED_TINT = new Color(255, 200, 0);
}
