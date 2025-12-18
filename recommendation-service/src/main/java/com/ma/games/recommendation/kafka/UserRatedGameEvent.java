package com.ma.games.recommendation.kafka;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserRatedGameEvent {
    private Long userId;
    private Long gameId;
    private Integer rating; // от 1 до 5
    private LocalDateTime ratedAt;
}