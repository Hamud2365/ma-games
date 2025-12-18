package com.ma.games.recommendation.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {
    
    @GetMapping("/test")
    public List<Long> getTestRecommendations() {
        // Заглушка: возвращаем тестовые ID игр
        return Arrays.asList(1L, 2L, 3L, 4L, 5L);
    }
}