package com.example.payment_service.controllers;

import com.example.payment_service.DTO.PaymentDTO;
import com.example.payment_service.interfaces.PaymentServiceInterface;
import com.example.payment_service.types.requests.payments.PaymentRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentServiceInterface paymentService;

    @PostMapping
    public PaymentDTO createPayment(@Valid @RequestBody PaymentRequest paymentRequest) {
        return this.paymentService.createPayment(paymentRequest);
    }

    @GetMapping("/{id}")
    public PaymentDTO getAllPayments(@PathVariable("id") Long id) {
        return this.paymentService.getPayment(id);
    }

    @PostMapping("/{id}/confirm")
    public PaymentDTO confirmPayment(@PathVariable("id") Long id) {
        return this.paymentService.confirmPayment(id);
    }
}