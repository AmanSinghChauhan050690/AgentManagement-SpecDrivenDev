package com.example.subscriptionservice.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
public class Subscription {
    @Id
    @GeneratedValue
    private UUID id;

    private UUID agentId;
    private String userId;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Instant createdAt;

    public enum Status {
        ACTIVE, INACTIVE
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = Instant.now();
        if (this.status == null) this.status = Status.ACTIVE;
    }

    // Getters and setters omitted for brevity
}
