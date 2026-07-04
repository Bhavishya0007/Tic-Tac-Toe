package tictactoe.model;

/** A participant in the game, identified by name and the mark they play. */
public final class Player {

    private final String name;
    private final Mark mark;

    public Player(String name, Mark mark) {
        this.name = name;
        this.mark = mark;
    }

    public String getName() {
        return name;
    }

    public Mark getMark() {
        return mark;
    }

    @Override
    public String toString() {
        return name + " (" + mark.getSymbol() + ")";
    }
}
