package com.example.agentservice.service;

import com.example.agentservice.model.Agent;
import com.example.agentservice.repository.AgentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AgentService {
    private final AgentRepository agentRepository;

    public AgentService(AgentRepository agentRepository) {
        this.agentRepository = agentRepository;
    }

    public Agent createAgent(Agent agent) {
        return agentRepository.save(agent);
    }

    public Optional<Agent> getAgent(UUID id) {
        return agentRepository.findById(id);
    }

    public List<Agent> listAgents() {
        return agentRepository.findAll();
    }

    public Agent updateAgent(UUID id, Agent updated) {
        return agentRepository.findById(id)
                .map(agent -> {
                    agent.setName(updated.getName());
                    agent.setStatus(updated.getStatus());
                    return agentRepository.save(agent);
                })
                .orElseThrow();
    }

    public void deleteAgent(UUID id) {
        agentRepository.deleteById(id);
    }

    public Agent activateAgent(UUID id) {
        return agentRepository.findById(id)
                .map(agent -> {
                    agent.setStatus(Agent.Status.ACTIVE);
                    return agentRepository.save(agent);
                })
                .orElseThrow();
    }

    public Agent deactivateAgent(UUID id) {
        return agentRepository.findById(id)
                .map(agent -> {
                    agent.setStatus(Agent.Status.INACTIVE);
                    return agentRepository.save(agent);
                })
                .orElseThrow();
    }
}
