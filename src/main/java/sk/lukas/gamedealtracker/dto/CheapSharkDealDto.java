package sk.lukas.gamedealtracker.dto;

import java.math.BigDecimal;

public record CheapSharkDealDto(
        String dealID,
        String title,
        String storeID,
        BigDecimal salePrice,
        BigDecimal normalPrice,
        String metacriticScore,
        String thumb
) {
}