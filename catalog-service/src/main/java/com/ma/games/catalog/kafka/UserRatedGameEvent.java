package com.ma.games.catalog.kafka;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserRatedGameEvent {
    private Long userId;
    private Long gameId;
    private Integer rating; // от 1 до 5
    private LocalDateTime ratedAt;
    
    public UserRatedGameEvent() {
        this.ratedAt = LocalDateTime.now();
    }
    
    public UserRatedGameEvent(Long userId, Long gameId, Integer rating) {
        this.userId = userId;
        this.gameId = gameId;
        this.rating = rating;
        this.ratedAt = LocalDateTime.now();
    }
}