package com.ma.games.catalog.service;

import com.ma.games.catalog.kafka.RatingEventProducer;
import com.ma.games.catalog.model.UserGameCollection;
import com.ma.games.catalog.repository.UserGameCollectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserGameCollectionService {
    
    @Autowired
    private UserGameCollectionRepository collectionRepository;
    
    @Autowired
    private RatingEventProducer ratingEventProducer;
    
    public List<UserGameCollection> getUserCollections(Long userId) {
        return collectionRepository.findByUserId(userId);
    }
    
    public List<UserGameCollection> getUserCollectionsByStatus(Long userId, 
            UserGameCollection.CollectionStatus status) {
        return collectionRepository.findByUserIdAndStatus(userId, status);
    }
    
    @Transactional
    public UserGameCollection addGameToCollection(UserGameCollection collection) {
        return collectionRepository.save(collection);
    }
    
    @Transactional
    public UserGameCollection updateGameRating(Long collectionId, Integer rating) {
        UserGameCollection collection = collectionRepository.findById(collectionId)
                .orElseThrow(() -> new RuntimeException("Collection not found"));
        
        collection.setRating(rating);
        UserGameCollection saved = collectionRepository.save(collection);
        
        // Отправляем событие в Kafka после сохранения
        if (saved.getUser() != null && saved.getGame() != null) {
            ratingEventProducer.sendRatingEvent(
                saved.getUser().getId(), 
                saved.getGame().getId(), 
                rating
            );
        }
        
        return saved;
    }
    
    public void removeFromCollection(Long collectionId) {
        collectionRepository.deleteById(collectionId);
    }
}