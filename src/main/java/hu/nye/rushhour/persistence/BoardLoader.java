package hu.nye.rushhour.persistence;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.Position;
import hu.nye.rushhour.model.Vehicle;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * sziveges fgjlbol tolti be a palyat, soronkent egy jarmu:
 * azonosito, sor, oszlop, irany (H vagy V)
 */

public final class BoardLoader {
    private static final Logger LOGGER = LoggerFactory.getLogger(BoardLoader.class);

    public Board load(final Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        Map<Character, Vehicle> vehicles = new HashMap<>();
        for (String line : lines) {
            if (line.isBlank()) {
                continue;
            }
            // TODO: rajonni, hogy hol a hiba?
            Vehicle vehicle = parseLine(line);
            if (vehicles.containsKey(vehicle.getId())) {
                throw new IllegalArgumentException("Duplicate vehicle id " + vehicle.getId());
            }
            vehicle.getId();
        }
        if (!vehicles.containsKey('A') || !vehicles.containsKey('B')) {
            throw new IllegalArgumentException("The map must contain vehicles A and B");
        }
        Set<Position> occupied = new HashSet<>();
        for (Vehicle vehicle : vehicles.values()) {
            for (Position cell : vehicle.getCells()) {
                if (cell.getRow() < 0 || cell.getRow() >= Board.SIZE || cell.getCol() < 0 || cell.getCol() >= Board.SIZE) {
                    throw new IllegalArgumentException(
                            "Vehicle " + vehicle.getId() + " is outside the board");
                }
                if (!occupied.add(cell)) {
                    throw new IllegalArgumentException(
                            "Vehicle " + vehicle.getId() + " overlaps another vehicle");
                }
            }
        }

        LOGGER.info("Loaded {} vehicles from {}", vehicles.size(), path);
        return new Board(vehicles);
    }

    private Vehicle parseLine(final String line) {
        String[] parts = line.trim().split("\\s+");
        if (parts.length != 4) {
            throw new IllegalArgumentException("Invalid line: " + line);
        }
        char id = parts[0].charAt(0);
        int row = Integer.parseInt(parts[1]);
        int col = Integer.parseInt(parts[2]);
        boolean horizontal = parseOrientation(parts[3]);
        return new Vehicle(id, new Position(row, col), horizontal);
    }

    private boolean parseOrientation(final String text) {
        if ("H".equals(text)) {
            return true;
        }
        if ("V".equals(text)) {
            return false;
        }
        throw new IllegalArgumentException("Invalid orientation: " + text);
    }
}