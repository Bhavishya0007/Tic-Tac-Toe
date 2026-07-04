# Tic-Tac-Toe

A two-player, console-based Tic-Tac-Toe game written in Java, built around interfaces
so the input method, display, and game rules are decoupled from each other.

## Requirements

- JDK 17+
- Maven

## Running the game

```bash
mvn compile exec:java
```

Players take turns entering a number 1-9 corresponding to a board position:

```
 1 | 2 | 3
---+---+---
 4 | 5 | 6
---+---+---
 7 | 8 | 9
```

## Running the tests

```bash
mvn test
```

## Project structure

```
src/main/java/tictactoe/
  Main.java                    Entry point; wires implementations together
  model/
    Mark.java                  Enum: EMPTY, X, O
    Player.java                A player's name and mark
    Move.java                  Immutable row/column coordinate
    Board.java                 3x3 grid state and placement rules
    GameResult.java            Outcome: IN_PROGRESS, WIN, or DRAW
  logic/
    WinChecker.java            Pure win/draw evaluation, no I/O
    GameEngine.java            Turn loop; depends only on interfaces
  io/
    MoveProvider.java          Interface for supplying the next move
    ConsoleMoveProvider.java   Scanner-based implementation
    BoardRenderer.java         Interface for displaying the board
    ConsoleBoardRenderer.java  System.out-based implementation

src/test/java/tictactoe/       Mirrors the structure above with unit tests
```

## Design

`GameEngine` only depends on the `MoveProvider` and `BoardRenderer` interfaces, not
their console implementations. This means a new input method (e.g. an AI player) or
display (e.g. a GUI) can be added by implementing those interfaces, without changing
game logic. `WinChecker` only reads a `Board` through its public accessors, keeping
win-detection independent of how the board is rendered or played.
# Tic-Tac-Toe
