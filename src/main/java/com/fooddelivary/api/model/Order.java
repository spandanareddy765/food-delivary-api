package com.fooddelivary.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Order entity - represents a food order placed by a user
 * Maps to the 'orders' table in PostgreSQL
 */
@Data
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // User who placed the order
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Restaurant from which order was placed
    @ManyToOne
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

    // Delivery address
    @Column(nullable = false)
    private String deliveryAddress;

    // Total order amount
    @Column(nullable = false)
    private Double totalAmount;

    // Payment method - CASH, ONLINE, WALLET
    private String paymentMethod;

    // Order status - PENDING, CONFIRMED, PREPARING, OUT_FOR_DELIVERY, DELIVERED
    private String status = "PENDING";

    // Order items - JsonIgnore prevents lazy loading serialization issues
    @JsonIgnore
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> orderItems = new ArrayList<>();

    // When order was placed
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}