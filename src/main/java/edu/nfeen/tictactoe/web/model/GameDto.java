package edu.nfeen.tictactoe.web.model;

import java.util.UUID;

public class GameDto {
    private UUID id;
    private BoardDto board;
    private int currentPlayer; // 1 = X (user), 2 = O (computer)

    public GameDto(UUID id, BoardDto board, int currentPlayer) {
        this.id = id;
        this.board = board;
        this.currentPlayer = currentPlayer;
    }

    public UUID getId() {
        return id;
    }
    public BoardDto getBoard() {
        return board;
    }

    public int getCurrentPlayer() { return currentPlayer; }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setBoard(BoardDto board) {
        this.board = board;
    }

    public void setCurrentPlayer(int currentPlayer) { this.currentPlayer = currentPlayer; }
}
