package dev.znxki.metrosim.core;

import java.awt.*;

public abstract class MapObject<T> {
    protected T position;
    protected final String id;

    protected MapObject(String id, T position) {
        this.id = id;
        this.position = position;
    }

    public abstract void update();

    public abstract void draw(Graphics g);

    public T getPosition() {
        return position;
    }

    public void setPosition(T position) {
        this.position = position;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[" + id + " @ " + position + "]";
    }

}
