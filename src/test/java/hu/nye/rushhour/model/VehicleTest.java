package hu.nye.rushhour.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class VehicleTest {

    @Test
    void horizontalVehicleOccupiesTwoCellsInARow() {
        Vehicle vehicle = new Vehicle('A', new Position(2, 0), true);

        assertEquals(List.of(new Position(2, 0), new Position(2, 1)), vehicle.getCells());
    }

    @Test
    void verticalVehicleOccupiesTwoCellsInAColumn() {
        Vehicle vehicle = new Vehicle('C', new Position(0, 4), false);

        assertEquals(List.of(new Position(0, 4), new Position(1, 4)), vehicle.getCells());
    }

    @Test
    void moveByChangesTheRightCoordinate() {
        Vehicle horizontal = new Vehicle('A', new Position(2, 0), true);
        Vehicle vertical = new Vehicle('C', new Position(2, 4), false);

        assertEquals(new Position(2, 3), horizontal.moveBy(3).getPosition());
        assertEquals(new Position(4, 4), vertical.moveBy(2).getPosition());
        assertEquals(new Position(2, 0), horizontal.getPosition());
    }

    @Test
    void equalsAndHashCodeUseAllFields() {
        Vehicle vehicle = new Vehicle('A', new Position(2, 0), true);

        assertEquals(vehicle, new Vehicle('A', new Position(2, 0), true));
        assertEquals(vehicle.hashCode(), new Vehicle('A', new Position(2, 0), true).hashCode());
        assertNotEquals(vehicle, new Vehicle('B', new Position(2, 0), true));
        assertNotEquals(vehicle, new Vehicle('A', new Position(2, 1), true));
        assertNotEquals(vehicle, new Vehicle('A', new Position(2, 0), false));
    }

    @Test
    void positionIsRequired() {
        assertThrows(NullPointerException.class, () -> new Vehicle('A', null, true));
    }
}
