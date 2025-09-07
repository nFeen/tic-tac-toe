package edu.nfeen.tictactoe.domain.model;

public class Board {
    // 0 = empty, 1 = X (user), 2 = O (computer)
    private int[][] cells;

    public Board() {
        this.cells = new int[3][3];
    }

    public Board(int[][] cells) {
        this.cells = new int[3][3];
        for (int i = 0; i < 3; i++) {
            this.cells[i] = cells[i].clone();
        }
    }

    public int[][] getCells() { return cells; }
    public void setCells(int[][] cells) {
        this.cells = new int[3][3];
        for (int i = 0; i < 3; i++) {
            this.cells[i] = cells[i].clone();
        }
    }

    public int get(int r, int c) { return cells[r][c]; }
    public void set(int r, int c, int v) { cells[r][c] = v; }
}
