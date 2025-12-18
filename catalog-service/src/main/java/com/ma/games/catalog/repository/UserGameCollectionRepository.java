package com.ma.games.catalog.repository;

import com.ma.games.catalog.model.UserGameCollection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserGameCollectionRepository extends JpaRepository<UserGameCollection, Long> {
    List<UserGameCollection> findByUserId(Long userId);
    List<UserGameCollection> findByUserIdAndStatus(Long userId, UserGameCollection.CollectionStatus status);
    boolean existsByUserIdAndGameId(Long userId, Long gameId);
}