package com.example.publishservice.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
public class Publish {
    @Id
    @GeneratedValue
    private UUID id;

    private UUID agentId;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Instant publishedAt;

    public enum Status {
        PUBLISHED, UNPUBLISHED
    }

    @PrePersist
    public void prePersist() {
        this.publishedAt = Instant.now();
        if (this.status == null) this.status = Status.PUBLISHED;
    }

    // Getters and setters omitted for brevity
}
