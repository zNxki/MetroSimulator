package dev.znxki.metrosim.core;

public final class CollisionEvent<T> {
    private final MapObject<T> first;
    private final MapObject<T> second;
    private final T collisionPoint;

    public CollisionEvent(MapObject<T> first, MapObject<T> second, T collisionPoint) {
        this.first = first;
        this.second = second;
        this.collisionPoint = collisionPoint;
    }

    public MapObject<T> getFirst() {
        return first;
    }

    public MapObject<T> getSecond() {
        return second;
    }

    public T getCollisionPoint() {
        return collisionPoint;
    }

    @Override
    public String toString() {
        return "CollisionEvent{" + first.getId() + " <-> " + second.getId()
                + " at " + collisionPoint + "}";
    }
}
