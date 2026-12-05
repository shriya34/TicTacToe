package tictactoe.game;

public class Game {
    private final Board board;
    private char currentPlayer;

    public Game() {
        this(new Board());
    }

    // dependency injection for Board
    public Game(Board board) {
        this.board = board;
        this.currentPlayer = 'X';
    }

    public Board getBoard() {
        return board;
    }

    public char getCurrentPlayer() {
        return currentPlayer;
    }

    public boolean makeMove(int row, int col) {
        if (isGameOver() || !board.placeMark(row, col, currentPlayer)) {
            return false;
        }

        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        return true;
    }

    public char getWinner() {
        for (int row = 0; row < Board.SIZE; row++) {
            char mark = board.getCell(row, 0);
            if (mark != ' ' && mark == board.getCell(row, 1) && mark == board.getCell(row, 2)) {
                return mark;
            }
        }

        for (int col = 0; col < Board.SIZE; col++) {
            char mark = board.getCell(0, col);
            if (mark != ' ' && mark == board.getCell(1, col) && mark == board.getCell(2, col)) {
                return mark;
            }
        }

        char center = board.getCell(1, 1);
        if (center != ' ') {
            if (center == board.getCell(0, 0) && center == board.getCell(2, 2)) {
                return center;
            }
            if (center == board.getCell(0, 2) && center == board.getCell(2, 0)) {
                return center;
            }
        }

        return ' ';
    }

    public boolean isTie() {
        if (getWinner() != ' ') {
            return false;
        }

        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                if (board.getCell(row, col) == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isGameOver() {
        return getWinner() != ' ' || isTie();
    }
}