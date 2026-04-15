package com.example.agentservice.controller;

import com.example.agentservice.model.Agent;
import com.example.agentservice.service.AgentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/agents")
@Tag(name = "Agent API", description = "CRUD and status operations for agents")
public class AgentController {
    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @Operation(summary = "Create a new agent")
    @PostMapping
    public ResponseEntity<Agent> createAgent(@RequestBody Agent agent) {
        return ResponseEntity.status(201).body(agentService.createAgent(agent));
    }

    @Operation(summary = "Get agent by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Agent> getAgent(@PathVariable UUID id) {
        Optional<Agent> agent = agentService.getAgent(id);
        return agent.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "List all agents")
    @GetMapping
    public List<Agent> listAgents() {
        return agentService.listAgents();
    }

    @Operation(summary = "Update agent by ID")
    @PutMapping("/{id}")
    public ResponseEntity<Agent> updateAgent(@PathVariable UUID id, @RequestBody Agent agent) {
        try {
            return ResponseEntity.ok(agentService.updateAgent(id, agent));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Delete agent by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgent(@PathVariable UUID id) {
        agentService.deleteAgent(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Activate agent by ID")
    @PostMapping("/{id}/activate")
    public ResponseEntity<Agent> activateAgent(@PathVariable UUID id) {
        try {
            return ResponseEntity.ok(agentService.activateAgent(id));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Deactivate agent by ID")
    @PostMapping("/{id}/deactivate")
    public ResponseEntity<Agent> deactivateAgent(@PathVariable UUID id) {
        try {
            return ResponseEntity.ok(agentService.deactivateAgent(id));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
