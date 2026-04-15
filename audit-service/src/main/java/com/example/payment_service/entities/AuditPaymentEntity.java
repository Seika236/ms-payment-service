package com.example.payment_service.entities;

import com.example.shared.PaymentEvent;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import com.example.shared.types.PaymentEventType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@NoArgsConstructor
@Getter
public class AuditPaymentEntity {

    public AuditPaymentEntity(PaymentEvent paymentEvent) {
        this.eventId = paymentEvent.event_id();
        this.eventType = paymentEvent.eventType();
        this.paymentId = paymentEvent.id();
        this.amount = paymentEvent.amount();
        this.userId = paymentEvent.userId();
        this.status = paymentEvent.status().name();
        this.occurredAt = paymentEvent.createdAt();
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "event_id", nullable = false)
    private UUID eventId;

    @Column(name = "payment_id", nullable = false)
    private Long paymentId;

    @Column(name = "event_type", nullable = false, length = 64)
    private PaymentEventType eventType;

    @Column(name = "occurred_at", nullable = false)
    private LocalDateTime occurredAt;

    @Column(name = "amount", precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "status", length = 32)
    private String status;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

}
