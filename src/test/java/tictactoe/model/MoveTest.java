package tictactoe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MoveTest {

    @Test
    void exposesRowAndColumn() {
        Move move = new Move(2, 1);

        assertEquals(2, move.getRow());
        assertEquals(1, move.getColumn());
    }
}
