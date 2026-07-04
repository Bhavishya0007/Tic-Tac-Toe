package tictactoe.model;

/** The value a board cell can hold. */
public enum Mark {
    EMPTY(' '),
    X('X'),
    O('O');

    private final char symbol;

    Mark(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }
}
