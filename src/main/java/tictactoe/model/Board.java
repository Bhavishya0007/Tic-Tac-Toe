package tictactoe.model;

/** Owns the 3x3 grid of marks and enforces basic placement rules. */
public final class Board {

    public static final int SIZE = 3;

    private final Mark[][] cells = new Mark[SIZE][SIZE];

    public Board() {
        for (Mark[] row : cells) {
            java.util.Arrays.fill(row, Mark.EMPTY);
        }
    }

    public int getSize() {
        return SIZE;
    }

    public Mark getMark(int row, int column) {
        validateCoordinates(row, column);
        return cells[row][column];
    }

    public boolean isCellEmpty(int row, int column) {
        return getMark(row, column) == Mark.EMPTY;
    }

    public void placeMark(Move move, Mark mark) {
        validateCoordinates(move.getRow(), move.getColumn());
        if (!isCellEmpty(move.getRow(), move.getColumn())) {
            throw new IllegalArgumentException("Cell is already occupied.");
        }
        cells[move.getRow()][move.getColumn()] = mark;
    }

    public boolean isFull() {
        for (Mark[] row : cells) {
            for (Mark cell : row) {
                if (cell == Mark.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    private void validateCoordinates(int row, int column) {
        if (row < 0 || row >= SIZE || column < 0 || column >= SIZE) {
            throw new IllegalArgumentException("Coordinates out of bounds: (" + row + ", " + column + ")");
        }
    }
}
