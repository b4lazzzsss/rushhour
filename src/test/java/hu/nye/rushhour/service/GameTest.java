package hu.nye.rushhour.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.GameState;
import hu.nye.rushhour.model.Position;
import hu.nye.rushhour.model.Vehicle;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GameTest {

    private final ByteArrayOutputStream out = new ByteArrayOutputStream();
    private PrintStream originalOut;

    @BeforeEach
    void captureOutput() {
        originalOut = System.out;
        System.setOut(new PrintStream(out, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void restoreOutput() {
        System.setOut(originalOut);
    }

    private String play(final String input) {
        Board board = new Board(Map.of(
                'A', new Vehicle('A', new Position(2, 2), true),
                'B', new Vehicle('B', new Position(4, 2), true)));
        new Game(new GameState(board, 'A'), "Teszt", new Scanner(input),
                new ComputerPlayer(new Random(1))).start();
        return out.toString(StandardCharsets.UTF_8);
    }

    @Test
    void humanWinsByReachingTheRightEdge() {
        assertTrue(play("A 2\n").contains("Nyertél, Teszt!"));
    }

    @Test
    void quitEndsTheGame() {
        assertTrue(play("quit\n").contains("Kilépés."));
    }

    @Test
    void invalidInputsAreRejected() {
        String text = play("xyz\nA x\nA 99\nquit\n");

        assertTrue(text.contains("Hibás formátum."));
        assertTrue(text.contains("A lépésszám egész szám legyen!"));
        assertTrue(text.contains("Érvénytelen lépés."));
    }

    @Test
    void computerMovesAfterTheHuman() {
        assertTrue(play("A -1\nquit\n").contains("A gép lépett:"));
    }
}