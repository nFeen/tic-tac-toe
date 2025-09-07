package edu.nfeen.tictactoe.datasource.model;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "GameEntity")
public class GameEntity {

    @Id
    private UUID id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "board_id", referencedColumnName = "id")
    private BoardEntity board;

    @Column(name = "current_player")
    private int currentPlayer;

    public GameEntity() {}

    public GameEntity(UUID id, BoardEntity board, int currentPlayer) {
        this.id = id;
        this.board = board;
        this.currentPlayer = currentPlayer;
    }

    public BoardEntity getBoard() {
        return board;
    }

    public int getCurrentPlayer() { return currentPlayer; }

    public UUID getId() { return id; }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setBoard(BoardEntity board) {
        this.board = board;
    }

    public void setCurrentPlayer(int currentPlayer) { this.currentPlayer = currentPlayer; }
}

