package hu.nye.rushhour.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Position;
import hu.nye.rushhour.model.Vehicle;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ComputerPlayerTest {

    @Test
    void choosesAValidMove() {
        Board board = BoardFactory.createDefault();

        Optional<ComputerPlayer.Move> move = new ComputerPlayer(new Random(42)).chooseMove(board);

        assertTrue(move.isPresent());
        assertTrue(board.canMove(move.get().id(), move.get().steps()));
    }

    @Test
    void returnsNothingWhenNoVehicleCanMove() {
        Map<Character, Vehicle> vehicles = new HashMap<>();
        char id = 'A';
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col += 2) {
                vehicles.put(id, new Vehicle(id, new Position(row, col), true));
                id++;
            }
        }

        assertTrue(new ComputerPlayer(new Random(1)).chooseMove(new Board(vehicles)).isEmpty());
    }

    @Test
    void sameSeedGivesSameMove() {
        Board board = BoardFactory.createDefault();

        assertEquals(new ComputerPlayer(new Random(7)).chooseMove(board),
                new ComputerPlayer(new Random(7)).chooseMove(board));
    }
}
