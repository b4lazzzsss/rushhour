package hu.nye.rushhour.model;

import java.util.Objects;

/**
 * A játék állapota: a tábla és az, hogy ki van lépésen (A = ember, B = gép).
 */
public record GameState(Board board, char turn) {

    public GameState {
        Objects.requireNonNull(board, "board must not be null");
        if (turn != 'A' && turn != 'B') {
            throw new IllegalArgumentException("Turn must be A or B: " + turn);
        }
    }
}
