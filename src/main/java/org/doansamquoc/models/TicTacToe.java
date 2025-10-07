package org.doansamquoc.models;

public class TicTacToe {
    private final int SIZE;
    private final int WIN_CONDITION;
    private final int[][] board;

    public TicTacToe(int size, int winCondition) {
        SIZE = size;
        WIN_CONDITION = winCondition;
        this.board = new int[SIZE][SIZE];
    }

    public void reset() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = 0;
            }
        }
    }

    public boolean makeMove(int index, boolean xTurn) {
        int row = index / SIZE;
        int col = index % SIZE;

        if (board[row][col] == 0) {
            board[row][col] = xTurn ? 1 : 2;
            return true;
        }

        return false;
    }

    public int checkWinner() {
        int[][] directions = {{0, 1}, {1, 0}, {1, 1}, {-1, 1}};

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                int player = board[i][j];
                if (player == 0) continue;

                for (int[] dir : directions) {
                    int dx = dir[0];
                    int dy = dir[1];
                    int count = 1;

                    int x = i + dx;
                    int y = j + dy;

                    while (x >= 0 && x < SIZE && y >= 0 && y < SIZE && board[x][y] == player) {
                        count++;
                        if (count == WIN_CONDITION) {
                            return player;
                        }
                        x += dx;
                        y += dy;
                    }
                }
            }
        }

        boolean full = true;
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == 0) {
                    full = false;
                    break;
                }
            }
        }
        if (full) return -1;

        return 0;
    }

}
