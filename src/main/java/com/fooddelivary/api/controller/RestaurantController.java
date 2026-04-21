package com.fooddelivary.api.controller;

import com.fooddelivary.api.model.Restaurant;
import com.fooddelivary.api.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * RestaurantController - handles all restaurant related API endpoints
 * Base URL: /api/restaurants
 */
@RestController
@RequestMapping("/api/restaurants")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"})
public class RestaurantController {

    @Autowired
    private RestaurantRepository restaurantRepository;

    /**
     * Get paginated restaurants
     * GET /api/restaurants?page=0&size=12
     * @param page - page number (starts at 0)
     * @param size - number of restaurants per page
     * @return paginated restaurant data with total count
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllRestaurants(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {

        // Create pageable object with page number and size
        Pageable pageable = PageRequest.of(page, size);
        Page<Restaurant> restaurantPage = restaurantRepository.findAll(pageable);

        // Build response with pagination info
        Map<String, Object> response = new HashMap<>();
        response.put("restaurants", restaurantPage.getContent());
        response.put("currentPage", restaurantPage.getNumber());
        response.put("totalPages", restaurantPage.getTotalPages());
        response.put("totalItems", restaurantPage.getTotalElements());
        response.put("hasNext", restaurantPage.hasNext());
        response.put("hasPrevious", restaurantPage.hasPrevious());

        return ResponseEntity.ok(response);
    }

    /**
     * Get single restaurant by ID
     * GET /api/restaurants/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> getRestaurantById(@PathVariable Long id) {
        return restaurantRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Search restaurants by name
     * GET /api/restaurants/search?name=pizza
     */
    @GetMapping("/search")
    public ResponseEntity<List<Restaurant>> searchRestaurants(@RequestParam String name) {
        List<Restaurant> restaurants = restaurantRepository.findByNameContainingIgnoreCase(name);
        return ResponseEntity.ok(restaurants);
    }

    /**
     * Add a new restaurant
     * POST /api/restaurants
     */
    @PostMapping
    public ResponseEntity<Restaurant> addRestaurant(@RequestBody Restaurant restaurant) {
        Restaurant saved = restaurantRepository.save(restaurant);
        return ResponseEntity.ok(saved);
    }

    /**
     * Get all restaurants owned by a specific user
     * GET /api/restaurants/owner/{ownerId}
     */
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Restaurant>> getRestaurantsByOwner(@PathVariable Long ownerId) {
        List<Restaurant> restaurants = restaurantRepository.findByOwnerId(ownerId);
        return ResponseEntity.ok(restaurants);
    }

    /**
     * Update restaurant details
     * PUT /api/restaurants/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Restaurant> updateRestaurant(@PathVariable Long id,
                                                        @RequestBody Restaurant updated) {
        return restaurantRepository.findById(id).map(restaurant -> {
            restaurant.setName(updated.getName());
            restaurant.setCuisine(updated.getCuisine());
            restaurant.setAddress(updated.getAddress());
            restaurant.setDeliveryTime(updated.getDeliveryTime());
            restaurant.setMinOrder(updated.getMinOrder());
            restaurant.setImageUrl(updated.getImageUrl());
            return ResponseEntity.ok(restaurantRepository.save(restaurant));
        }).orElse(ResponseEntity.notFound().build());
    }

    /**
     * Toggle restaurant open/closed status
     * PATCH /api/restaurants/{id}/toggle
     */
    @PatchMapping("/{id}/toggle")
    public ResponseEntity<Restaurant> toggleOpen(@PathVariable Long id) {
        return restaurantRepository.findById(id).map(restaurant -> {
            boolean current = Boolean.TRUE.equals(restaurant.getIsOpen());
            restaurant.setIsOpen(!current);
            return ResponseEntity.ok(restaurantRepository.save(restaurant));
        }).orElse(ResponseEntity.notFound().build());
    }
}
