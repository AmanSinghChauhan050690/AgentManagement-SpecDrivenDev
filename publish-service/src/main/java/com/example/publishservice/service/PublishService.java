package com.example.publishservice.service;

import com.example.publishservice.client.AgentClient;
import com.example.publishservice.model.Publish;
import com.example.publishservice.repository.PublishRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PublishService {
    private final PublishRepository publishRepository;
    private final AgentClient agentClient;

    public PublishService(PublishRepository publishRepository, AgentClient agentClient) {
        this.publishRepository = publishRepository;
        this.agentClient = agentClient;
    }

    public Publish publishAgent(UUID agentId) {
        // Validate agent existence via agent-service
        try {
            agentClient.getAgentById(agentId);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Agent not found");
        }
        Publish publish = new Publish();
        publish.setAgentId(agentId);
        publish.setStatus(Publish.Status.PUBLISHED);
        return publishRepository.save(publish);
    }

    public Publish unpublishAgent(UUID agentId) {
        Optional<Publish> pub = publishRepository.findAll().stream()
                .filter(p -> p.getAgentId().equals(agentId) && p.getStatus() == Publish.Status.PUBLISHED)
                .findFirst();
        if (pub.isPresent()) {
            Publish publish = pub.get();
            publish.setStatus(Publish.Status.UNPUBLISHED);
            return publishRepository.save(publish);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Published agent not found");
        }
    }

    public List<Publish> listPublished() {
        return publishRepository.findAll();
    }
}
