package sk.lukas.gamedealtracker.dto;

import java.math.BigDecimal;

public record CheapSharkDealDto(
        String title,
        String dealID,
        String storeID,
        BigDecimal salePrice,
        BigDecimal normalPrice,
        BigDecimal savings,
        String metacriticScore,
        String thumb
) {
}