package com.ma.games.catalog.controller;

import com.ma.games.catalog.model.Game;
import com.ma.games.catalog.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {
    
    @Autowired
    private GameService gameService;
    
    @GetMapping
    public List<Game> getAllGames() {
        return gameService.getAllGames();
    }
    
    @GetMapping("/{id}")
    public Game getGameById(@PathVariable Long id) {
        return gameService.getGameById(id)
                .orElseThrow(() -> new RuntimeException("Game not found with id: " + id));
    }
    
    @PostMapping
    public Game createGame(@RequestBody Game game) {
        return gameService.saveGame(game);
    }
    
    @PutMapping("/{id}")
    public Game updateGame(@PathVariable Long id, @RequestBody Game gameDetails) {
        Game game = gameService.getGameById(id)
                .orElseThrow(() -> new RuntimeException("Game not found with id: " + id));
        
        game.setTitle(gameDetails.getTitle());
        game.setDescription(gameDetails.getDescription());
        game.setGenres(gameDetails.getGenres());
        game.setPlatforms(gameDetails.getPlatforms());
        game.setDeveloper(gameDetails.getDeveloper());
        game.setPublisher(gameDetails.getPublisher());
        game.setReleaseYear(gameDetails.getReleaseYear());
        
        return gameService.saveGame(game);
    }
    
    @DeleteMapping("/{id}")
    public void deleteGame(@PathVariable Long id) {
        gameService.deleteGame(id);
    }
    
    @GetMapping("/search")
    public List<Game> searchGames(@RequestParam String title) {
        return gameService.searchGamesByTitle(title);
    }
    
    @GetMapping("/genre/{genre}")
    public List<Game> getGamesByGenre(@PathVariable String genre) {
        return gameService.getGamesByGenre(genre);
    }
}