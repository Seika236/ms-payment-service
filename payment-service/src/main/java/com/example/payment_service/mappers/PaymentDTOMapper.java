package com.example.payment_service.mappers;


import com.example.payment_service.DTO.PaymentDTO;
import com.example.payment_service.entities.Payment;

public class PaymentDTOMapper {

    public static PaymentDTO convertPaymentMapper(Payment payment) {
        return new PaymentDTO(
            payment.getId(),
            payment.getUser().getId(),
            payment.getAmount(),
            payment.getStatus(),
            payment.getCreatedAt(),
            payment.getUpdatedAt()
        );
    }
}
