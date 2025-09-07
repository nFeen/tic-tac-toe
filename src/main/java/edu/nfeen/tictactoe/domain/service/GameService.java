package edu.nfeen.tictactoe.domain.service;

import edu.nfeen.tictactoe.datasource.model.GameEntity;
import edu.nfeen.tictactoe.domain.model.Board;
import edu.nfeen.tictactoe.domain.model.CurrentGame;

import java.util.Optional;
import java.util.UUID;

public interface GameService {
    CurrentGame nextComputerMove(CurrentGame game);
    void gameValidated(CurrentGame previous, CurrentGame updated);
    boolean isGameOver(CurrentGame game);

    void saveToRepository(GameEntity gameEntity);
    Optional<GameEntity> findById(UUID id);
}

