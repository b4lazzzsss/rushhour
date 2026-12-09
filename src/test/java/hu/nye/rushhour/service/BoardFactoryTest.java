package hu.nye.rushhour.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Position;
import hu.nye.rushhour.model.Vehicle;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class BoardFactoryTest {

    @Test
    void defaultBoardHasBothHeroCars() {
        Board board = BoardFactory.createDefault();

        assertNotNull(board.getVehicle('A'));
        assertNotNull(board.getVehicle('B'));
    }

    @Test
    void defaultBoardHasNoOverlappingVehicles() {
        Set<Position> cells = new HashSet<>();
        int total = 0;
        for (Vehicle vehicle : BoardFactory.createDefault().getVehicles().values()) {
            cells.addAll(vehicle.getCells());
            total += Vehicle.LENGTH;
        }

        assertEquals(total, cells.size());
    }
}
