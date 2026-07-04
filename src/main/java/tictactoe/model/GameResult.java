package tictactoe.model;

/** Outcome of a game: still in progress, won by a mark, or drawn. */
public final class GameResult {

    private static final GameResult IN_PROGRESS = new GameResult(Status.IN_PROGRESS, null);
    private static final GameResult DRAW = new GameResult(Status.DRAW, null);

    public enum Status {
        IN_PROGRESS, WIN, DRAW
    }

    private final Status status;
    private final Mark winner;

    private GameResult(Status status, Mark winner) {
        this.status = status;
        this.winner = winner;
    }

    public static GameResult inProgress() {
        return IN_PROGRESS;
    }

    public static GameResult draw() {
        return DRAW;
    }

    public static GameResult win(Mark winner) {
        return new GameResult(Status.WIN, winner);
    }

    public Status getStatus() {
        return status;
    }

    public Mark getWinner() {
        return winner;
    }
}
