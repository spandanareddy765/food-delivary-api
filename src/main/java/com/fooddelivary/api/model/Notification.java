package com.fooddelivary.api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String message;

    private String type = "ORDER";

    private Boolean isRead = false;

    private Long orderId;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
