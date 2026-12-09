package hu.nye.rushhour.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.GameState;
import hu.nye.rushhour.model.Position;
import hu.nye.rushhour.model.Vehicle;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class BoardWriterTest {

    @TempDir
    Path tempDir;

    private final Board board = new Board(Map.of(
            'A', new Vehicle('A', new Position(2, 0), true),
            'B', new Vehicle('B', new Position(3, 4), true),
            'C', new Vehicle('C', new Position(0, 4), false)));

    @Test
    void savedGameCanBeLoadedBack() throws IOException {
        Path file = tempDir.resolve("saves").resolve("jatek.txt");

        new BoardWriter().save(file, new GameState(board, 'B'));
        GameState loaded = new BoardLoader().load(file);

        assertEquals(board.getVehicles(), loaded.board().getVehicles());
        assertEquals('B', loaded.turn());
    }

    @Test
    void lastLineTellsWhoseTurnItIs() throws IOException {
        Path file = tempDir.resolve("jatek.txt");

        new BoardWriter().save(file, new GameState(board, 'A'));
        List<String> lines = Files.readAllLines(file);

        assertEquals("A 2 0 H", lines.get(0));
        assertEquals("TURN A", lines.get(lines.size() - 1));
    }
}
