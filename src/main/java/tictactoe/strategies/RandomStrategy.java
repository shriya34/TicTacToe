package tictactoe.strategies;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomStrategy implements MoveStrategy {
    private final Random random;

    public RandomStrategy() {
        this(new Random());
    }

    // dependency injection for tests
    public RandomStrategy(Random random) {
        this.random = random;
    }

    @Override
    public int[] chooseMove(char[][] board) {
        List<int[]> openCells = new ArrayList<>();

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col] == ' ') {
                    openCells.add(new int[]{row, col});
                }
            }
        }

        if (openCells.isEmpty()) { return new int[0];}

        return openCells.get(random.nextInt(openCells.size()));
    }
}