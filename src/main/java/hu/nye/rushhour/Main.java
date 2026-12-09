package hu.nye.rushhour;

import hu.nye.rushhour.model.GameState;
import hu.nye.rushhour.persistence.BoardLoader;
import hu.nye.rushhour.persistence.SaveFile;
import hu.nye.rushhour.service.BoardFactory;
import hu.nye.rushhour.service.ComputerPlayer;
import hu.nye.rushhour.service.Game;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;
import java.util.Scanner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A játék belépési pontja.
 */
public final class Main {

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    private Main() {
    }

    public static void main(final String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Add meg a neved: ");
        String name = scanner.hasNextLine() ? scanner.nextLine().trim() : "";
        if (name.isEmpty()) {
            name = "Jatekos";
        }
        GameState state = loadState(name, scanner);
        new Game(state, name, scanner, new ComputerPlayer(new Random())).start();
    }

    private static GameState loadState(final String name, final Scanner scanner) {
        Path savePath = SaveFile.pathFor(name);
        if (Files.exists(savePath)) {
            System.out.print("Van mentett jatek. Folytatod? (i/n): ");
            String answer = scanner.hasNextLine() ? scanner.nextLine().trim() : "n";
            if (answer.equalsIgnoreCase("i")) {
                try {
                    return new BoardLoader().load(savePath);
                } catch (IOException | IllegalArgumentException e) {
                    LOGGER.warn("Could not load save {} ({})", savePath, e.getMessage());
                    System.out.println("A mentes nem toltheto be, uj jatek indul.");
                }
            }
        }
        try {
            return new BoardLoader().load(Path.of("map.txt"));
        } catch (IOException | IllegalArgumentException e) {
            LOGGER.warn("Could not load map.txt ({}), using the default board", e.getMessage());
            return new GameState(BoardFactory.createDefault(), 'A');
        }
    }
}
