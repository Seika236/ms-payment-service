package com.example.payment_service.mappers;

import com.example.payment_service.DTO.AuditPaymentDTO;
import com.example.payment_service.entities.AuditPaymentEntity;

public class AuditPaymentDTOMapper {
    public static AuditPaymentDTO convertAuditPaymentMapper(AuditPaymentEntity audit) {
        return new AuditPaymentDTO(
                audit.getId(),
                audit.getEventId(),
                audit.getPaymentId(),
                audit.getEventType(),
                audit.getOccurredAt(),
                audit.getAmount(),
                audit.getUserId(),
                audit.getStatus(),
                audit.getCreatedAt()
        );
    }
}
