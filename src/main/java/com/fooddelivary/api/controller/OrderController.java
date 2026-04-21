package com.fooddelivary.api.controller;

import com.fooddelivary.api.model.*;
import com.fooddelivary.api.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * OrderController - handles all order related API endpoints
 * Base URL: /api/orders
 */
@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"})
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    /**
     * Place a new order
     * POST /api/orders
     */
    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody Map<String, Object> orderRequest) {
        try {
            Long userId = Long.valueOf(orderRequest.get("userId").toString());
            Long restaurantId = Long.valueOf(orderRequest.get("restaurantId").toString());

            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            Restaurant restaurant = restaurantRepository.findById(restaurantId)
                    .orElseThrow(() -> new RuntimeException("Restaurant not found"));

            Order order = new Order();
            order.setUser(user);
            order.setRestaurant(restaurant);
            order.setDeliveryAddress(orderRequest.get("deliveryAddress").toString());
            order.setTotalAmount(Double.valueOf(orderRequest.get("totalAmount").toString()));
            order.setPaymentMethod(orderRequest.get("paymentMethod").toString());
            order.setStatus("CONFIRMED");

            Order savedOrder = orderRepository.save(order);

            List<Map<String, Object>> items = (List<Map<String, Object>>) orderRequest.get("orderItems");
            for (Map<String, Object> itemData : items) {
                Long menuItemId = Long.valueOf(itemData.get("menuItemId").toString());
                MenuItem menuItem = menuItemRepository.findById(menuItemId)
                        .orElseThrow(() -> new RuntimeException("Menu item not found"));

                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(savedOrder);
                orderItem.setMenuItem(menuItem);
                orderItem.setQuantity(Integer.valueOf(itemData.get("quantity").toString()));
                orderItem.setPrice(Double.valueOf(itemData.get("price").toString()));

                savedOrder.getOrderItems().add(orderItem);
            }

            orderRepository.save(savedOrder);

            // Notify user about order confirmation
            Notification notification = new Notification();
            notification.setUserId(userId);
            notification.setTitle("Order Confirmed");
            notification.setMessage("Order #" + savedOrder.getId() + " confirmed from " + restaurant.getName() + "! 🎉");
            notification.setType("ORDER");
            notification.setOrderId(savedOrder.getId());
            notificationRepository.save(notification);

            return ResponseEntity.ok(Map.of(
                    "id", savedOrder.getId(),
                    "status", savedOrder.getStatus(),
                    "message", "Order placed successfully!"
            ));

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Get order by ID for tracking — includes items for reorder
     * GET /api/orders/{id}
     */
    @Transactional
    @GetMapping("/{id}")
    public ResponseEntity<?> getOrder(@PathVariable Long id) {
        return orderRepository.findById(id)
                .map(order -> {
                    Map<String, Object> orderMap = new HashMap<>();
                    orderMap.put("id", order.getId());
                    orderMap.put("status", order.getStatus());
                    orderMap.put("deliveryAddress", order.getDeliveryAddress());
                    orderMap.put("totalAmount", order.getTotalAmount());
                    orderMap.put("paymentMethod", order.getPaymentMethod());
                    orderMap.put("restaurantName", order.getRestaurant().getName());
                    orderMap.put("restaurantId", order.getRestaurant().getId());
                    orderMap.put("createdAt", order.getCreatedAt().toString());

                    List<Map<String, Object>> items = new ArrayList<>();
                    for (OrderItem item : order.getOrderItems()) {
                        Map<String, Object> itemMap = new HashMap<>();
                        itemMap.put("menuItemId", item.getMenuItem().getId());
                        itemMap.put("name", item.getMenuItem().getName());
                        itemMap.put("quantity", item.getQuantity());
                        itemMap.put("price", item.getPrice());
                        items.add(itemMap);
                    }
                    orderMap.put("items", items);
                    return ResponseEntity.ok((Object) orderMap);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get all orders for a user — includes items and restaurantId for reorder
     * GET /api/orders/user/{userId}
     */
    @Transactional
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Map<String, Object>>> getUserOrders(@PathVariable Long userId) {
        List<Order> orders = orderRepository.findByUserIdOrderByCreatedAtDesc(userId);

        List<Map<String, Object>> result = new ArrayList<>();
        for (Order order : orders) {
            Map<String, Object> orderMap = new HashMap<>();
            orderMap.put("id", order.getId());
            orderMap.put("status", order.getStatus());
            orderMap.put("deliveryAddress", order.getDeliveryAddress());
            orderMap.put("totalAmount", order.getTotalAmount());
            orderMap.put("paymentMethod", order.getPaymentMethod());
            orderMap.put("restaurantName", order.getRestaurant().getName());
            orderMap.put("restaurantId", order.getRestaurant().getId());
            orderMap.put("createdAt", order.getCreatedAt().toString());

            List<Map<String, Object>> items = new ArrayList<>();
            for (OrderItem item : order.getOrderItems()) {
                Map<String, Object> itemMap = new HashMap<>();
                itemMap.put("menuItemId", item.getMenuItem().getId());
                itemMap.put("name", item.getMenuItem().getName());
                itemMap.put("quantity", item.getQuantity());
                itemMap.put("price", item.getPrice());
                items.add(itemMap);
            }
            orderMap.put("items", items);
            result.add(orderMap);
        }

        return ResponseEntity.ok(result);
    }

    /**
     * Get all orders for a restaurant (owner view)
     * GET /api/orders/restaurant/{restaurantId}
     */
    @Transactional
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<Map<String, Object>>> getRestaurantOrders(@PathVariable Long restaurantId) {
        List<Order> orders = orderRepository.findByRestaurantIdOrderByCreatedAtDesc(restaurantId);

        List<Map<String, Object>> result = new ArrayList<>();
        for (Order order : orders) {
            Map<String, Object> orderMap = new HashMap<>();
            orderMap.put("id", order.getId());
            orderMap.put("status", order.getStatus());
            orderMap.put("deliveryAddress", order.getDeliveryAddress());
            orderMap.put("totalAmount", order.getTotalAmount());
            orderMap.put("paymentMethod", order.getPaymentMethod());
            orderMap.put("createdAt", order.getCreatedAt().toString());
            orderMap.put("customerName", order.getUser().getName());

            List<Map<String, Object>> items = new ArrayList<>();
            for (OrderItem item : order.getOrderItems()) {
                Map<String, Object> itemMap = new HashMap<>();
                itemMap.put("menuItemId", item.getMenuItem().getId());
                itemMap.put("name", item.getMenuItem().getName());
                itemMap.put("quantity", item.getQuantity());
                itemMap.put("price", item.getPrice());
                items.add(itemMap);
            }
            orderMap.put("items", items);
            result.add(orderMap);
        }

        return ResponseEntity.ok(result);
    }

    /**
     * Cancel an order — only allowed when status is CONFIRMED
     * PATCH /api/orders/{id}/cancel
     */
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<?> cancelOrder(@PathVariable Long id) {
        return orderRepository.findById(id).map(order -> {
            if (!order.getStatus().equals("CONFIRMED")) {
                return ResponseEntity.badRequest()
                        .body((Object) Map.of("error", "Order cannot be cancelled at this stage"));
            }
            order.setStatus("CANCELLED");
            orderRepository.save(order);

            // Notify user about cancellation
            Notification notification = new Notification();
            notification.setUserId(order.getUser().getId());
            notification.setTitle("Order Cancelled");
            notification.setMessage("Order #" + order.getId() + " has been cancelled ❌");
            notification.setType("ORDER");
            notification.setOrderId(order.getId());
            notificationRepository.save(notification);

            return ResponseEntity.ok((Object) Map.of("message", "Order cancelled", "status", "CANCELLED"));
        }).orElse(ResponseEntity.notFound().build());
    }

    /**
     * Update order status (owner advances order through workflow)
     * PUT /api/orders/{id}/status
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return orderRepository.findById(id).map(order -> {
            String newStatus = body.get("status");
            order.setStatus(newStatus);
            orderRepository.save(order);

            // Notify user about status change
            Notification notification = new Notification();
            notification.setUserId(order.getUser().getId());
            notification.setTitle(getStatusTitle(newStatus));
            notification.setMessage(getStatusMessage(order.getId(), order.getRestaurant().getName(), newStatus));
            notification.setType("ORDER");
            notification.setOrderId(order.getId());
            notificationRepository.save(notification);

            return ResponseEntity.ok((Object) Map.of("message", "Status updated!", "status", order.getStatus()));
        }).orElse(ResponseEntity.notFound().build());
    }

    private String getStatusTitle(String status) {
        switch (status) {
            case "CONFIRMED":       return "Order Confirmed";
            case "PREPARING":       return "Order Being Prepared";
            case "OUT_FOR_DELIVERY": return "Out for Delivery";
            case "DELIVERED":       return "Order Delivered";
            case "CANCELLED":       return "Order Cancelled";
            default:                return "Order Update";
        }
    }

    private String getStatusMessage(Long orderId, String restaurantName, String status) {
        switch (status) {
            case "CONFIRMED":       return "Order #" + orderId + " confirmed from " + restaurantName + "! 🎉";
            case "PREPARING":       return "Your order #" + orderId + " is being prepared 👨‍🍳";
            case "OUT_FOR_DELIVERY": return "Order #" + orderId + " is on the way! 🛵";
            case "DELIVERED":       return "Order #" + orderId + " delivered! Enjoy your meal 🎉";
            case "CANCELLED":       return "Order #" + orderId + " has been cancelled ❌";
            default:                return "Order #" + orderId + " status updated to " + status;
        }
    }
}
