package com.example.payment_service.services;

import com.example.payment_service.entities.Payment;
import com.example.payment_service.mappers.PaymentEventMapper;
import com.example.shared.PaymentEvent;
import com.example.shared.types.PaymentEventType;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentProducer {

    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public void sendPayment(Payment payment, PaymentEventType eventType) {
        PaymentEvent paymentEvent = PaymentEventMapper.convertPayment(payment, eventType);
        kafkaTemplate.send("payment.audit", paymentEvent.id().toString(), paymentEvent);
    }
}
