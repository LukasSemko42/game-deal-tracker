package sk.lukas.gamedealtracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class GameDealTrackerApplication {
    public static void main(String[] args) {
        SpringApplication.run(GameDealTrackerApplication.class, args);
    }
}