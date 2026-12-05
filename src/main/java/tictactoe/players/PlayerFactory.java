package tictactoe.players;

import tictactoe.strategies.FirstAvailableStrategy;
import tictactoe.strategies.MoveStrategy;
import tictactoe.strategies.RandomStrategy;

public class PlayerFactory {

    public Player createComputerPlayer(String strategyType) {
        if ("first".equalsIgnoreCase(strategyType)) {
            return new Player(new FirstAvailableStrategy());
        }
        return new Player(new RandomStrategy());
    }

    public Player createComputerPlayer(MoveStrategy customStrategy) {
        return new Player(customStrategy);
    }
}