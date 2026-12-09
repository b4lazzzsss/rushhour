package hu.nye.rushhour.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Path;
import org.junit.jupiter.api.Test;

class SaveFileTest {

    @Test
    void usesThePlayerNameAsFileName() {
        assertEquals(Path.of("saves", "Bence.txt"), SaveFile.pathFor("Bence"));
    }

    @Test
    void replacesUnsafeCharacters() {
        assertEquals(Path.of("saves", "___x_y.txt"), SaveFile.pathFor("../x y"));
    }
}
