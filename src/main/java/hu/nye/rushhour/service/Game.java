package hu.nye.rushhour.service;

import hu.nye.rushhour.model.Board;
import java.util.Optional;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Game {

    private static final Logger LOGGER = LoggerFactory.getLogger(Game.class);

    private  Board board;
    private final String playerName;
    private final Scanner scanner;
    private final ComputerPlayer computer;

    public Game(final Board board, final String playerName, final Scanner scanner, final ComputerPlayer computer) {
        this.board = board;
        this.playerName = playerName;
        this.scanner = scanner;
        this.computer = computer;
    }

    public void start() {
        System.out.println("Rush Hour");
        System.out.println("Te vagy az (A) járművel, a gép a (B) járművel!");
        System.out.println("Neked jobb oldalt kell elhagyni a pályát a nyeréshez, a gépnek a bal oldalt.");
        System.out.println("Lépés: <jarmu> <lepesszam>, pl. 'A 2' (jobbra/le), C -1 (balra/fel).");
        System.out.println("Kilépés: quit");
        while (true) {
            System.out.println(board);
            if (!humanTurn()) {
                System.out.println("Kilépés.");
                return;
            }
            if (checkWinner()) {
                return;
            }
            computerTurn();
            if (checkWinner()) {
                return;
            }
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
            LOGGER.info(playerName + " lépett {}, {}", id, steps);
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
        System.out.println("A gep lepett: " + move.get().id() + " " + move.get().steps());
        LOGGER.info("Gép lépett {}, {}", move.get().id(), move.get().steps());
    }

    private boolean checkWinner() {
        if (board.hasWon('A')) {
            System.out.println(board);
            System.out.println("Nyertel, " + playerName + "!");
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
