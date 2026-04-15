package com.example.payment_service.kafka;

import com.example.payment_service.services.AuditService;
import com.example.shared.PaymentEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentEventListener {
    private static  final Logger logger = LoggerFactory.getLogger(PaymentEventListener.class);
    private final AuditService auditService;

    public PaymentEventListener(AuditService auditService) {
        this.auditService = auditService;
    }

    @KafkaListener(
            topics = "payment.audit",
            groupId = "payment-audit-group-v1"
    )
    public void onMassage(PaymentEvent paymentEvent) {

        if (paymentEvent == null) {
            logger.error("Received null Payment Event");
            return;
        }

        logger.info("Received Payment Event: {}", paymentEvent);
        auditService.savePaymentAudit(paymentEvent);


    }

}
