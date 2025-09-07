package edu.nfeen.tictactoe.domain.service;

import edu.nfeen.tictactoe.datasource.mapper.DatasourceMapper;
import edu.nfeen.tictactoe.datasource.model.GameEntity;
import edu.nfeen.tictactoe.datasource.repository.GameRepository;
import edu.nfeen.tictactoe.domain.model.CurrentGame;

import java.util.Optional;
import java.util.UUID;

public class GameServiceImpl implements GameService {
    private final GameRepository repository;
    private final DatasourceMapper mapper;

    public GameServiceImpl(GameRepository repository, DatasourceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<GameEntity> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public void saveToRepository(GameEntity gameEntity) {
        repository.save(gameEntity);
    }

    @Override
    public CurrentGame nextComputerMove(CurrentGame game) {
        int[][] board = game.getBoard().getCells();
        int[] bestMove = findBestMove(board);
        if (bestMove != null) {
            board[bestMove[0]][bestMove[1]] = 2; // computer = O
            game.setCurrentPlayer(1);
        }
        repository.save(mapper.toEntity(game));
        return game;
    }

    @Override
    public void gameValidated(CurrentGame previous, CurrentGame updated) {
        if (previous == null) return;
        int[][] before = previous.getBoard().getCells();
        int[][] after = updated.getBoard().getCells();
        // User (1) can change at most one empty cell to 1; all previous non-zero cells must match
        int changes = 0;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (before[r][c] != 0 && before[r][c] != after[r][c]) {
                    throw new IllegalArgumentException("Previous moves cannot be altered");
                }
                if (before[r][c] == 0 && after[r][c] != 0) {
                    if (after[r][c] != 1) {
                        throw new IllegalArgumentException("User move must place value 1");
                    }
                    changes++;
                }
            }
        }
        if (changes != 1) {
            throw new IllegalArgumentException("Exactly one new user move is required");
        }
    }

    @Override
    public boolean isGameOver(CurrentGame game) {
        int winner = evaluate(game.getBoard().getCells());
        if (winner != 0) return true;
        for (int[] row : game.getBoard().getCells()) {
            for (int cell : row) {
                if (cell == 0) return false;
            }
        }
        return true;
    }

    private int evaluate(int[][] b) {
        for (int i = 0; i < 3; i++) {
            if (b[i][0] == b[i][1] && b[i][1] == b[i][2] && b[i][0] != 0) return b[i][0];
            if (b[0][i] == b[1][i] && b[1][i] == b[2][i] && b[0][i] != 0) return b[0][i];
        }
        if (b[0][0] == b[1][1] && b[1][1] == b[2][2] && b[0][0] != 0) return b[0][0];
        if (b[0][2] == b[1][1] && b[1][1] == b[2][0] && b[0][2] != 0) return b[0][2];
        return 0;
    }

    private boolean movesLeft(int[][] b) {
        for (int[] row : b) for (int v : row) if (v == 0) return true;
        return false;
    }

    private int minimax(int[][] b, int depth, boolean isMax) {
        int scoreWinner = evaluate(b);
        if (scoreWinner == 2) return 10 - depth;
        if (scoreWinner == 1) return depth - 10;
        if (!movesLeft(b)) return 0;

        if (isMax) {
            int best = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (b[i][j] == 0) {
                        b[i][j] = 2;
                        best = Math.max(best, minimax(b, depth + 1, false));
                        b[i][j] = 0;
                    }
                }
            }
            return best;
        } else {
            int best = Integer.MAX_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (b[i][j] == 0) {
                        b[i][j] = 1;
                        best = Math.min(best, minimax(b, depth + 1, true));
                        b[i][j] = 0;
                    }
                }
            }
            return best;
        }
    }

    private int[] findBestMove(int[][] b) {
        int bestVal = Integer.MIN_VALUE;
        int[] bestMove = null;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (b[i][j] == 0) {
                    b[i][j] = 2;
                    int moveVal = minimax(b, 0, false);
                    b[i][j] = 0;
                    if (moveVal > bestVal) {
                        bestVal = moveVal;
                        bestMove = new int[]{i, j};
                    }
                }
            }
        }
        return bestMove;
    }
}
