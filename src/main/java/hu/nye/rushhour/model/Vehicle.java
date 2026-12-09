package hu.nye.rushhour.model;

import java.util.List;
import java.util.Objects;
/**
 * Egy jármű a táblán. Mindig 2 hosszú, az iránya nem változik.
 */
public final class Vehicle {
    public static final int LENGTH = 2;

    private final char id;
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
        if (horizontal) {
            return List.of(position,
                    new Position(position.getRow(), position.getCol() + 1));
        }
        return List.of(position,
                new Position(position.getRow() + 1, position.getCol()));
    }

    /**
     * masik kocsi, steps "cellaval" arrebb
     */
    public Vehicle moveBy(final int steps) {
        Position newPosition;
        if (horizontal) {
            newPosition = new Position(position.getRow(), position.getCol() + steps);
        } else {
            newPosition = new Position(position.getRow() + steps, position.getCol());
        }
        return new Vehicle(id, newPosition, horizontal);
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Vehicle other = (Vehicle) o;
        return id == other.id
                && horizontal == other.horizontal
                && position.equals(other.position);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, position, horizontal);
    }

    @Override
    public String toString() {
        return "Vehicle{id=" + id + ", position=" + position + ", horizontal=" + horizontal + '}';
    }
}
