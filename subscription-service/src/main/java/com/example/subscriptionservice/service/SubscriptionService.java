package com.example.subscriptionservice.service;

import com.example.subscriptionservice.client.AgentClient;
import com.example.subscriptionservice.model.Subscription;
import com.example.subscriptionservice.repository.SubscriptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SubscriptionService {
    private final SubscriptionRepository subscriptionRepository;
    private final AgentClient agentClient;

    public SubscriptionService(SubscriptionRepository subscriptionRepository, AgentClient agentClient) {
        this.subscriptionRepository = subscriptionRepository;
        this.agentClient = agentClient;
    }

    public Subscription subscribe(UUID agentId, String userId) {
        // Validate agent existence via agent-service
        try {
            agentClient.getAgentById(agentId);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Agent not found");
        }
        Subscription subscription = new Subscription();
        subscription.setAgentId(agentId);
        subscription.setUserId(userId);
        subscription.setStatus(Subscription.Status.ACTIVE);
        return subscriptionRepository.save(subscription);
    }

    public Subscription unsubscribe(UUID agentId, String userId) {
        Optional<Subscription> sub = subscriptionRepository.findAll().stream()
                .filter(s -> s.getAgentId().equals(agentId) && s.getUserId().equals(userId) && s.getStatus() == Subscription.Status.ACTIVE)
                .findFirst();
        if (sub.isPresent()) {
            Subscription subscription = sub.get();
            subscription.setStatus(Subscription.Status.INACTIVE);
            return subscriptionRepository.save(subscription);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Active subscription not found");
        }
    }

    public List<Subscription> listSubscriptions() {
        return subscriptionRepository.findAll();
    }
}
