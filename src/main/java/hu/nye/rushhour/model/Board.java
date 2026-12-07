package hu.nye.rushhour.model;

import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;

/**
 * 6x6-os tabla, jarmuvekkel
 */
public final class Board {

    public static final int SIZE = 6;

    private final Map<Character, Vehicle> vehicles;

    public Board(final Map<Character, Vehicle> vehicles) {
        this.vehicles = Map.copyOf(vehicles);
    }

    public Vehicle getVehicle(final char id) {
        return vehicles.get(id);
    }

    public Map<Character, Vehicle> getVehicles() {
        return vehicles;
    }

    public boolean isFree(final Position position, final char ignore) {
        if (position.getRow() < 0 || position.getRow() >= SIZE
                || position.getCol() < 0 || position.getCol() >= SIZE) {
            return false;
        }
        for (Vehicle vehicle : vehicles.values()) {
            if (vehicle.getId() != ignore && vehicle.getCells().contains(position)) {
                return false;
            }
        }
        return true;
    }

    public boolean canMove(final char id, final int steps) {
        Vehicle vehicle = vehicles.get(id);
        if (vehicle == null || steps == 0) {
            return false;
        }
        int direction = Integer.signum(steps);
        for (int i = 1; i <= Math.abs(steps); i++) {
            Vehicle moved = vehicle.moveBy(i * direction);
            for (Position cell : moved.getCells()) {
                if (!isFree(cell, id)) {
                    return false;
                }
            }
        }
        return true;
    }

    public Board move(final char id, final int steps) {
        if (!canMove(id, steps)) {
            throw new IllegalArgumentException("Invalid move by " + id + " steps: " + steps);
        }
        Map<Character, Vehicle> newVehicles = new HashMap<>(vehicles);
        newVehicles.put(id, vehicles.get(id).moveBy(steps));
        return new Board(newVehicles);
    }

    public boolean hasWon(final char id) {
        Vehicle vehicle = vehicles.get(id);
        if (vehicle == null) {
            return false;
        }
        for (Position cell : vehicle.getCells()) {
            if (id == 'A' && cell.getCol() == SIZE - 1) {
                return true;
            }
            if (id == 'B' && cell.getCol() == 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString () {
        char[][] grid = new char[SIZE][SIZE];
        for (char[] row : grid) {
            Arrays.fill(row, '.');
        }
        for (Vehicle vehicle : vehicles.values()) {
            for (Position cell : vehicle.getCells()) {
            grid[cell.getRow()][cell.getCol()] = vehicle.getId();
            }
        }
        StringBuilder sb = new StringBuilder();
        for (char[] row : grid) {
            sb.append(new String(row)).append('\n');
        }
        return sb.toString();
        }
}


