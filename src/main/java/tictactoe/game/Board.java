package tictactoe.game;

public class Board {
    public static final int SIZE = 3;
    private final char[][] cells = new char[SIZE][SIZE];

    public Board() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                cells[row][col] = ' ';
            }
        }
    }

    public char getCell(int row, int col) {
        return cells[row][col];
    }

    public boolean placeMark(int row, int col, char mark) {
        if (mark != 'X' && mark != 'O') {
            return false;
        }
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
            return false;
        }
        if (cells[row][col] != ' ') {
            return false;
        }

        cells[row][col] = mark;
        return true;
    }

    //  copy of the grid for strategies and observers
    public char[][] getGridCopy() {
        char[][] copy = new char[SIZE][SIZE];
        for (int r = 0; r < SIZE; r++) {
            System.arraycopy(cells[r], 0, copy[r], 0, SIZE);
        }
        return copy;
    }
}