package tictactoe.io;

import tictactoe.model.Board;

/** Displays a board. Implementations decide the presentation (console, GUI, etc.). */
public interface BoardRenderer {
    void render(Board board);
}
