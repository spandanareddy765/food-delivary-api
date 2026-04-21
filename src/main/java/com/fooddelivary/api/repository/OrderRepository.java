package com.fooddelivary.api.repository;

import com.fooddelivary.api.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * OrderRepository - handles all database operations for Order
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    /**
     * Get all orders for a specific user
     * @param userId - the user ID
     * @return list of orders
     */
    List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);

    List<Order> findByRestaurantIdOrderByCreatedAtDesc(Long restaurantId);
}