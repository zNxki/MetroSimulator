package dev.znxki.metrosim.model;

import dev.znxki.metrosim.core.MapObject;

import java.awt.*;

public class TrafficLight<T> extends MapObject<T> {
    private static final int LAMP_RADIUS = 10;

    private static final int HOUSING_W = 24;
    private static final int HOUSING_H = 50;

    private boolean green;
    private final int periodTicks;
    private int ticksSinceChange = 0;
    private final String stationLabel;

    public TrafficLight(String id, T position,
                        boolean initialGreen, int periodTicks,
                        String stationLabel) {
        super(id, position);
        this.green = initialGreen;
        this.periodTicks = Math.max(1, periodTicks);
        this.stationLabel = stationLabel;
    }

    @Override
    public void update() {
        ticksSinceChange++;

        if (ticksSinceChange >= periodTicks) {
            green = !green;
            ticksSinceChange = 0;
        }
    }

    @Override
    public void draw(Graphics g) {
        if (!(position instanceof Point p)) return;

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int hx = p.x - HOUSING_W / 2;
        int hy = p.y - HOUSING_H / 2;

        g2.setColor(new Color(40, 40, 40));
        g2.fillRoundRect(hx, hy, HOUSING_W, HOUSING_H, 6, 6);
        g2.setColor(Color.DARK_GRAY);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(hx, hy, HOUSING_W, HOUSING_H, 6, 6);

        g2.setColor(new Color(80, 80, 80));
        g2.fillRect(p.x - 2, p.y + HOUSING_H / 2, 4, 14);

        int redCX = p.x;
        int redCY = hy + LAMP_RADIUS + 5;
        drawLamp(g2, redCX, redCY, Color.RED, !green);   // lit when NOT green

        int greenCX = p.x;
        int greenCY = hy + HOUSING_H - LAMP_RADIUS - 5;
        drawLamp(g2, greenCX, greenCY, Color.GREEN, green);

        if (stationLabel != null) {
            g2.setFont(new Font("SansSerif", Font.BOLD, 9));
            g2.setColor(Color.LIGHT_GRAY);
            g2.drawString(stationLabel,
                    p.x + HOUSING_W / 2 + 3,
                    p.y + 4);
        }

        g2.setFont(new Font("Monospaced", Font.PLAIN, 7));
        g2.setColor(new Color(200, 200, 200, 160));
        g2.drawString(ticksSinceChange + "/" + periodTicks, hx, hy - 2);

        g2.dispose();
    }

    private void drawLamp(Graphics2D g2, int cx, int cy, Color col, boolean lit) {
        Color fill = lit ? col : col.darker().darker();
        if (lit) {
            g2.setColor(new Color(fill.getRed(), fill.getGreen(), fill.getBlue(), 60));
            g2.fillOval(cx - LAMP_RADIUS - 4, cy - LAMP_RADIUS - 4,
                    (LAMP_RADIUS + 4) * 2, (LAMP_RADIUS + 4) * 2);
        }
        g2.setColor(fill);
        g2.fillOval(cx - LAMP_RADIUS, cy - LAMP_RADIUS,
                LAMP_RADIUS * 2, LAMP_RADIUS * 2);
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(1f));
        g2.drawOval(cx - LAMP_RADIUS, cy - LAMP_RADIUS,
                LAMP_RADIUS * 2, LAMP_RADIUS * 2);
    }

    public void setState(boolean green) {
        this.green            = green;
        this.ticksSinceChange = 0;
    }
}
