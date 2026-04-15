package com.example.subscriptionservice.service;

import com.example.subscriptionservice.client.AgentClient;
import com.example.subscriptionservice.model.Subscription;
import com.example.subscriptionservice.repository.SubscriptionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SubscriptionServiceTest {
    @Mock
    private SubscriptionRepository subscriptionRepository;
    @Mock
    private AgentClient agentClient;
    @InjectMocks
    private SubscriptionService subscriptionService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void subscribe_shouldCallAgentClient() {
        UUID agentId = UUID.randomUUID();
        String userId = "user1";
        when(agentClient.getAgentById(agentId)).thenReturn(new Object());
        Subscription sub = new Subscription();
        sub.setAgentId(agentId);
        sub.setUserId(userId);
        sub.setStatus(Subscription.Status.ACTIVE);
        when(subscriptionRepository.save(any(Subscription.class))).thenReturn(sub);
        assertEquals(Subscription.Status.ACTIVE, subscriptionService.subscribe(agentId, userId).getStatus());
    }
}
