package com.example.payment_service.mappers;

import com.example.payment_service.entities.Payment;
import com.example.shared.types.PaymentEventType;
import com.example.shared.PaymentEvent;

import java.util.UUID;

public class PaymentEventMapper {

    public static PaymentEvent convertPayment(Payment payment, PaymentEventType eventType) {
        return new PaymentEvent(
                UUID.randomUUID(),
                eventType,
                payment.getId(),
                payment.getUser().getId(),
                payment.getAmount(),
                payment.getStatus(),
                payment.getCreatedAt(),
                payment.getUpdatedAt()
        );
    }
}
