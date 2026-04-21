package com.fooddelivary.api.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.*;

/**
 * ChatController - AI chat endpoint powered by Gemini
 * POST /api/chat  { "message": "..." }  →  { "reply": "..." }
 */
@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"})
public class ChatController {

    @Value("${gemini.api.key:}")
    private String geminiApiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String SYSTEM_PROMPT =
            "You are a friendly AI food assistant for FoodExpress, a food delivery app. " +
            "Help users find restaurants, recommend dishes based on mood or cravings, " +
            "answer questions about cuisines, suggest what to order, or give food tips. " +
            "Keep every reply to 2-3 sentences max — short and conversational. " +
            "Use a food emoji occasionally. " +
            "You cannot access live order data but can give general food guidance.";

    @PostMapping
    public ResponseEntity<?> chat(@RequestBody Map<String, String> body) {
        String userMessage = body.getOrDefault("message", "").trim();
        if (userMessage.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Message is required"));
        }

        try {
            // Build Gemini request body
            Map<String, Object> request = new HashMap<>();
            request.put("systemInstruction", Map.of(
                "parts", List.of(Map.of("text", SYSTEM_PROMPT))
            ));
            request.put("contents", List.of(Map.of(
                "parts", List.of(Map.of("text", userMessage))
            )));
            request.put("generationConfig", Map.of("maxOutputTokens", 256));

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=" + geminiApiKey;

            @SuppressWarnings("unchecked")
            ResponseEntity<Map> response = restTemplate.postForEntity(
                    url,
                    new HttpEntity<>(request, headers),
                    Map.class
            );

            @SuppressWarnings("unchecked")
            List<Map<String, Object>> candidates = (List<Map<String, Object>>) response.getBody().get("candidates");
            @SuppressWarnings("unchecked")
            Map<String, Object> content = (Map<String, Object>) candidates.get(0).get("content");
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> parts = (List<Map<String, Object>>) content.get("parts");
            String reply = (String) parts.get(0).get("text");

            return ResponseEntity.ok(Map.of("reply", reply));

        } catch (Exception e) {
            System.err.println("Gemini API error: " + e.getMessage());
            return ResponseEntity.ok(Map.of("reply", "DEBUG: " + e.getMessage()));
        }
    }
}
