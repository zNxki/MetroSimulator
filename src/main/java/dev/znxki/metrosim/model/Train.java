package dev.znxki.metrosim.model;

import dev.znxki.metrosim.core.CollisionEvent;
import dev.znxki.metrosim.core.MapObject;

import java.awt.*;
import java.util.List;

public class Train<T> extends MapObject<T> {
    private static final int COLLISION_RADIUS = 20;

    private static final int TRAIN_WIDTH = 26;
    private static final int TRAIN_HEIGHT = 16;

    private final List<T> path;
    private int pathIndex = 0;

    private List<Train<T>> peers = List.of();

    private boolean stopped = false;
    private int waitTicks = 0;
    private final Color color;
    private final String lineName;

    public Train(String id, String lineName, List<T> path, Color color) {
        super(id, path.getFirst());

        if (path.isEmpty()) throw new IllegalArgumentException("Train path must not be empty.");

        this.path = path;
        this.lineName = lineName;
        this.color = color;
    }

    @Override
    public void update() {
        if (waitTicks > 0) {
            waitTicks--;
            stopped = (waitTicks > 0);
            return;
        }

        int nextIndex = (pathIndex + 1) % path.size();
        T next = path.get(nextIndex);

        for (Train<T> peer : peers) {
            if (peer == this) continue;
            if (isNear(next, peer.position)) {
                stopped = false;
                waitTicks = 2;
                CollisionEvent<T> ev = new CollisionEvent<>(this, peer, next);
                System.out.println("[COLLISION] " + ev);
                return;
            }
        }

        stopped = false;
        position = next;
        pathIndex = nextIndex;
    }

    @Override
    public void draw(Graphics g) {
        if (!(position instanceof Point p)) return;

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int x = p.x - TRAIN_WIDTH / 2;
        int y = p.y - TRAIN_HEIGHT / 2;

        g2.setColor(stopped ? color.darker() : color);
        g2.fillRoundRect(x, y, TRAIN_WIDTH, TRAIN_HEIGHT, 6, 6);

        g2.setColor(stopped ? Color.YELLOW : Color.WHITE);
        g2.setStroke(new BasicStroke(stopped ? 2f : 1f));
        g2.drawRoundRect(x, y, TRAIN_WIDTH, TRAIN_HEIGHT, 6, 6);

        g2.setColor(Color.DARK_GRAY);
        g2.fillOval(x + 3, y + TRAIN_HEIGHT - 4, 6, 6);
        g2.fillOval(x + TRAIN_WIDTH - 9, y + TRAIN_HEIGHT - 4, 6, 6);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 8));
        g2.drawString(lineName, p.x - g2.getFontMetrics().stringWidth(lineName) / 2,
                p.y + 3);

        g2.dispose();
    }

    private boolean isNear(T a, T b) {
        if (a instanceof Point pa && b instanceof Point pb) {
            return pa.distance(pb) < COLLISION_RADIUS;
        }
        return a.equals(b);
    }

    public void setPeers(List<Train<T>> peers) {
        this.peers = peers == null ? List.of() : peers;
    }

    public boolean isStopped() {
        return stopped;
    }

    public String getLineName() {
        return lineName;
    }

    public List<T> getPath() {
        return path;
    }
}
