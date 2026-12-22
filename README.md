# Tic-Tac-Toe (Java)

A simple, two-player command-line Tic-Tac-Toe game written in Java.

NOTE: I wrote and fixed the Java code 100% from scratch on my own (though I used AI to help spot bugs and generate this README file).

## Features
* Custom player names for `x` and `o` (prevents blank or duplicate names)
* Choice of which player goes first
* Input validation for invalid coordinates, occupied cells, and non-numbers
* Automatic win and tie detection
* Option to play multiple rounds in a row
* Tracks wins, losses, and ties across rounds for up to 250 players

## How to Run
1. Make sure you have the Java Development Kit (JDK) installed.
2. Open a terminal or command prompt and navigate to the folder containing `TicTacToe.java`.
3. Compile the program by running:
   ```bash
   javac TicTacToe.java
   ```
4. Run the game using:
   ```bash
   java TicTacToe
   ```

## How to Play
1. Enter unique names for both players and choose who goes first.
2. The board is a 3x3 grid represented by row and column coordinates from `0` to `2`.
3. To place a mark, enter the row and column numbers together without a space (e.g., for `(1,2)`, type `12` and press Enter).
4. After each round, view the updated stats and type `yes` or `1` to play again.
