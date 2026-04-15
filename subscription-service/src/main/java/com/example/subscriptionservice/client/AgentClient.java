package com.example.subscriptionservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "agent-service", url = "http://localhost:8081", path = "/api/v1/agents")
public interface AgentClient {
    @GetMapping("/{id}")
    Object getAgentById(@PathVariable("id") UUID id);
}
