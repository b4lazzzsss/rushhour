package hu.nye.rushhour.service;

import hu.nye.rushhour.model.Board;
import hu.nye.rushhour.model.GameState;
import hu.nye.rushhour.persistence.BoardWriter;
import hu.nye.rushhour.persistence.SaveFile;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;
import java.util.Scanner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A parancssoros játékmenet: az ember (A jármű) és a gép (B jármű) felváltva lép.
 */
public final class Game {

    private static final Logger LOGGER = LoggerFactory.getLogger(Game.class);

    private Board board;
    private char turn;
    private final String playerName;
    private final Scanner scanner;
    private final ComputerPlayer computer;

    public Game(final GameState state, final String playerName,
                final Scanner scanner, final ComputerPlayer computer) {
        this.board = state.board();
        this.turn = state.turn();
        this.playerName = playerName;
        this.scanner = scanner;
        this.computer = computer;
    }

    public void start() {
        System.out.println("Rush Hour");
        System.out.println("Te vagy az (A) járművel, a gép a (B) járművel!");
        System.out.println("Neked jobb oldalt kell elhagyni a pályát a nyeréshez, a gépnek a bal oldalt.");
        System.out.println("Lépés: <jarmu> <lepesszam>, pl. 'A 2' (jobbra/le), 'C -1' (balra/fel).");
        System.out.println("Mentés: save    Kilépés: quit");
        while (true) {
            System.out.println(board);
            if (turn == 'A') {
                if (!humanTurn()) {
                    System.out.println("Kilépés.");
                    return;
                }
                if (checkWinner()) {
                    return;
                }
                turn = 'B';
            }
            computerTurn();
            if (checkWinner()) {
                return;
            }
            turn = 'A';
        }
    }

    private boolean humanTurn() {
        while (true) {
            System.out.print("Lépés> ");
            if (!scanner.hasNextLine()) {
                return false;
            }
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("quit")) {
                return false;
            }
            if (line.equalsIgnoreCase("save")) {
                save();
                continue;
            }
            String[] parts = line.split("\\s+");
            if (parts.length != 2 || parts[0].length() != 1) {
                System.out.println("Hibás formátum.");
                continue;
            }
            char id = Character.toUpperCase(parts[0].charAt(0));
            int steps;
            try {
                steps = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                System.out.println("A lépésszám egész szám legyen!");
                continue;
            }
            if (!board.canMove(id, steps)) {
                System.out.println("Érvénytelen lépés.");
                continue;
            }
            board = board.move(id, steps);
            LOGGER.info("{} moved {} by {}", playerName, id, steps);
            return true;
        }
    }

    private void computerTurn() {
        Optional<ComputerPlayer.Move> move = computer.chooseMove(board);
        if (move.isEmpty()) {
            System.out.println("A gépnek nincs lépése.");
            return;
        }
        board = board.move(move.get().id(), move.get().steps());
        System.out.println("A gép lépett: " + move.get().id() + " " + move.get().steps());
        LOGGER.info("Computer moved {} by {}", move.get().id(), move.get().steps());
    }

    private void save() {
        Path path = SaveFile.pathFor(playerName);
        try {
            new BoardWriter().save(path, new GameState(board, turn));
            System.out.println("Mentve: " + path);
            LOGGER.info("Game saved to {}", path);
        } catch (IOException e) {
            System.out.println("Nem sikerült menteni.");
            LOGGER.error("Save failed", e);
        }
    }

    private boolean checkWinner() {
        if (board.hasWon('A')) {
            System.out.println(board);
            System.out.println("Nyertél, " + playerName + "!");
            return true;
        }
        if (board.hasWon('B')) {
            System.out.println(board);
            System.out.println("A gép nyert!");
            return true;
        }
        return false;
    }
}
