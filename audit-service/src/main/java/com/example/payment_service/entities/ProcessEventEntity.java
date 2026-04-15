package com.example.payment_service.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "processed_events")
@Getter
@Setter
@NoArgsConstructor
public class ProcessEventEntity {

    public ProcessEventEntity(UUID eventId) {
        this.eventId = eventId;
    }

    @Id
    @Column(name = "id")
    private UUID eventId;


    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
