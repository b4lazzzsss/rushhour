package hu.nye.rushhour.service;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Vehicle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Random;

/**
 * a cp veletlenszeruen valaszt jarmuvet es annak lepeset
 */
public final class ComputerPlayer {
    /**
     * Egy lépés: melyik jármű, hány cellát (negatív = balra vagy fel).
     */
    public record Move(char id, int steps) {
    }

    private final Random random;

    public ComputerPlayer(final Random random) {
        this.random = random;
    }

    public Optional<Move> chooseMove(final Board board) {
        List<Vehicle> vehicles = new ArrayList<>(board.getVehicles().values());
        Collections.shuffle(vehicles, random);
        for (Vehicle vehicle : vehicles) {
            List<Move> moves = possibleMoves(board, vehicle.getId());
            if (!moves.isEmpty()) {
                return Optional.of(moves.get(random.nextInt(moves.size())));
            }
        }
        return Optional.empty();
    }

    private List<Move> possibleMoves(final Board board, final char id) {
        List<Move> moves = new ArrayList<>();
        for (int steps = -(Board.SIZE - 1); steps <= Board.SIZE - 1; steps++) {
            if (steps != 0 && board.canMove(id, steps)) {
                moves.add(new Move(id, steps));
            }
        }
        return moves;
    }
}
