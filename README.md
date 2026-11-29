# Game Deal & Backlog Tracker

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?logo=springboot&logoColor=white)
![Database](https://img.shields.io/badge/H2-File%20Persistence-blue)
[![Latest Release](https://img.shields.io/github/v/release/LukasSemko42/game-deal-tracker?label=Download%20Windows%20.exe&color=brightgreen)](https://github.com/LukasSemko42/game-deal-tracker/releases/latest)

A full-stack Spring Boot application for managing a PC game wishlist and tracking the best game deals in real time using the **CheapShark API**.

![Game Deal Tracker UI](docs/ui.png)

## Features

- **Wishlist Management (CRUD):** Add games with a target price, edit titles or target prices inline, and remove games from the list.
- **CheapShark API Integration:** Fetches exact title matches (`exact=1`) and returns the **top 3 deals** per game.
- **Smart Store Prioritization:** Automatically ranks offers by preferred storefronts (**Steam → Epic Games → GOG → Other**) and lowest price.
- **Deal Insights & Discounts:** Highlights deals below your target price, displays original vs. sale prices with discount percentage badges, Metacritic scores, game thumbnails, and direct store redirect links.
- **Bulk Wishlist Check & Summary Banner:** Scan all wishlisted games with a single click—good deals are sorted to the top with a summary banner.
- **API Response Caching:** Uses Spring Cache (`@Cacheable`) to cache deal lookups in memory for instant repeat queries and reduced external API load.
- **Persistent Local Storage:** Uses a file-based H2 database stored in the user's home directory (`~/.game-deal-tracker/gamedealdb`) so your wishlist persists across restarts and works consistently from both `.exe` and source.
- **Standalone Windows Executable:** Packaged with `jpackage` (bundled JRE, no Java required) with automatic browser launch on startup.
- **Web UI & Swagger Docs:** Built-in responsive dark-mode frontend and interactive OpenAPI (Swagger) documentation.

## Tech Stack

- **Backend:** Java, Spring Boot, Spring Web (`RestClient`), Spring Data JPA, Spring Cache, Jakarta Validation
- **Database:** H2 Database (file-based persistence)
- **API Documentation:** Springdoc OpenAPI (Swagger UI)
- **Frontend:** Vanilla HTML, CSS, JavaScript
- **Packaging:** `jpackage` (standalone Windows app image)
- **External API:** [CheapShark API](https://apidocs.cheapshark.com/)

## How to Run

### Option 1: Standalone Windows App (Recommended – No Java Required)
1. Download **`GameDealTracker-v1.0.0-windows-x64.zip`** from the [**Releases**](https://github.com/LukasSemko42/game-deal-tracker/releases/latest) page.
2. Extract the archive and double-click **`GameDealTracker.exe`**.
3. Your browser opens automatically at `http://localhost:8080`. Close the console window to stop the server.

### Option 2: Run from Source (Requires Java 17+ / 21+)
- **Windows (one-click):** Double-click `start-tracker.bat` *(automatically builds the JAR on first run)*.
- **Command line:**
  ```bash
  ./mvnw clean package -DskipTests
  java -jar target/game-deal-tracker-0.0.1-SNAPSHOT.jar
