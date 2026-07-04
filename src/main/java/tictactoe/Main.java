package tictactoe;

import java.util.List;
import java.util.Scanner;
import tictactoe.io.ConsoleBoardRenderer;
import tictactoe.io.ConsoleMoveProvider;
import tictactoe.logic.GameEngine;
import tictactoe.logic.WinChecker;
import tictactoe.model.Board;
import tictactoe.model.GameResult;
import tictactoe.model.Mark;
import tictactoe.model.Player;

/** Entry point: wires concrete implementations together and reports the final result. */
public final class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Player playerX = new Player("Player X", Mark.X);
        Player playerO = new Player("Player O", Mark.O);

        GameEngine engine = new GameEngine(
            new Board(),
            List.of(playerX, playerO),
            new ConsoleMoveProvider(scanner),
            new ConsoleBoardRenderer(),
            new WinChecker()
        );

        GameResult result = engine.play();
        announce(result, playerX, playerO);

        scanner.close();
    }

    private static void announce(GameResult result, Player playerX, Player playerO) {
        switch (result.getStatus()) {
            case WIN:
                Player winner = result.getWinner() == Mark.X ? playerX : playerO;
                System.out.println(winner + " wins!");
                break;
            case DRAW:
                System.out.println("It's a draw!");
                break;
            default:
                throw new IllegalStateException("Game ended while still in progress.");
        }
    }
}
