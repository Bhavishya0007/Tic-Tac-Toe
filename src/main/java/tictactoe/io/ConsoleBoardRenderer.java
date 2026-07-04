package tictactoe.io;

import tictactoe.model.Board;
import tictactoe.model.Mark;

/** Prints the board to standard output, showing empty cells as their position number (1-9). */
public final class ConsoleBoardRenderer implements BoardRenderer {

    @Override
    public void render(Board board) {
        int size = board.getSize();
        System.out.println();
        for (int row = 0; row < size; row++) {
            StringBuilder line = new StringBuilder();
            for (int col = 0; col < size; col++) {
                line.append(' ').append(cellLabel(board, row, col)).append(' ');
                if (col < size - 1) {
                    line.append('|');
                }
            }
            System.out.println(line);
            if (row < size - 1) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }

    private char cellLabel(Board board, int row, int col) {
        Mark mark = board.getMark(row, col);
        if (mark != Mark.EMPTY) {
            return mark.getSymbol();
        }
        int position = row * board.getSize() + col + 1;
        return Character.forDigit(position, 10);
    }
}
