package hu.nye.rushhour.service;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Position;
import hu.nye.rushhour.model.Vehicle;

import java.util.HashMap;
import java.util.Map;
/**
 * Az alapértelmezett (beégetett) pályát állítja elő.
 */
public class BoardFactory {

    private BoardFactory() {
    }
    public static Board createDefault() {
        Map<Character, Vehicle> vehicles = new HashMap<>();
        add(vehicles, 'A', 2, 0, true);
        add(vehicles, 'B', 3, 4, true);
        add(vehicles, 'C', 0, 4, false);
        add(vehicles, 'D', 3, 1, false);
        add(vehicles, 'E', 0, 0, true);
        add(vehicles, 'F', 1, 3, false);
        return new Board(vehicles);
    }

    private static void add(final Map<Character, Vehicle> vehicles, final char id,
                            final int row, final int col, final boolean horizontal) {
        vehicles.put(id, new Vehicle(id, new Position(row, col), horizontal));
    }
}
