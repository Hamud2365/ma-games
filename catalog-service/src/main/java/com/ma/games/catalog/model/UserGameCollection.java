package com.ma.games.catalog.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "user_game_collections")
@Data
public class UserGameCollection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "game_id", nullable = false)
    private Game game;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CollectionStatus status; // ПРОЙДЕНА, В ПЛАНАХ, БРОШЕНА
    
    private Integer rating; // 1-5
    
    public enum CollectionStatus {
        PLAYED, PLANNED, DROPPED
    }
}