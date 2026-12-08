package hu.nye.rushhour.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import hu.nye.rushhour.model.GameState;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class BoardLoaderTest {

    @TempDir
    Path tempDir;

    private final BoardLoader loader = new BoardLoader();

    private Path fileWith(final String content) throws IOException {
        Path file = tempDir.resolve("map.txt");
        Files.writeString(file, content);
        return file;
    }

    @Test
    void loadsAValidMap() throws IOException {
        GameState state = loader.load(fileWith("A 2 0 H\nB 3 4 H\nC 0 4 V\n"));

        assertEquals(3, state.board().getVehicles().size());
        assertEquals('A', state.turn());
    }

    @Test
    void readsTheTurnLine() throws IOException {
        GameState state = loader.load(fileWith("A 2 0 H\nB 3 4 H\nTURN B\n"));

        assertEquals('B', state.turn());
    }

    @Test
    void invalidMapsAreRejected() throws IOException {
        assertThrows(IllegalArgumentException.class, () -> loader.load(fileWith("A 2 0 H\n")));
        assertThrows(IllegalArgumentException.class,
                () -> loader.load(fileWith("A 2 0 H\nA 3 0 H\nB 4 4 H\n")));
        assertThrows(IllegalArgumentException.class,
                () -> loader.load(fileWith("A 2 0 H\nB 2 1 H\n")));
        assertThrows(IllegalArgumentException.class,
                () -> loader.load(fileWith("A 2 0 X\nB 3 4 H\n")));
    }

    @Test
    void missingFileCausesIoException() {
        assertThrows(IOException.class, () -> loader.load(tempDir.resolve("nincs.txt")));
    }
}