package tictactoe.io;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tictactoe.model.Board;
import tictactoe.model.Mark;
import tictactoe.model.Move;

class ConsoleBoardRendererTest {

    private final ConsoleBoardRenderer renderer = new ConsoleBoardRenderer();
    private PrintStream originalOut;
    private ByteArrayOutputStream capturedOut;

    @BeforeEach
    void redirectOutput() {
        originalOut = System.out;
        capturedOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(capturedOut));
    }

    @AfterEach
    void restoreOutput() {
        System.setOut(originalOut);
    }

    @Test
    void emptyBoardShowsPositionNumbersOneThroughNine() {
        renderer.render(new Board());

        String output = capturedOut.toString();
        for (int position = 1; position <= 9; position++) {
            assertTrue(output.contains(String.valueOf(position)), "Expected output to contain " + position);
        }
    }

    @Test
    void occupiedCellsShowTheirMarkInsteadOfTheirNumber() {
        Board board = new Board();
        board.placeMark(new Move(0, 0), Mark.X);
        board.placeMark(new Move(1, 1), Mark.O);

        renderer.render(board);

        String output = capturedOut.toString();
        assertTrue(output.contains("X"));
        assertTrue(output.contains("O"));
        assertTrue(output.contains("---+---+---"));
    }
}
