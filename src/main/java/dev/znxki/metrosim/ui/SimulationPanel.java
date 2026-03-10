package dev.znxki.metrosim.ui;

import dev.znxki.metrosim.core.MapObject;
import dev.znxki.metrosim.model.Station;
import dev.znxki.metrosim.util.ColorPalette;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Line2D;
import java.util.ArrayList;
import java.util.List;

public class SimulationPanel extends JPanel {
    private final List<MapObject<?>> objects = new ArrayList<>();
    private final List<Station> stations = new ArrayList<>();
    private final List<TrackLine> trackLines = new ArrayList<>();
    private long tickCount = 0;

    public record TrackLine(List<Point> waypoints, Color color, String name) {
    }

    public SimulationPanel() {
        setBackground(ColorPalette.BACKGROUND);
        setPreferredSize(new Dimension(700, 520));
        setDoubleBuffered(true);
    }

    public void addTrackLine(List<Point> waypoints, Color color, String name) {
        trackLines.add(new TrackLine(waypoints, color, name));
    }

    public void addObject(MapObject<?> obj) {
        objects.add(obj);
    }

    public void addStation(Station s) {
        stations.add(s);
    }

    public void tick() {
        tickCount++;
        for (MapObject<?> obj : objects) {
            obj.update();
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        drawBackground(g2);
        drawGrid(g2);
        drawTracks(g2);
        drawStations(g2);
        drawObjects(g2);
        drawHUD(g2);

        g2.dispose();
    }

    private void drawBackground(Graphics2D g2) {
        g2.setColor(ColorPalette.BACKGROUND);
        g2.fillRect(0, 0, getWidth(), getHeight());
    }

    private void drawGrid(Graphics2D g2) {
        g2.setColor(ColorPalette.GRID_LINE);
        g2.setStroke(new BasicStroke(0.5f));
        int spacing = 40;
        for (int x = 0; x < getWidth(); x += spacing)
            g2.drawLine(x, 0, x, getHeight());
        for (int y = 0; y < getHeight(); y += spacing)
            g2.drawLine(0, y, getWidth(), y);
    }

    private void drawTracks(Graphics2D g2) {
        for (TrackLine tl : trackLines) {
            List<Point> wp = tl.waypoints();
            if (wp.size() < 2) continue;

            // shadow / outer rail
            g2.setColor(tl.color().darker().darker());
            g2.setStroke(new BasicStroke(6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            drawPolyline(g2, wp);

            // inner rail
            g2.setColor(tl.color().darker());
            g2.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            drawPolyline(g2, wp);

            // centre highlight
            g2.setColor(new Color(tl.color().getRed(),
                    tl.color().getGreen(),
                    tl.color().getBlue(), 100));
            g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            drawPolyline(g2, wp);

            // line name label at the midpoint
            if (!tl.name().isEmpty()) {
                Point mid = wp.get(wp.size() / 2);
                g2.setFont(new Font("SansSerif", Font.BOLD, 10));
                g2.setColor(tl.color().brighter());
                g2.drawString(tl.name(), mid.x + 4, mid.y - 6);
            }
        }
    }

    private void drawPolyline(Graphics2D g2, List<Point> pts) {
        for (int i = 0; i < pts.size() - 1; i++) {
            Point a = pts.get(i), b = pts.get(i + 1);
            g2.draw(new Line2D.Float(a.x, a.y, b.x, b.y));
        }
    }

    private void drawStations(Graphics2D g2) {
        for (Station s : stations) {
            s.draw(g2);
        }
    }

    private void drawObjects(Graphics2D g2) {
        for (MapObject<?> obj : objects) {
            obj.draw(g2);
        }
    }

    private void drawHUD(Graphics2D g2) {
        int barH = 28;
        int barY = getHeight() - barH;

        // bar background
        g2.setColor(new Color(10, 14, 25, 200));
        g2.fillRect(0, barY, getWidth(), barH);
        g2.setColor(new Color(60, 80, 110));
        g2.setStroke(new BasicStroke(1f));
        g2.drawLine(0, barY, getWidth(), barY);

        // tick counter
        g2.setFont(new Font("Monospaced", Font.BOLD, 12));
        g2.setColor(ColorPalette.STATUS_TEXT);
        g2.drawString(String.format("TICK  %04d", tickCount), 8, barY + 18);

        // line legend
        int legendX = 130;
        for (TrackLine tl : trackLines) {
            g2.setColor(tl.color());
            g2.fillRect(legendX, barY + 8, 16, 8);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
            g2.setColor(ColorPalette.STATUS_TEXT);
            g2.drawString(tl.name(), legendX + 20, barY + 17);
            legendX += g2.getFontMetrics().stringWidth(tl.name()) + 34;
        }
    }
}
