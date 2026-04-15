package com.example.publishservice.controller;

import com.example.publishservice.model.Publish;
import com.example.publishservice.service.PublishService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Publish API", description = "Publish/unpublish agents and list published agents")
public class PublishController {
    private final PublishService publishService;

    public PublishController(PublishService publishService) {
        this.publishService = publishService;
    }

    @Operation(summary = "Publish an agent")
    @PostMapping("/publish/{agentId}")
    public ResponseEntity<Publish> publishAgent(@PathVariable UUID agentId) {
        return ResponseEntity.status(201).body(publishService.publishAgent(agentId));
    }

    @Operation(summary = "Unpublish an agent")
    @PostMapping("/unpublish/{agentId}")
    public ResponseEntity<Publish> unpublishAgent(@PathVariable UUID agentId) {
        return ResponseEntity.ok(publishService.unpublishAgent(agentId));
    }

    @Operation(summary = "List published agents")
    @GetMapping("/published")
    public List<Publish> listPublished() {
        return publishService.listPublished();
    }
}
