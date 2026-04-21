package com.fooddelivary.api.model;

import jakarta.persistence.*;
import lombok.Data;

/**
 * Restaurant entity - represents a restaurant in the system
 * Maps to the 'restaurants' table in PostgreSQL
 */
@Data
@Entity
@Table(name = "restaurants")
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Restaurant name
    @Column(nullable = false)
    private String name;

    // Type of food - eg. Chinese, Indian, Italian
    @Column(nullable = false)
    private String cuisine;

    // Restaurant address
    @Column(nullable = false)
    private String address;

    // Average delivery time in minutes
    private Integer deliveryTime;

    // Minimum order amount
    private Double minOrder;

    // Restaurant rating out of 5
    private Double rating;

    // Restaurant image URL
    private String imageUrl;

    // Whether restaurant is currently open
    private Boolean isOpen = true;

    // Owner user ID - links restaurant to its owner
    private Long ownerId;
}