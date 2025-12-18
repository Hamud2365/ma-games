package com.ma.games.catalog.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class RatingEventProducer {
    
    private static final Logger logger = LoggerFactory.getLogger(RatingEventProducer.class);
    private static final String TOPIC = "user-rated-game";
    
    @Autowired
    private KafkaTemplate<String, UserRatedGameEvent> kafkaTemplate;
    
    public void sendRatingEvent(Long userId, Long gameId, Integer rating) {
        UserRatedGameEvent event = new UserRatedGameEvent(userId, gameId, rating);
        
        kafkaTemplate.send(TOPIC, event)
            .whenComplete((result, ex) -> {
                if (ex == null) {
                    logger.info("Sent rating event: userId={}, gameId={}, rating={}", 
                                userId, gameId, rating);
                } else {
                    logger.error("Failed to send rating event: {}", ex.getMessage());
                }
            });
    }
}