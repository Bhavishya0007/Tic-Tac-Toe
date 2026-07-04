package tictactoe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BoardTest {

    @Test
    void newBoardIsEmpty() {
        Board board = new Board();

        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                assertEquals(Mark.EMPTY, board.getMark(row, col));
                assertTrue(board.isCellEmpty(row, col));
            }
        }
    }

    @Test
    void placeMarkOccupiesCell() {
        Board board = new Board();

        board.placeMark(new Move(1, 1), Mark.X);

        assertEquals(Mark.X, board.getMark(1, 1));
        assertFalse(board.isCellEmpty(1, 1));
    }

    @Test
    void placeMarkOnOccupiedCellThrows() {
        Board board = new Board();
        board.placeMark(new Move(0, 0), Mark.X);

        assertThrows(IllegalArgumentException.class, () -> board.placeMark(new Move(0, 0), Mark.O));
    }

    @Test
    void placeMarkOutOfBoundsThrows() {
        Board board = new Board();

        assertThrows(IllegalArgumentException.class, () -> board.placeMark(new Move(3, 0), Mark.X));
        assertThrows(IllegalArgumentException.class, () -> board.placeMark(new Move(0, -1), Mark.X));
    }

    @Test
    void isFullFalseWhenEmptyCellsRemain() {
        Board board = new Board();
        board.placeMark(new Move(0, 0), Mark.X);

        assertFalse(board.isFull());
    }

    @Test
    void isFullTrueWhenAllCellsOccupied() {
        Board board = new Board();

        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                board.placeMark(new Move(row, col), (row + col) % 2 == 0 ? Mark.X : Mark.O);
            }
        }

        assertTrue(board.isFull());
    }
}
