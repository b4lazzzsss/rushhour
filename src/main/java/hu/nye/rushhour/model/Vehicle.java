package hu.nye.rushhour.model;

import java.util.List;
import java.util.Objects;

public final class Vehicle {
    public static final int LENGTH = 2;

    private final  char id;
    private final Position position;
    private final boolean horizontal;

    public Vehicle(final char id, final Position position, final boolean horizontal) {
        this.id = id;
        this.position = Objects.requireNonNull(position, "position must not be null");
        this.horizontal = horizontal;
    }
    public char getId() {
        return id;
    }
    public Position getPosition() {
        return position;
    }
    public boolean isHorizontal() {
        return horizontal;
    }
    /**
     * kocsi ket cellaja
    */
    public List<Position> getCells() {
        return null;
    }

    /**
     * masik kocsi, steps "cellaval" arrebb
     */
    public Vehicle moveBy(final int steps) {
        return null;
    }
}
