package com.example.subscriptionservice.controller;

import com.example.subscriptionservice.model.Subscription;
import com.example.subscriptionservice.service.SubscriptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Subscription API", description = "Subscribe/unsubscribe to agents and list subscriptions")
public class SubscriptionController {
    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @Operation(summary = "Subscribe to an agent")
    @PostMapping("/subscribe")
    public ResponseEntity<Subscription> subscribe(@RequestBody Map<String, String> body) {
        UUID agentId = UUID.fromString(body.get("agentId"));
        String userId = body.get("userId");
        return ResponseEntity.status(201).body(subscriptionService.subscribe(agentId, userId));
    }

    @Operation(summary = "Unsubscribe from an agent")
    @PostMapping("/unsubscribe")
    public ResponseEntity<Subscription> unsubscribe(@RequestBody Map<String, String> body) {
        UUID agentId = UUID.fromString(body.get("agentId"));
        String userId = body.get("userId");
        return ResponseEntity.ok(subscriptionService.unsubscribe(agentId, userId));
    }

    @Operation(summary = "List subscriptions")
    @GetMapping("/subscriptions")
    public List<Subscription> listSubscriptions() {
        return subscriptionService.listSubscriptions();
    }
}
