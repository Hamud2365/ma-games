package com.ma.games.catalog.service;

import com.ma.games.catalog.model.Wishlist;
import com.ma.games.catalog.repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WishlistService {
    
    @Autowired
    private WishlistRepository wishlistRepository;
    
    public List<Wishlist> getUserWishlist(Long userId) {
        return wishlistRepository.findByUserId(userId);
    }
    
    public Wishlist addToWishlist(Wishlist wishlist) {
        return wishlistRepository.save(wishlist);
    }
    
    public void removeFromWishlist(Long wishlistId) {
        wishlistRepository.deleteById(wishlistId);
    }
    
    public boolean isGameInWishlist(Long userId, Long gameId) {
        return wishlistRepository.existsByUserIdAndGameId(userId, gameId);
    }
}