package tictactoe.strategies;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RandomStrategyTest {

    @Test
    void testRandomStrategyPicksOnlyOpenCell() {
        MoveStrategy strategy = new RandomStrategy();
        char[][] board = {
                {'X', 'O', 'X'},
                {'O', ' ', 'O'},
                {'X', 'O', 'X'}
        };

        int[] move = strategy.chooseMove(board);
        assertArrayEquals(new int[]{1, 1}, move);
    }

    @Test
    void testRandomStrategyReturnsEmptyWhenBoardFull() {
        MoveStrategy strategy = new RandomStrategy();
        char[][] board = {
                {'X', 'O', 'X'},
                {'O', 'X', 'O'},
                {'O', 'X', 'O'}
        };

        int[] move = strategy.chooseMove(board);
        assertEquals(0, move.length);
    }
}