package tictactoe.io;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tictactoe.model.Board;
import tictactoe.model.Mark;
import tictactoe.model.Move;
import tictactoe.model.Player;

class ConsoleMoveProviderTest {

    private final Player player = new Player("Tester", Mark.X);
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

    private ConsoleMoveProvider providerFor(String input) {
        Scanner scanner = new Scanner(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
        return new ConsoleMoveProvider(scanner);
    }

    @Test
    void parsesAValidMoveIntoZeroBasedCoordinates() {
        ConsoleMoveProvider provider = providerFor("5\n");

        Move move = provider.getNextMove(new Board(), player);

        assertEquals(1, move.getRow());
        assertEquals(1, move.getColumn());
    }

    @Test
    void topLeftAndBottomRightMapToCorrectCoordinates() {
        ConsoleMoveProvider provider = providerFor("1\n");
        Move first = provider.getNextMove(new Board(), player);
        assertEquals(0, first.getRow());
        assertEquals(0, first.getColumn());

        ConsoleMoveProvider secondProvider = providerFor("9\n");
        Move last = secondProvider.getNextMove(new Board(), player);
        assertEquals(2, last.getRow());
        assertEquals(2, last.getColumn());
    }

    @Test
    void reprompsAfterNonNumericInput() {
        ConsoleMoveProvider provider = providerFor("abc\n5\n");

        Move move = provider.getNextMove(new Board(), player);

        assertEquals(1, move.getRow());
        assertEquals(1, move.getColumn());
    }

    @Test
    void reprompsAfterOutOfRangeInput() {
        ConsoleMoveProvider provider = providerFor("0\n10\n5\n");

        Move move = provider.getNextMove(new Board(), player);

        assertEquals(1, move.getRow());
        assertEquals(1, move.getColumn());
    }

    @Test
    void reprompsAfterOccupiedCell() {
        Board board = new Board();
        board.placeMark(new Move(0, 0), Mark.O);
        ConsoleMoveProvider provider = providerFor("1\n5\n");

        Move move = provider.getNextMove(board, player);

        assertEquals(1, move.getRow());
        assertEquals(1, move.getColumn());
    }
}
