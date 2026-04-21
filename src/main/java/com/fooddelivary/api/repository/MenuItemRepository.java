package com.fooddelivary.api.repository;

import com.fooddelivary.api.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * MenuItemRepository - handles all database operations for MenuItem
 */
@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    /**
     * Get all menu items for a specific restaurant
     * @param restaurantId - the restaurant ID
     * @return list of menu items
     */
    List<MenuItem> findByRestaurantId(Long restaurantId);

    /**
     * Get menu items by category for a restaurant
     * @param restaurantId - the restaurant ID
     * @param category - eg. "Starters", "Main Course"
     * @return list of menu items
     */
    List<MenuItem> findByRestaurantIdAndCategory(Long restaurantId, String category);
}