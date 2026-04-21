package com.fooddelivary.api.controller;

import com.fooddelivary.api.model.MenuItem;
import com.fooddelivary.api.model.Restaurant;
import com.fooddelivary.api.repository.MenuItemRepository;
import com.fooddelivary.api.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * MenuItemController - handles all menu item related API endpoints
 * Base URL: /api/menu
 */
@RestController
@RequestMapping("/api/menu")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"})
public class MenuItemController {

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    /**
     * Get all menu items for a restaurant
     * GET /api/menu/restaurant/{restaurantId}
     */
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<MenuItem>> getMenuByRestaurant(@PathVariable Long restaurantId) {
        List<MenuItem> items = menuItemRepository.findByRestaurantId(restaurantId);
        return ResponseEntity.ok(items);
    }

    /**
     * Add a new menu item to a restaurant
     * POST /api/menu/{restaurantId}
     */
    @PostMapping("/{restaurantId}")
    public ResponseEntity<?> addMenuItem(@PathVariable Long restaurantId,
                                         @RequestBody MenuItem menuItem) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
        menuItem.setRestaurant(restaurant);
        MenuItem saved = menuItemRepository.save(menuItem);
        return ResponseEntity.ok(saved);
    }

    /**
     * Update a menu item
     * PUT /api/menu/{itemId}
     */
    @PutMapping("/{itemId}")
    public ResponseEntity<?> updateMenuItem(@PathVariable Long itemId,
                                             @RequestBody MenuItem updated) {
        return menuItemRepository.findById(itemId).map(item -> {
            item.setName(updated.getName());
            item.setDescription(updated.getDescription());
            item.setPrice(updated.getPrice());
            item.setCategory(updated.getCategory());
            item.setIsAvailable(updated.getIsAvailable());
            return ResponseEntity.ok(menuItemRepository.save(item));
        }).orElse(ResponseEntity.notFound().build());
    }

    /**
     * Delete a menu item
     * DELETE /api/menu/{itemId}
     */
    @DeleteMapping("/{itemId}")
    public ResponseEntity<?> deleteMenuItem(@PathVariable Long itemId) {
        if (!menuItemRepository.existsById(itemId)) {
            return ResponseEntity.notFound().build();
        }
        menuItemRepository.deleteById(itemId);
        return ResponseEntity.ok().build();
    }
}