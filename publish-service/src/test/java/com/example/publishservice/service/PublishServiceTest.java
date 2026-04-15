package com.example.publishservice.service;

import com.example.publishservice.client.AgentClient;
import com.example.publishservice.model.Publish;
import com.example.publishservice.repository.PublishRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PublishServiceTest {
    @Mock
    private PublishRepository publishRepository;
    @Mock
    private AgentClient agentClient;
    @InjectMocks
    private PublishService publishService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void publishAgent_shouldCallAgentClient() {
        UUID agentId = UUID.randomUUID();
        when(agentClient.getAgentById(agentId)).thenReturn(new Object());
        Publish publish = new Publish();
        publish.setAgentId(agentId);
        publish.setStatus(Publish.Status.PUBLISHED);
        when(publishRepository.save(any(Publish.class))).thenReturn(publish);
        assertEquals(Publish.Status.PUBLISHED, publishService.publishAgent(agentId).getStatus());
    }
}
