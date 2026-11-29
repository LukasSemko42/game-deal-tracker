package sk.lukas.gamedealtracker.service;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import sk.lukas.gamedealtracker.dto.CheapSharkDealDto;

import java.util.List;

@Service
public class CheapSharkService {

    private final RestClient restClient;

    public CheapSharkService() {
        this.restClient = RestClient.builder()
                .baseUrl("https://www.cheapshark.com/api/1.0")
                .defaultHeader("User-Agent", "GameDealTracker/1.0 (student-project)")
                .build();
    }

    public List<CheapSharkDealDto> findDeals(String title) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/deals")
                        .queryParam("title", title)
                        .queryParam("exact", 1)
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }
}