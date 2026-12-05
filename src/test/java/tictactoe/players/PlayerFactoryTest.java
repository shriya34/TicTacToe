package tictactoe.players;

import org.junit.jupiter.api.Test;
import tictactoe.strategies.FirstAvailableStrategy;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class PlayerFactoryTest {

    @Test
    void testCreateFirstAvailableComputerPlayer() {
        PlayerFactory factory = new PlayerFactory();
        Player player = factory.createComputerPlayer("first");

        char[][] board = {
                {'X', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };

        assertArrayEquals(new int[]{0, 1}, player.chooseMove(board));
    }

    @Test
    void testCreateRandomComputerPlayer() {
        PlayerFactory factory = new PlayerFactory();
        Player player = factory.createComputerPlayer("random");

        char[][] board = {
                {'X', 'O', 'X'},
                {'O', 'X', 'O'},
                {'O', 'X', ' '}
        };

        assertArrayEquals(new int[]{2, 2}, player.chooseMove(board));
    }

    @Test
    void testCreateCustomStrategyComputerPlayer() {
        PlayerFactory factory = new PlayerFactory();
        Player player = factory.createComputerPlayer(new FirstAvailableStrategy());

        char[][] board = {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };

        assertArrayEquals(new int[]{0, 0}, player.chooseMove(board));
    }
}