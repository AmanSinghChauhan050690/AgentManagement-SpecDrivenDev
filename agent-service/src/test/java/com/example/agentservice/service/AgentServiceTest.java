package com.example.agentservice.service;

import com.example.agentservice.model.Agent;
import com.example.agentservice.repository.AgentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AgentServiceTest {
    @Mock
    private AgentRepository agentRepository;
    @InjectMocks
    private AgentService agentService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createAgent_shouldSaveAgent() {
        Agent agent = new Agent();
        when(agentRepository.save(agent)).thenReturn(agent);
        assertEquals(agent, agentService.createAgent(agent));
    }

    @Test
    void getAgent_shouldReturnAgent() {
        UUID id = UUID.randomUUID();
        Agent agent = new Agent();
        when(agentRepository.findById(id)).thenReturn(Optional.of(agent));
        assertTrue(agentService.getAgent(id).isPresent());
    }
}
