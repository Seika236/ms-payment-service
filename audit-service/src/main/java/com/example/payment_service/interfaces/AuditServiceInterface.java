package com.example.payment_service.interfaces;

import com.example.payment_service.DTO.AuditPaymentDTO;
import com.example.shared.PaymentEvent;

import java.util.List;

public interface AuditServiceInterface {

    List<AuditPaymentDTO> getPaymentAuditByPaymentId(Long paymentId);
    void savePaymentAudit(PaymentEvent paymentEvent);
    List<AuditPaymentDTO> getAllPaymentAudits();
}
