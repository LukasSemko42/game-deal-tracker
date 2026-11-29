package sk.lukas.gamedealtracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sk.lukas.gamedealtracker.model.Game;
import sk.lukas.gamedealtracker.model.GameStatus;

import java.util.List;

public interface GameRepository extends JpaRepository<Game, Long> {
    List<Game> findByStatus(GameStatus status);
}