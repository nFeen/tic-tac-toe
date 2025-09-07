package edu.nfeen.tictactoe.datasource.model;

import edu.nfeen.tictactoe.datasource.IntMatrixConverter;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "Board")
public class BoardEntity {
    @Id
    @GeneratedValue
    public UUID id;

    // 0 = empty, 1 = X (user), 2 = O (computer)
    @Convert(converter = IntMatrixConverter.class)
    @Column(name = "cells")
    private int[][] cells;

    public BoardEntity() {
        this.cells = new int[3][3];
    }

    public BoardEntity(int[][] cells) {
        this.cells = new int[3][3];
        for (int i = 0; i < 3; i++) {
            this.cells[i] = cells[i].clone();
        }
    }

    public UUID getId() {
        return id;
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
