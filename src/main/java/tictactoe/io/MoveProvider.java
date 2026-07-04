package tictactoe.io;

import tictactoe.model.Board;
import tictactoe.model.Move;
import tictactoe.model.Player;

/** Supplies the next move for a player. Implementations decide how the move is obtained. */
public interface MoveProvider {
    Move getNextMove(Board board, Player player);
}
