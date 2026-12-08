package hu.nye.rushhour;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Vehicle;
import java.util.HashMap;
import java.util.Map;

/**
 * Segédosztály a tesztekhez: táblát épít a megadott járművekből.
 */
public final class TestBoards {

    private TestBoards() {
    }

    public static Board of(final Vehicle... vehicles) {
        Map<Character, Vehicle> map = new HashMap<>();
        for (Vehicle vehicle : vehicles) {
            map.put(vehicle.getId(), vehicle);
        }
        return new Board(map);
    }
}