package tictactoe.io;

import java.util.Scanner;
import tictactoe.model.Board;
import tictactoe.model.Move;
import tictactoe.model.Player;

/** Reads a move from standard input, prompting until a valid empty cell is chosen. */
public final class ConsoleMoveProvider implements MoveProvider {

    private final Scanner scanner;

    public ConsoleMoveProvider(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Move getNextMove(Board board, Player player) {
        while (true) {
            System.out.print(player.getName() + " (" + player.getMark().getSymbol() + "), enter your move (1-9): ");
            String input = scanner.nextLine().trim();

            int position;
            try {
                position = Integer.parseInt(input) - 1;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number between 1 and 9.");
                continue;
            }

            if (position < 0 || position >= board.getSize() * board.getSize()) {
                System.out.println("Please enter a number between 1 and 9.");
                continue;
            }

            int row = position / board.getSize();
            int column = position % board.getSize();

            if (!board.isCellEmpty(row, column)) {
                System.out.println("That cell is already taken. Try again.");
                continue;
            }

            return new Move(row, column);
        }
    }
}
