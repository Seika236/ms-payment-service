package com.example.payment_service.repositories;

import com.example.payment_service.DTO.AuditPaymentDTO;
import com.example.payment_service.entities.AuditPaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AuditPaymentRepository extends JpaRepository<AuditPaymentEntity, Long> {

    AuditPaymentEntity findByPaymentId(Long paymentId);

    Boolean existsByEventId(UUID eventId);

    List<AuditPaymentDTO> findAllByPaymentId(Long paymentId);
}
