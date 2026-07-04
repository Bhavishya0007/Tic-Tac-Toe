package tictactoe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlayerTest {

    @Test
    void exposesNameAndMark() {
        Player player = new Player("Ada", Mark.X);

        assertEquals("Ada", player.getName());
        assertEquals(Mark.X, player.getMark());
    }

    @Test
    void toStringIncludesNameAndSymbol() {
        Player player = new Player("Ada", Mark.O);

        String text = player.toString();

        assertTrue(text.contains("Ada"));
        assertTrue(text.contains("O"));
    }
}
