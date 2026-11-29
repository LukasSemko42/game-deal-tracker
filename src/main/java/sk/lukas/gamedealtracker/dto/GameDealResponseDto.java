package sk.lukas.gamedealtracker.dto;

import java.math.BigDecimal;

public record GameDealResponseDto(
        String title,
        BigDecimal targetPrice,
        BigDecimal currentCheapestPrice,
        boolean isGoodDeal,
        String storeName,
        String dealUrl,
        String metacriticScore,
        String thumb
) {
}