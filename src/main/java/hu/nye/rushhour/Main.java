package hu.nye.rushhour;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.persistence.BoardLoader;
import hu.nye.rushhour.service.BoardFactory;
import hu.nye.rushhour.service.ComputerPlayer;
import hu.nye.rushhour.service.Game;
import java.io.IOException;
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
        Board board;
        try {
            board = new BoardLoader().load(Path.of("map.txt"));
        } catch (IOException | IllegalArgumentException e) {
            LOGGER.warn("Could not load map.txt ({}), using the default board", e.getMessage());
            board = BoardFactory.createDefault();
        }
        new Game(board, new Scanner(System.in), new ComputerPlayer(new Random())).start();
    }
}