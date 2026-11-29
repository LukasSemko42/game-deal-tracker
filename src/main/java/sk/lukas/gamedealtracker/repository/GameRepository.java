package sk.lukas.gamedealtracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sk.lukas.gamedealtracker.model.Game;

public interface GameRepository extends JpaRepository<Game, Long> {
}