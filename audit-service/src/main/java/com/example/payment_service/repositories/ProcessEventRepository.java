package com.example.payment_service.repositories;

import com.example.payment_service.entities.ProcessEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProcessEventRepository extends JpaRepository<ProcessEventEntity, Long> {
    boolean existsByEventId(UUID eventId);
}
