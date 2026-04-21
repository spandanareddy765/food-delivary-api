package com.fooddelivary.api.controller;

import com.fooddelivary.api.model.Restaurant;
import com.fooddelivary.api.model.Wishlist;
import com.fooddelivary.api.repository.RestaurantRepository;
import com.fooddelivary.api.repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/wishlist")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"})
public class WishlistController {

    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    // GET /api/wishlist/{userId} - get all wishlisted restaurants
    @GetMapping("/{userId}")
    public ResponseEntity<?> getWishlist(@PathVariable Long userId) {
        List<Wishlist> wishlist = wishlistRepository.findByUserId(userId);
        List<Long> ids = wishlist.stream().map(Wishlist::getRestaurantId).collect(Collectors.toList());
        List<Restaurant> restaurants = restaurantRepository.findAllById(ids);
        return ResponseEntity.ok(restaurants);
    }

    // GET /api/wishlist/{userId}/ids - get only restaurant IDs (for heart icon state)
    @GetMapping("/{userId}/ids")
    public ResponseEntity<?> getWishlistIds(@PathVariable Long userId) {
        List<Wishlist> wishlist = wishlistRepository.findByUserId(userId);
        List<Long> ids = wishlist.stream().map(Wishlist::getRestaurantId).collect(Collectors.toList());
        return ResponseEntity.ok(ids);
    }

    // POST /api/wishlist/{userId}/{restaurantId} - add to wishlist
    @PostMapping("/{userId}/{restaurantId}")
    public ResponseEntity<?> addToWishlist(@PathVariable Long userId, @PathVariable Long restaurantId) {
        if (wishlistRepository.existsByUserIdAndRestaurantId(userId, restaurantId)) {
            return ResponseEntity.ok(Map.of("message", "Already in wishlist"));
        }
        Wishlist w = new Wishlist();
        w.setUserId(userId);
        w.setRestaurantId(restaurantId);
        wishlistRepository.save(w);
        return ResponseEntity.ok(Map.of("message", "Added to wishlist"));
    }

    // DELETE /api/wishlist/{userId}/{restaurantId} - remove from wishlist
    @DeleteMapping("/{userId}/{restaurantId}")
    @Transactional
    public ResponseEntity<?> removeFromWishlist(@PathVariable Long userId, @PathVariable Long restaurantId) {
        wishlistRepository.deleteByUserIdAndRestaurantId(userId, restaurantId);
        return ResponseEntity.ok(Map.of("message", "Removed from wishlist"));
    }
}
