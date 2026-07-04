package tictactoe.logic;

import tictactoe.model.Board;
import tictactoe.model.GameResult;
import tictactoe.model.Mark;

/** Evaluates a board for a win or draw, independent of how the board is displayed or played. */
public final class WinChecker {

    public GameResult evaluate(Board board) {
        Mark winner = findWinner(board);
        if (winner != null) {
            return GameResult.win(winner);
        }
        if (board.isFull()) {
            return GameResult.draw();
        }
        return GameResult.inProgress();
    }

    private Mark findWinner(Board board) {
        int size = board.getSize();

        for (int row = 0; row < size; row++) {
            Mark candidate = lineWinner(rowLine(board, row));
            if (candidate != null) {
                return candidate;
            }
        }
        for (int column = 0; column < size; column++) {
            Mark candidate = lineWinner(columnLine(board, column));
            if (candidate != null) {
                return candidate;
            }
        }
        Mark diagonal = lineWinner(mainDiagonal(board));
        if (diagonal != null) {
            return diagonal;
        }
        return lineWinner(antiDiagonal(board));
    }

    private Mark[] rowLine(Board board, int row) {
        Mark[] line = new Mark[board.getSize()];
        for (int col = 0; col < board.getSize(); col++) {
            line[col] = board.getMark(row, col);
        }
        return line;
    }

    private Mark[] columnLine(Board board, int column) {
        Mark[] line = new Mark[board.getSize()];
        for (int row = 0; row < board.getSize(); row++) {
            line[row] = board.getMark(row, column);
        }
        return line;
    }

    private Mark[] mainDiagonal(Board board) {
        Mark[] line = new Mark[board.getSize()];
        for (int i = 0; i < board.getSize(); i++) {
            line[i] = board.getMark(i, i);
        }
        return line;
    }

    private Mark[] antiDiagonal(Board board) {
        int size = board.getSize();
        Mark[] line = new Mark[size];
        for (int i = 0; i < size; i++) {
            line[i] = board.getMark(i, size - 1 - i);
        }
        return line;
    }

    private Mark lineWinner(Mark[] line) {
        Mark first = line[0];
        if (first == Mark.EMPTY) {
            return null;
        }
        for (Mark mark : line) {
            if (mark != first) {
                return null;
            }
        }
        return first;
    }
}
