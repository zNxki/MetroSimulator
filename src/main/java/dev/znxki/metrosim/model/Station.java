package dev.znxki.metrosim.model;

import dev.znxki.metrosim.util.ColorPalette;

import java.awt.*;

public final class Station {
    private final String name;
    private final Point position;
    private final int radius;

    public Station(String name, Point position, int radius) {
        this.name = name;
        this.position = position;
        this.radius = radius;
    }

    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // outer ring
        g2.setColor(ColorPalette.STATION_BORDER);
        g2.fillOval(position.x - radius, position.y - radius,
                radius * 2, radius * 2);

        // inner fill
        g2.setColor(ColorPalette.STATION_FILL);
        int inner = radius - 3;
        g2.fillOval(position.x - inner, position.y - inner,
                inner * 2, inner * 2);

        // label
        g2.setFont(new Font("SansSerif", Font.BOLD, 9));
        FontMetrics fm = g2.getFontMetrics();
        int tw = fm.stringWidth(name);
        g2.setColor(ColorPalette.STATION_LABEL);
        g2.drawString(name, position.x - tw / 2, position.y + radius + 11);

        g2.dispose();
    }

    public String getName() {
        return name;
    }

    public Point getPosition() {
        return position;
    }
}
