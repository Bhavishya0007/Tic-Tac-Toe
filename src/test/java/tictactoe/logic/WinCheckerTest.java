package tictactoe.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import tictactoe.model.Board;
import tictactoe.model.GameResult;
import tictactoe.model.Mark;
import tictactoe.model.Move;

class WinCheckerTest {

    private final WinChecker winChecker = new WinChecker();

    @Test
    void inProgressWhenBoardIsEmpty() {
        GameResult result = winChecker.evaluate(new Board());

        assertEquals(GameResult.Status.IN_PROGRESS, result.getStatus());
    }

    @Test
    void detectsRowWin() {
        Board board = new Board();
        board.placeMark(new Move(0, 0), Mark.X);
        board.placeMark(new Move(0, 1), Mark.X);
        board.placeMark(new Move(0, 2), Mark.X);

        GameResult result = winChecker.evaluate(board);

        assertEquals(GameResult.Status.WIN, result.getStatus());
        assertEquals(Mark.X, result.getWinner());
    }

    @Test
    void detectsColumnWin() {
        Board board = new Board();
        board.placeMark(new Move(0, 2), Mark.O);
        board.placeMark(new Move(1, 2), Mark.O);
        board.placeMark(new Move(2, 2), Mark.O);

        GameResult result = winChecker.evaluate(board);

        assertEquals(GameResult.Status.WIN, result.getStatus());
        assertEquals(Mark.O, result.getWinner());
    }

    @Test
    void detectsMainDiagonalWin() {
        Board board = new Board();
        board.placeMark(new Move(0, 0), Mark.X);
        board.placeMark(new Move(1, 1), Mark.X);
        board.placeMark(new Move(2, 2), Mark.X);

        GameResult result = winChecker.evaluate(board);

        assertEquals(GameResult.Status.WIN, result.getStatus());
        assertEquals(Mark.X, result.getWinner());
    }

    @Test
    void detectsAntiDiagonalWin() {
        Board board = new Board();
        board.placeMark(new Move(0, 2), Mark.O);
        board.placeMark(new Move(1, 1), Mark.O);
        board.placeMark(new Move(2, 0), Mark.O);

        GameResult result = winChecker.evaluate(board);

        assertEquals(GameResult.Status.WIN, result.getStatus());
        assertEquals(Mark.O, result.getWinner());
    }

    @Test
    void detectsDraw() {
        Board board = new Board();
        // X | O | X
        // X | O | O
        // O | X | X
        Mark[][] layout = {
            {Mark.X, Mark.O, Mark.X},
            {Mark.X, Mark.O, Mark.O},
            {Mark.O, Mark.X, Mark.X}
        };
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board.placeMark(new Move(row, col), layout[row][col]);
            }
        }

        GameResult result = winChecker.evaluate(board);

        assertEquals(GameResult.Status.DRAW, result.getStatus());
    }
}
