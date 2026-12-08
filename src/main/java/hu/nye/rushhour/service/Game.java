package hu.nye.rushhour.service;

import hu.nye.rushhour.model.Board;
import java.util.Optional;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Game {

    private static final Logger LOGGER = LoggerFactory.getLogger(Game.class);

    private  Board board;
    private final Scanner scanner;
    private final ComputerPlayer computer;

    public Game(final Board board, final Scanner scanner, final ComputerPlayer computer) {
        this.board = board;
        this.scanner = scanner;
        this.computer = computer;
    }

    public void start() {
        System.out.println("Rush Hour: Te vagy az A jarmu (jobbra ki), a gep a B (balra ki).");
        System.out.println("Lepes: <jarmu> <lepesszam>, pl. 'A 2' (jobbra/le), C -1 (balra/fel).");
        System.out.println("Kilepes: quit");
        while (true) {
            System.out.println(board);
            if (!humanTurn()) {
                System.out.println("Kilepes.");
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
            System.out.print("Lepes> ");
            if (!scanner.hasNextLine()) {
                return false;
            }
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("quit")) {
                return false;
            }
            String[] parts = line.split("\\s+");
            if (parts.length != 2 || parts[0].length() != 1) {
                System.out.println("Hibas formatum.");
                continue;
            }
            char id = Character.toUpperCase(parts[0].charAt(0));
            int steps;
            try {
                steps = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                System.out.println("A lepesszam egesz szam legyen.");
                continue;
            }
            if (!board.canMove(id, steps)) {
                System.out.println("Ervenytelen lepes.");
                continue;
            }
            board = board.move(id, steps);
            LOGGER.info("Human moved {} by {}", id, steps);
            return true;
        }
    }

    private void computerTurn() {
        Optional<ComputerPlayer.Move> move = computer.chooseMove(board);
        if (move.isEmpty()) {
            System.out.println("A gepnek nincs lepese.");
            return;
        }
        board = board.move(move.get().id(), move.get().steps());
        System.out.println("A gep lepett: " + move.get().id() + " " + move.get().steps());
        LOGGER.info("Computer moved {} by {}", move.get().id(), move.get().steps());
    }

    private boolean checkWinner() {
        if (board.hasWon('A')) {
            System.out.println(board);
            System.out.println("Nyertel!");
            return true;
        }
        if (board.hasWon('B')) {
            System.out.println(board);
            System.out.println("A gep nyert!");
            return true;
        }
        return false;
    }

}
