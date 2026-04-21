package com.fooddelivary.api.repository;

import com.fooddelivary.api.model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * RestaurantRepository - handles all database operations for Restaurant
 * Spring Data JPA provides built-in CRUD methods automatically
 */
@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    /**
     * Find restaurants by cuisine type
     * @param cuisine - eg. "Indian", "Chinese"
     * @return list of matching restaurants
     */
    List<Restaurant> findByCuisine(String cuisine);

    /**
     * Find all open restaurants
     * @param isOpen - true to get open restaurants
     * @return list of open restaurants
     */
    List<Restaurant> findByIsOpen(Boolean isOpen);

    /**
     * Search restaurants by name (case insensitive)
     * @param name - search keyword
     * @return list of matching restaurants
     */
    List<Restaurant> findByNameContainingIgnoreCase(String name);

    /**
     * Find all restaurants owned by a specific user
     * @param ownerId - the owner's user ID
     * @return list of their restaurants
     */
    List<Restaurant> findByOwnerId(Long ownerId);
}