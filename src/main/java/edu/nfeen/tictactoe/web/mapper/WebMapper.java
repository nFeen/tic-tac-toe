package edu.nfeen.tictactoe.web.mapper;

import edu.nfeen.tictactoe.domain.model.Board;
import edu.nfeen.tictactoe.domain.model.CurrentGame;
import edu.nfeen.tictactoe.web.model.BoardDto;
import edu.nfeen.tictactoe.web.model.GameDto;

public class WebMapper {
    public GameDto toDto(CurrentGame game) {
        return new GameDto(game.getId(), new BoardDto(game.getBoard().getCells()), game.getCurrentPlayer());
    }
    public CurrentGame toDomain(GameDto dto) {
        return new CurrentGame(dto.getId(), new Board(dto.getBoard().getCells()), dto.getCurrentPlayer());
    }
}
