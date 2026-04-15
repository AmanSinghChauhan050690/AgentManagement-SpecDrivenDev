package com.example.agentservice.controller;

import com.example.agentservice.model.Agent;
import com.example.agentservice.repository.AgentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AgentControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private AgentRepository agentRepository;

    @BeforeEach
    void setUp() {
        agentRepository.deleteAll();
    }

    @Test
    void createAgent_returns201() throws Exception {
        String json = "{\"name\":\"Test Agent\"}";
        mockMvc.perform(post("/api/v1/agents")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated());
    }
}
