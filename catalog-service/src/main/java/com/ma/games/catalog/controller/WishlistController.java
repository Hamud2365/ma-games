package com.ma.games.catalog.controller;

import com.ma.games.catalog.model.Wishlist;
import com.ma.games.catalog.service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/wishlist")
public class WishlistController {
    
    @Autowired
    private WishlistService wishlistService;
    
    @GetMapping
    public List<Wishlist> getUserWishlist(@PathVariable Long userId) {
        return wishlistService.getUserWishlist(userId);
    }
    
    @PostMapping
    public Wishlist addToWishlist(
            @PathVariable Long userId,
            @RequestBody Wishlist wishlist) {
        return wishlistService.addToWishlist(wishlist);
    }
    
    @DeleteMapping("/{wishlistId}")
    public void removeFromWishlist(
            @PathVariable Long userId,
            @PathVariable Long wishlistId) {
        wishlistService.removeFromWishlist(wishlistId);
    }
    
    @GetMapping("/check/{gameId}")
    public boolean checkGameInWishlist(
            @PathVariable Long userId,
            @PathVariable Long gameId) {
        return wishlistService.isGameInWishlist(userId, gameId);
    }
}