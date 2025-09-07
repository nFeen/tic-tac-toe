package edu.nfeen.tictactoe.web.controller;

import edu.nfeen.tictactoe.datasource.mapper.DatasourceMapper;
import edu.nfeen.tictactoe.datasource.model.GameEntity;
import edu.nfeen.tictactoe.domain.model.Board;
import edu.nfeen.tictactoe.domain.model.CurrentGame;
import edu.nfeen.tictactoe.domain.service.GameService;
import edu.nfeen.tictactoe.web.mapper.WebMapper;
import edu.nfeen.tictactoe.web.model.GameDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/game")
public class GameController {
    private final GameService service;
    private final WebMapper webMapper;
    private final DatasourceMapper datasourceMapper;

    public GameController(GameService service, WebMapper webMapper, DatasourceMapper datasourceMapper) {
        this.service = service;
        this.webMapper = webMapper;
        this.datasourceMapper = datasourceMapper;
    }

    @PostMapping("/{id}")
    public ResponseEntity<?> play(@PathVariable("id") UUID id, @RequestBody GameDto updatedDto) {
        try {
            Optional<GameEntity> stored = service.findById(id);
            CurrentGame previous = stored.map(datasourceMapper::toDomain).orElse(null);
            CurrentGame updated = webMapper.toDomain(updatedDto);
            if (previous == null) {
                service.gameValidated(new CurrentGame(id, new Board(), 1), updated);
            } else {
                service.gameValidated(previous, updated);
            }
            if (service.isGameOver(updated)) {
                service.saveToRepository(datasourceMapper.toEntity(updated));
                return ResponseEntity.ok(webMapper.toDto(updated));
            }
            CurrentGame afterComputer = service.nextComputerMove(updated);
            return ResponseEntity.ok(webMapper.toDto(afterComputer));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unexpected error");
        }
    }
}
