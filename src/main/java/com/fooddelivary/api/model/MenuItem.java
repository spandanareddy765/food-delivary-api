package com.fooddelivary.api.model;

import jakarta.persistence.*;
import lombok.Data;

/**
 * MenuItem entity - represents a food item in a restaurant's menu
 * Maps to the 'menu_items' table in PostgreSQL
 */
@Data
@Entity
@Table(name = "menu_items")
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Name of the food item
    @Column(nullable = false)
    private String name;

    // Description of the food item
    private String description;

    // Price of the food item
    @Column(nullable = false)
    private Double price;

    // Category - eg. Starters, Main Course, Drinks
    private String category;

    // Food image URL
    private String imageUrl;

    // Whether item is available
    private Boolean isAvailable = true;

    // Which restaurant this item belongs to
    @ManyToOne
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;
}