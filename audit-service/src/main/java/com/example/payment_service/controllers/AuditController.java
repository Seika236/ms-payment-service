package com.example.payment_service.controllers;

import com.example.payment_service.DTO.AuditPaymentDTO;
import com.example.payment_service.services.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/audit")
@RequiredArgsConstructor
public class AuditController {

    private final AuditService auditService;

    @GetMapping("/payment/audit/{paymentId}")
    public List<AuditPaymentDTO>  getPaymentAuditByPaymentId(@PathVariable("paymentId") Long paymentId) {
        return auditService.getPaymentAuditByPaymentId(paymentId);
    }

    @GetMapping("/payment/audit")
    public List<AuditPaymentDTO> getAllPaymentAudits() {
        return auditService.getAllPaymentAudits();
    }
}
