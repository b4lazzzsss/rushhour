package hu.nye.rushhour.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import org.junit.jupiter.api.Test;

class BoardTest {

    private final Board board = new Board(Map.of(
            'A', new Vehicle('A', new Position(2, 0), true),
            'B', new Vehicle('B', new Position(3, 4), true),
            'C', new Vehicle('C', new Position(0, 4), false),
            'D', new Vehicle('D', new Position(2, 3), false)));

    @Test
    void validMovesAreAllowed() {
        assertTrue(board.canMove('A', 1));
        assertTrue(board.canMove('D', 2));
    }

    @Test
    void blockedMovesAreRejected() {
        assertFalse(board.canMove('A', 2));
        assertFalse(board.canMove('A', 4));
        assertFalse(board.canMove('C', 2));
    }

    @Test
    void movesOffTheBoardAreRejected() {
        assertFalse(board.canMove('A', -1));
        assertFalse(board.canMove('B', 1));
        assertFalse(board.canMove('D', 4));
    }

    @Test
    void zeroStepsAndUnknownVehicleAreRejected() {
        assertFalse(board.canMove('A', 0));
        assertFalse(board.canMove('Z', 1));
    }

    @Test
    void moveReturnsANewBoard() {
        Board moved = board.move('A', 1);

        assertEquals(new Position(2, 1), moved.getVehicle('A').getPosition());
        assertEquals(new Position(2, 0), board.getVehicle('A').getPosition());
    }

    @Test
    void invalidMoveThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> board.move('A', 4));
    }

    @Test
    void winnersAreDetected() {
        Board humanWon = new Board(Map.of(
                'A', new Vehicle('A', new Position(2, 4), true),
                'B', new Vehicle('B', new Position(4, 2), true)));
        Board computerWon = new Board(Map.of(
                'A', new Vehicle('A', new Position(2, 2), true),
                'B', new Vehicle('B', new Position(4, 0), true)));

        assertTrue(humanWon.hasWon('A'));
        assertFalse(humanWon.hasWon('B'));
        assertTrue(computerWon.hasWon('B'));
        assertFalse(board.hasWon('A'));
    }

    @Test
    void toStringDrawsTheBoard() {
        String text = board.toString();

        assertTrue(text.startsWith("....C."));
        assertTrue(text.contains("AA.D.."));
    }
}