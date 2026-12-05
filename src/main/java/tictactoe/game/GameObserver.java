package tictactoe.game;

public interface GameObserver {
    /**
     * Called whenever a move is made, the turn switches, or the game resets/ends.
     */
    void onGameStateChanged(char[][] boardGrid, String statusText, boolean isGameOver);
}