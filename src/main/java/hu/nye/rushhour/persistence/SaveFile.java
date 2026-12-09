package hu.nye.rushhour.persistence;

import java.nio.file.Path;

/**
 * A mentések helye: saves/<játékosnév>.txt.
 */
public final class SaveFile {

    private static final Path DIR = Path.of("saves");

    private SaveFile() {
    }

    public static Path pathFor(final String playerName) {
        String safe = playerName.replaceAll("[^A-Za-z0-9_-]", "_");
        return DIR.resolve(safe + ".txt");
    }
}
