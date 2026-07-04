package tictactoe.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import org.junit.jupiter.api.Test;
import tictactoe.io.BoardRenderer;
import tictactoe.io.MoveProvider;
import tictactoe.model.Board;
import tictactoe.model.GameResult;
import tictactoe.model.Mark;
import tictactoe.model.Move;
import tictactoe.model.Player;

/**
 * Verifies GameEngine's turn-taking and result reporting using test doubles for
 * MoveProvider and BoardRenderer, so no console I/O is involved.
 */
class GameEngineTest {

    private static final BoardRenderer NO_OP_RENDERER = board -> { };

    @Test
    void reportsWinForTheCorrectPlayerAfterAWinningLine() {
        Player playerX = new Player("X", Mark.X);
        Player playerO = new Player("O", Mark.O);

        // X: (0,0) (0,1) (0,2) -> top row win
        // O: (1,0) (1,1)
        Deque<Move> scriptedMoves = new ArrayDeque<>(List.of(
            new Move(0, 0), new Move(1, 0),
            new Move(0, 1), new Move(1, 1),
            new Move(0, 2)
        ));
        MoveProvider scriptedProvider = (board, player) -> scriptedMoves.poll();

        GameEngine engine = new GameEngine(
            new Board(), List.of(playerX, playerO), scriptedProvider, NO_OP_RENDERER, new WinChecker());

        GameResult result = engine.play();

        assertEquals(GameResult.Status.WIN, result.getStatus());
        assertEquals(Mark.X, result.getWinner());
    }

    @Test
    void reportsDrawWhenBoardFillsWithNoWinner() {
        Player playerX = new Player("X", Mark.X);
        Player playerO = new Player("O", Mark.O);

        // X | O | X
        // X | O | O
        // O | X | X
        Deque<Move> scriptedMoves = new ArrayDeque<>(List.of(
            new Move(0, 0), new Move(0, 1),
            new Move(1, 0), new Move(1, 1),
            new Move(2, 1), new Move(1, 2),
            new Move(2, 2), new Move(2, 0),
            new Move(0, 2)
        ));
        MoveProvider scriptedProvider = (board, player) -> scriptedMoves.poll();

        GameEngine engine = new GameEngine(
            new Board(), List.of(playerX, playerO), scriptedProvider, NO_OP_RENDERER, new WinChecker());

        GameResult result = engine.play();

        assertEquals(GameResult.Status.DRAW, result.getStatus());
    }

    @Test
    void alternatesTurnsBetweenPlayers() {
        Player playerX = new Player("X", Mark.X);
        Player playerO = new Player("O", Mark.O);

        Deque<Move> scriptedMoves = new ArrayDeque<>(List.of(
            new Move(0, 0), new Move(1, 0),
            new Move(0, 1), new Move(1, 1),
            new Move(0, 2)
        ));
        List<Mark> marksSeen = new java.util.ArrayList<>();
        MoveProvider recordingProvider = (board, player) -> {
            marksSeen.add(player.getMark());
            return scriptedMoves.poll();
        };

        GameEngine engine = new GameEngine(
            new Board(), List.of(playerX, playerO), recordingProvider, NO_OP_RENDERER, new WinChecker());

        engine.play();

        assertEquals(List.of(Mark.X, Mark.O, Mark.X, Mark.O, Mark.X), marksSeen);
    }
}
