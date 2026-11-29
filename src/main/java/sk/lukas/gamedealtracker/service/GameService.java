package sk.lukas.gamedealtracker.service;

import sk.lukas.gamedealtracker.model.GameStatus;

import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import sk.lukas.gamedealtracker.dto.CheapSharkDealDto;
import sk.lukas.gamedealtracker.dto.GameDealResponseDto;
import sk.lukas.gamedealtracker.model.Game;
import sk.lukas.gamedealtracker.repository.GameRepository;

import java.util.Comparator;
import java.util.List;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final CheapSharkService cheapSharkService;

    public GameService(GameRepository gameRepository, CheapSharkService cheapSharkService) {
        this.gameRepository = gameRepository;
        this.cheapSharkService = cheapSharkService;
    }

    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    public Game getGameById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Hra s ID " + id + " neexistuje"));
    }

    public Game addGame(Game game) {
        return gameRepository.save(game);
    }

    public Game updateGame(Long id, Game updatedGame) {
        Game existingGame = getGameById(id);

        existingGame.setTitle(updatedGame.getTitle());
        existingGame.setTargetPrice(updatedGame.getTargetPrice());
        if (updatedGame.getStatus() != null) {
            existingGame.setStatus(updatedGame.getStatus());
        }

        return gameRepository.save(existingGame);
    }

    public void deleteGame(Long id) {
        Game existingGame = getGameById(id);
        gameRepository.delete(existingGame);
    }

    public List<GameDealResponseDto> checkDeal(Long id) {
        Game game = getGameById(id);
        List<CheapSharkDealDto> deals = cheapSharkService.findDeals(game.getTitle());

        if (deals == null || deals.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "No deals found for game: " + game.getTitle());
        }

        return mapTopDeals(game, deals);
    }

    public Map<String, List<GameDealResponseDto>> checkWishlistDeals() {
        List<Game> wishlistGames = gameRepository.findByStatus(GameStatus.WANT_TO_BUY);
        Map<String, List<GameDealResponseDto>> result = new LinkedHashMap<>();

        for (Game game : wishlistGames) {
            List<CheapSharkDealDto> deals = cheapSharkService.findDeals(game.getTitle());
            if (deals == null || deals.isEmpty()) {
                result.put(game.getTitle(), List.of());
            } else {
                result.put(game.getTitle(), mapTopDeals(game, deals));
            }
        }

        return result;
    }

    private List<GameDealResponseDto> mapTopDeals(Game game, List<CheapSharkDealDto> deals) {
        return deals.stream()
                .sorted(Comparator.comparingInt((CheapSharkDealDto d) -> getStorePriority(d.storeID()))
                        .thenComparing(CheapSharkDealDto::salePrice))
                .limit(3)
                .map(deal -> {
                    boolean isGoodDeal = deal.salePrice().compareTo(game.getTargetPrice()) <= 0;
                    int discountPercent = deal.savings() != null
                            ? deal.savings().setScale(0, RoundingMode.HALF_UP).intValue()
                            : 0;
                    String dealUrl = "https://www.cheapshark.com/redirect?dealID=" + deal.dealID();
                    String metacritic = (deal.metacriticScore() == null || deal.metacriticScore().equals("0"))
                            ? "N/A"
                            : deal.metacriticScore();

                    return new GameDealResponseDto(
                            game.getTitle(),
                            game.getTargetPrice(),
                            deal.salePrice(),
                            deal.normalPrice(),
                            discountPercent,
                            isGoodDeal,
                            getStoreName(deal.storeID()),
                            dealUrl,
                            metacritic,
                            deal.thumb()
                    );
                })
                .toList();
    }

    private int getStorePriority(String storeId) {
        return switch (storeId) {
            case "1" -> 1;  // Steam
            case "25" -> 2; // Epic Games Store
            case "7" -> 3;  // GOG
            default -> 4;   // Less known stores
        };
    }

    private String getStoreName(String storeId) {
        return switch (storeId) {
            case "1" -> "Steam";
            case "25" -> "Epic Games Store";
            case "7" -> "GOG";
            default -> "Other (Store ID: " + storeId + ")";
        };
    }
}