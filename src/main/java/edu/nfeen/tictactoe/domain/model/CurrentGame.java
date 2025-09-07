package edu.nfeen.tictactoe.domain.model;

import java.util.UUID;

public class CurrentGame {
    private UUID id;
    private Board board;
    private int currentPlayer; // 1 = X (user), 2 = O (computer)

    public CurrentGame(UUID id, Board board, int currentPlayer) {
        this.id = id;
        this.board = board;
        this.currentPlayer = currentPlayer;
    }

    public UUID getId() {
        return id;
    }
    public Board getBoard() {
        return board;
    }

    public int getCurrentPlayer() { return currentPlayer; }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public void setCurrentPlayer(int currentPlayer) { this.currentPlayer = currentPlayer; }
}

