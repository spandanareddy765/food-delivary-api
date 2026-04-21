package com.fooddelivary.api.controller;

import com.fooddelivary.api.model.Notification;
import com.fooddelivary.api.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * NotificationController - handles notification CRUD for the bell icon
 * Base URL: /api/notifications
 */
@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"})
public class NotificationController {

    @Autowired
    private NotificationRepository notificationRepository;

    /** GET /api/notifications/{userId} — get all notifications for a user */
    @GetMapping("/{userId}")
    public ResponseEntity<List<Notification>> getNotifications(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationRepository.findByUserIdOrderByCreatedAtDesc(userId));
    }

    /** PATCH /api/notifications/{id}/read — mark a single notification as read */
    @PatchMapping("/{id}/read")
    public ResponseEntity<?> markRead(@PathVariable Long id) {
        return notificationRepository.findById(id).map(n -> {
            n.setIsRead(true);
            notificationRepository.save(n);
            return ResponseEntity.ok((Object) Map.of("message", "Marked as read"));
        }).orElse(ResponseEntity.notFound().build());
    }

    /** PATCH /api/notifications/read-all/{userId} — mark all as read */
    @PatchMapping("/read-all/{userId}")
    public ResponseEntity<?> markAllRead(@PathVariable Long userId) {
        List<Notification> notifications = notificationRepository.findByUserIdAndIsRead(userId, false);
        notifications.forEach(n -> n.setIsRead(true));
        notificationRepository.saveAll(notifications);
        return ResponseEntity.ok(Map.of("message", "All marked as read"));
    }

    /** DELETE /api/notifications/{userId}/clear — delete all notifications for user */
    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<?> clearAll(@PathVariable Long userId) {
        List<Notification> notifications = notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
        notificationRepository.deleteAll(notifications);
        return ResponseEntity.ok(Map.of("message", "All notifications cleared"));
    }
}
