package tictactoe.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tictactoe.players.Player;
import tictactoe.players.PlayerFactory;
import tictactoe.strategies.FirstAvailableStrategy;

import static org.junit.jupiter.api.Assertions.*;

public class GameFacadeTest {

    private GameFacade facade;
    private char[][] lastGrid;
    private String lastStatus;
    private boolean lastGameOver;

    @BeforeEach
    void setUp() {
        facade = new GameFacade();
        facade.addObserver((grid, status, isGameOver) -> {
            lastGrid = grid;
            lastStatus = status;
            lastGameOver = isGameOver;
        });
    }

    @Test
    void testStartNewGameNotifiesObserver() {
        facade.startNewGame(false);

        assertEquals("Player X's Turn", lastStatus);
        assertFalse(lastGameOver);
        assertEquals(' ', lastGrid[0][0]);
    }

    @Test
    void testPvPWinUpdatesStatusAndGameOver() {
        facade.startNewGame(false);

        facade.handleCellClick(0, 0); // X
        facade.handleCellClick(1, 0); // O
        facade.handleCellClick(0, 1); // X
        facade.handleCellClick(1, 1); // O
        facade.handleCellClick(0, 2); // X wins

        assertEquals("Player X Wins!", lastStatus);
        assertTrue(lastGameOver);
        assertEquals('X', lastGrid[0][2]);
    }

    @Test
    void testPvPTieUpdatesStatusAndGameOver() {
        facade.startNewGame(false);

        facade.handleCellClick(0, 0); // X
        facade.handleCellClick(0, 1); // O
        facade.handleCellClick(0, 2); // X
        facade.handleCellClick(1, 1); // O
        facade.handleCellClick(1, 0); // X
        facade.handleCellClick(1, 2); // O
        facade.handleCellClick(2, 1); // X
        facade.handleCellClick(2, 0); // O
        facade.handleCellClick(2, 2); // X

        assertEquals("It's a Tie!", lastStatus);
        assertTrue(lastGameOver);
    }

    @Test
    void testPvCTriggersComputerMoveAutomatically() {
        // inject  factory so computer always picks first open cell
        PlayerFactory deterministicFactory = new PlayerFactory() {
            @Override
            public Player createComputerPlayer(String strategyType) {
                return new Player(new FirstAvailableStrategy());
            }
        };

        GameFacade pvcFacade = new GameFacade(deterministicFactory);
        pvcFacade.addObserver((grid, status, isGameOver) -> {
            lastGrid = grid;
            lastStatus = status;
            lastGameOver = isGameOver;
        });

        pvcFacade.startNewGame(true);
        pvcFacade.handleCellClick(1, 1); // human X plays center

        assertEquals('X', lastGrid[1][1]);
        assertEquals('O', lastGrid[0][0]); // computer O plays (0,0)
        assertEquals("Player X's Turn", lastStatus);
        assertFalse(lastGameOver);
    }

    @Test
    void testRemoveObserverStopsNotifications() {
        final int[] count = {0};
        GameObserver counter = (grid, status, isGameOver) -> count[0]++;

        facade.addObserver(counter);
        facade.startNewGame(false);
        assertEquals(1, count[0]);

        facade.removeObserver(counter);
        facade.handleCellClick(0, 0);
        assertEquals(1, count[0]);
    }
}