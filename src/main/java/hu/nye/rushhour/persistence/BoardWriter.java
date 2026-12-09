package hu.nye.rushhour.persistence;

import hu.nye.rushhour.model.GameState;
import hu.nye.rushhour.model.Vehicle;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Szöveges fájlba menti a játékállást, a BoardLoader formátumában.
 */
public final class BoardWriter {

    public void save(final Path path, final GameState state) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Vehicle vehicle : state.board().getVehicles().values()) {
            lines.add(vehicle.getId() + " "
                    + vehicle.getPosition().getRow() + " "
                    + vehicle.getPosition().getCol() + " "
                    + (vehicle.isHorizontal() ? "H" : "V"));
        }
        Collections.sort(lines);
        lines.add("TURN " + state.turn());
        Path parent = path.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.write(path, lines);
    }
}
