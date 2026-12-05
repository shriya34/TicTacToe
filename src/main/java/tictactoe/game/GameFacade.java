package tictactoe.game;

import tictactoe.players.Player;
import tictactoe.players.PlayerFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Facade pattern: Provides a simplified interface for the UI (GameWindow)
 */
public class GameFacade {
    private Game game = new Game();
    private final PlayerFactory playerFactory;
    private Player computerPlayer;

    private final List<GameObserver> observers = new ArrayList<>();

    private boolean vsComputer = false;
    private boolean gameOver = false;

    public GameFacade() {
        this(new PlayerFactory());
    }

    // dependency injection for PlayerFactory
    public GameFacade(PlayerFactory playerFactory) {
        this.playerFactory = playerFactory;
    }

    public void addObserver(GameObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(GameObserver observer) {
        observers.remove(observer);
    }

    public void startNewGame(boolean vsComputer) {
        this.vsComputer = vsComputer;
        this.game = new Game();
        this.gameOver = false;
        this.computerPlayer = vsComputer ? playerFactory.createComputerPlayer("random") : null;
        notifyObservers("Player X's Turn");
    }

    public void handleCellClick(int row, int col) {
        if (gameOver || !game.makeMove(row, col)) {
            return;
        }

        if (checkAndNotifyGameOver()) {
            return;
        }

        // if playing against computer
        if (vsComputer && game.getCurrentPlayer() == 'O') {
            int[] aiMove = computerPlayer.chooseMove(getGridCopy());
            if (aiMove.length == 2) {
                game.makeMove(aiMove[0], aiMove[1]);
                if (checkAndNotifyGameOver()) {
                    return;
                }
            }
        }

        notifyObservers("Player " + game.getCurrentPlayer() + "'s Turn");
    }

    private boolean checkAndNotifyGameOver() {
        gameOver = game.isGameOver();
        if (!gameOver) {
            return false;
        }

        char winner = game.getWinner();
        if (winner != ' ') {
            String winnerName = (vsComputer && winner == 'O') ? "Computer (O)" : "Player " + winner;
            notifyObservers(winnerName + " Wins!");
        } else {
            notifyObservers("It's a Tie!");
        }
        return true;
    }

    private char[][] getGridCopy() {
        char[][] gridCopy = new char[3][3];
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                gridCopy[r][c] = game.getBoard().getCell(r, c);
            }
        }
        return gridCopy;
    }

    protected void notifyObservers(String statusText) {
        char[][] gridCopy = getGridCopy();
        for (GameObserver observer : observers) {
            observer.onGameStateChanged(gridCopy, statusText, gameOver);
        }
    }
}