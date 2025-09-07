package edu.nfeen.tictactoe.datasource.mapper;

import edu.nfeen.tictactoe.datasource.model.BoardEntity;
import edu.nfeen.tictactoe.datasource.model.GameEntity;
import edu.nfeen.tictactoe.domain.model.Board;
import edu.nfeen.tictactoe.domain.model.CurrentGame;

public class DatasourceMapper {
    public GameEntity toEntity(CurrentGame game) {
        return new GameEntity(game.getId(), new BoardEntity(game.getBoard().getCells()), game.getCurrentPlayer());
    }

    public CurrentGame toDomain(GameEntity entity) {
        return new CurrentGame(entity.getId(), new Board(entity.getBoard().getCells()), entity.getCurrentPlayer());
    }
}
