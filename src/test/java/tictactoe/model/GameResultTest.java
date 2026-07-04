package tictactoe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class GameResultTest {

    @Test
    void inProgressHasNoWinner() {
        GameResult result = GameResult.inProgress();

        assertEquals(GameResult.Status.IN_PROGRESS, result.getStatus());
        assertNull(result.getWinner());
    }

    @Test
    void drawHasNoWinner() {
        GameResult result = GameResult.draw();

        assertEquals(GameResult.Status.DRAW, result.getStatus());
        assertNull(result.getWinner());
    }

    @Test
    void winCarriesTheWinningMark() {
        GameResult result = GameResult.win(Mark.O);

        assertEquals(GameResult.Status.WIN, result.getStatus());
        assertEquals(Mark.O, result.getWinner());
    }
}
