package com.example.payment_service.interfaces;


import com.example.payment_service.DTO.PaymentDTO;
import com.example.payment_service.types.requests.payments.PaymentRequest;

public interface PaymentServiceInterface {
    PaymentDTO createPayment(PaymentRequest paymentRequest);
    PaymentDTO confirmPayment(Long id);
    PaymentDTO getPayment(Long id);
}
