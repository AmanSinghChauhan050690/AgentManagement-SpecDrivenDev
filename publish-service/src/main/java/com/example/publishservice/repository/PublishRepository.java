package com.example.publishservice.repository;

import com.example.publishservice.model.Publish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PublishRepository extends JpaRepository<Publish, UUID> {
}
