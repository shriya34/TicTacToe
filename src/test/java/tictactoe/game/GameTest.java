package tictactoe.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest {
    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game();
    }

    @Test
    void testXGoesFirst() {
        assertEquals('X', game.getCurrentPlayer());
    }

    @Test
    void testTurnSwitching() {
        assertTrue(game.makeMove(0, 0));
        assertEquals('O', game.getCurrentPlayer());

        assertTrue(game.makeMove(0, 1));
        assertEquals('X', game.getCurrentPlayer());
    }

    @Test
    void testInvalidMoveDoesNotSwitchTurn() {
        game.makeMove(0, 0);
        assertFalse(game.makeMove(0, 0));
        assertEquals('O', game.getCurrentPlayer());
    }

    @Test
    void testXWinsTopRow() {
        game.makeMove(0, 0); // X
        game.makeMove(1, 0); // O
        game.makeMove(0, 1); // X
        game.makeMove(1, 1); // O
        game.makeMove(0, 2); // X wins

        assertEquals('X', game.getWinner());
        assertTrue(game.isGameOver());
    }

    @Test
    void testTie() {
        game.makeMove(0, 0); // X
        game.makeMove(0, 1); // O
        game.makeMove(0, 2); // X
        game.makeMove(1, 1); // O
        game.makeMove(1, 0); // X
        game.makeMove(1, 2); // O
        game.makeMove(2, 1); // X
        game.makeMove(2, 0); // O
        game.makeMove(2, 2); // X

        assertTrue(game.isTie());
        assertTrue(game.isGameOver());
        assertEquals(' ', game.getWinner());
    }

    @Test
    void testOWinsColumn() {
        game.makeMove(0, 0); // X
        game.makeMove(0, 1); // O
        game.makeMove(1, 0); // X
        game.makeMove(1, 1); // O
        game.makeMove(2, 2); // X
        game.makeMove(2, 1); // O wins

        assertEquals('O', game.getWinner());
        assertTrue(game.isGameOver());
    }

    @Test
    void testXWinsDiagonal() {
        game.makeMove(0, 0); // X
        game.makeMove(0, 1); // O
        game.makeMove(1, 1); // X
        game.makeMove(0, 2); // O
        game.makeMove(2, 2); // X wins

        assertEquals('X', game.getWinner());
        assertTrue(game.isGameOver());
    }

    @Test
    void testMoveAfterGameOverReturnsFalse() {
        game.makeMove(0, 0); // X
        game.makeMove(1, 0); // O
        game.makeMove(0, 1); // X
        game.makeMove(1, 1); // O
        game.makeMove(0, 2); // X wins

        assertFalse(game.makeMove(2, 2));
    }
}