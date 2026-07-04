package tictactoe.logic;

import java.util.List;
import tictactoe.io.BoardRenderer;
import tictactoe.io.MoveProvider;
import tictactoe.model.Board;
import tictactoe.model.GameResult;
import tictactoe.model.Move;
import tictactoe.model.Player;

/** Drives turn order and win/draw detection for a single game, delegating all I/O. */
public final class GameEngine {

    private final Board board;
    private final List<Player> players;
    private final MoveProvider moveProvider;
    private final BoardRenderer renderer;
    private final WinChecker winChecker;

    public GameEngine(Board board, List<Player> players, MoveProvider moveProvider,
                       BoardRenderer renderer, WinChecker winChecker) {
        this.board = board;
        this.players = players;
        this.moveProvider = moveProvider;
        this.renderer = renderer;
        this.winChecker = winChecker;
    }

    /** Plays one full game and returns its final result. */
    public GameResult play() {
        renderer.render(board);

        int turn = 0;
        while (true) {
            Player currentPlayer = players.get(turn % players.size());

            Move move = moveProvider.getNextMove(board, currentPlayer);
            board.placeMark(move, currentPlayer.getMark());
            renderer.render(board);

            GameResult result = winChecker.evaluate(board);
            if (result.getStatus() != GameResult.Status.IN_PROGRESS) {
                return result;
            }

            turn++;
        }
    }
}
