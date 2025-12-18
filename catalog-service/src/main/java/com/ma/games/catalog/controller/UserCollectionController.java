package com.ma.games.catalog.controller;

import com.ma.games.catalog.model.UserGameCollection;
import com.ma.games.catalog.service.UserGameCollectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/collection")
public class UserCollectionController {
    
    @Autowired
    private UserGameCollectionService collectionService;
    
    @GetMapping
    public List<UserGameCollection> getUserCollection(@PathVariable Long userId) {
        return collectionService.getUserCollections(userId);
    }
    
    @GetMapping("/status/{status}")
    public List<UserGameCollection> getCollectionByStatus(
            @PathVariable Long userId,
            @PathVariable String status) {
        UserGameCollection.CollectionStatus collectionStatus = 
            UserGameCollection.CollectionStatus.valueOf(status.toUpperCase());
        return collectionService.getUserCollectionsByStatus(userId, collectionStatus);
    }
    
    @PostMapping
    public UserGameCollection addToCollection(
            @PathVariable Long userId,
            @RequestBody UserGameCollection collection) {
        // Здесь должен быть user из базы, для простоты пока используем переданный
        return collectionService.addGameToCollection(collection);
    }
    
    @PutMapping("/{collectionId}/rating")
    public UserGameCollection updateRating(
            @PathVariable Long userId,
            @PathVariable Long collectionId,
            @RequestParam Integer rating) {
        return collectionService.updateGameRating(collectionId, rating);
    }
    
    @DeleteMapping("/{collectionId}")
    public void removeFromCollection(
            @PathVariable Long userId,
            @PathVariable Long collectionId) {
        collectionService.removeFromCollection(collectionId);
    }
}