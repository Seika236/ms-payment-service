package com.example.payment_service.DTO;

import com.example.shared.types.PaymentEventType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record AuditPaymentDTO(
        Long id,
        UUID eventId,
        Long paymentId,
        PaymentEventType eventType,
        LocalDateTime occurredAt,
        BigDecimal amount,
        Long userId,
        String status,
        LocalDateTime createdAt
) {
}
