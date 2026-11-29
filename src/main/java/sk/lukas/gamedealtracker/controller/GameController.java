package sk.lukas.gamedealtracker.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import sk.lukas.gamedealtracker.dto.GameDealResponseDto;
import sk.lukas.gamedealtracker.model.Game;
import sk.lukas.gamedealtracker.service.GameService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/games")
@Tag(name = "Games", description = "Manage your game backlog and track deals via CheapShark API")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @Operation(summary = "Get all games", description = "Returns a list of all games in the backlog")
    @GetMapping
    public List<Game> getAllGames() {
        return gameService.getAllGames();
    }

    @Operation(summary = "Get a game by ID", description = "Returns a single game by its ID")
    @GetMapping("/{id}")
    public Game getGameById(@PathVariable Long id) {
        return gameService.getGameById(id);
    }

    @Operation(summary = "Add a new game", description = "Adds a new game with a target price to the backlog")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Game addGame(@Valid @RequestBody Game game) {
        return gameService.addGame(game);
    }

    @Operation(summary = "Update a game", description = "Updates the title, target price, or status of an existing game")
    @PutMapping("/{id}")
    public Game updateGame(@PathVariable Long id, @Valid @RequestBody Game game) {
        return gameService.updateGame(id, game);
    }

    @Operation(summary = "Delete a game", description = "Removes a game from the backlog by its ID")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGame(@PathVariable Long id) {
        gameService.deleteGame(id);
    }

    @Operation(
            summary = "Find top 3 deals for a game",
            description = "Fetches exact matches from CheapShark API, prioritized by store (Steam, Epic, GOG) and price"
    )
    @GetMapping("/{id}/deals")
    public List<GameDealResponseDto> getDealsForGame(@PathVariable Long id) {
        return gameService.checkDeal(id);
    }

    @Operation(
            summary = "Find top 3 deals for all wishlisted games",
            description = "Checks CheapShark API for every game in the wishlist and returns top 3 deals per game"
    )
    @GetMapping("/wishlist/deals")
    public Map<String, List<GameDealResponseDto>> getWishlistDeals() {
        return gameService.checkWishlistDeals();
    }
}