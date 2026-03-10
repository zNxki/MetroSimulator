package dev.znxki.metrosim.util;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public final class PathBuilder {
    private static final int STEP = 20;

    public PathBuilder() {
        throw new IllegalStateException("Util classes must not be initialize.");
    }

    public static List<Point> redLine(int offsetX, int offsetY) {
        List<Point> pts = new ArrayList<>();
        // West → East along the top
        interpolate(pts, 60, 80, 540, 80);
        // East terminus loop
        interpolate(pts, 540, 80, 560, 110);
        interpolate(pts, 560, 110, 540, 140);
        // East → West along a lower track
        interpolate(pts, 540, 140, 60, 140);
        // West terminus loop
        interpolate(pts, 60, 140, 40, 110);
        interpolate(pts, 40, 110, 60, 80);
        return shift(pts, offsetX, offsetY);
    }

    public static List<Point> blueLine(int offsetX, int offsetY) {
        List<Point> pts = new ArrayList<>();
        interpolate(pts, 200, 50, 200, 350);
        interpolate(pts, 200, 350, 220, 380);
        interpolate(pts, 220, 380, 260, 390);
        interpolate(pts, 260, 390, 260, 50);
        interpolate(pts, 260, 50, 200, 50);
        return shift(pts, offsetX, offsetY);
    }

    public static List<Point> greenLine(int offsetX, int offsetY) {
        List<Point> pts = new ArrayList<>();
        interpolate(pts, 80, 400, 480, 100);
        interpolate(pts, 480, 100, 500, 120);
        interpolate(pts, 500, 120, 100, 420);
        interpolate(pts, 100, 420, 80, 400);
        return shift(pts, offsetX, offsetY);
    }

    public static List<Point> yellowLine(int offsetX, int offsetY) {
        List<Point> pts = new ArrayList<>();
        interpolate(pts, 150, 180, 450, 180);
        interpolate(pts, 450, 180, 450, 360);
        interpolate(pts, 450, 360, 150, 360);
        interpolate(pts, 150, 360, 150, 180);
        return shift(pts, offsetX, offsetY);
    }

    public static List<Point> purpleLine(int offsetX, int offsetY) {
        List<Point> pts = new ArrayList<>();
        interpolate(pts, 100, 250, 200, 150);
        interpolate(pts, 200, 150, 380, 150);
        interpolate(pts, 380, 150, 500, 280);
        interpolate(pts, 500, 280, 380, 400);
        interpolate(pts, 380, 400, 200, 400);
        interpolate(pts, 200, 400, 100, 250);
        return shift(pts, offsetX, offsetY);
    }

    public static void interpolate(List<Point> out,
                                   int x1, int y1,
                                   int x2, int y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double dist = Math.sqrt(dx * dx + dy * dy);
        int steps = Math.max(1, (int) (dist / STEP));

        for (int i = 0; i <= steps; i++) {
            double t = (double) i / steps;
            out.add(new Point((int) Math.round(x1 + t * dx),
                    (int) Math.round(y1 + t * dy)));
        }
    }

    private static List<Point> shift(List<Point> src, int dx, int dy) {
        if (dx == 0 && dy == 0) return src;
        List<Point> out = new ArrayList<>(src.size());
        for (Point p : src) out.add(new Point(p.x + dx, p.y + dy));
        return out;
    }
}
