package com.fooddelivary.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

/**
 * OrderItem entity - represents a single item in an order
 * Maps to the 'order_items' table in PostgreSQL
 */
@Data
@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // JsonIgnore prevents circular reference Order → OrderItem → Order
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    // The menu item ordered
    @ManyToOne
    @JoinColumn(name = "menu_item_id", nullable = false)
    private MenuItem menuItem;

    // Quantity ordered
    @Column(nullable = false)
    private Integer quantity;

    // Price at time of order
    @Column(nullable = false)
    private Double price;
}