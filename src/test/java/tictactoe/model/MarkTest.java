package tictactoe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MarkTest {

    @Test
    void symbolsMatchExpectedCharacters() {
        assertEquals(' ', Mark.EMPTY.getSymbol());
        assertEquals('X', Mark.X.getSymbol());
        assertEquals('O', Mark.O.getSymbol());
    }
}
