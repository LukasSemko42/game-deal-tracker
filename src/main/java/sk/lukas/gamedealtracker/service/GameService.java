package sk.lukas.gamedealtracker.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import sk.lukas.gamedealtracker.model.Game;
import sk.lukas.gamedealtracker.repository.GameRepository;

import java.util.List;

@Service
public class GameService {
    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    public Game getGameById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Game with ID: " + id + " does not exist"));
    }

    public Game addGame(Game game) {
        return gameRepository.save(game);
    }

    public Game updateGame(Long id, Game updatedGame) {
        Game existingGame = getGameById(id); // ak neexistuje vyhodi 404

        existingGame.setTitle(updatedGame.getTitle());
        existingGame.setTargetPrice(updatedGame.getTargetPrice());
        if (updatedGame.getStatus() != null) {
            existingGame.setStatus(updatedGame.getStatus());
        }

        return gameRepository.save(existingGame);
    }

    public void deleteGame(Long id) {
        Game existingGame = getGameById(id); //overim ci existuje
        gameRepository.delete(existingGame);
    }
}
