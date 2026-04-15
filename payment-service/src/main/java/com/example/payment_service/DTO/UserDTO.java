package com.example.payment_service.DTO;

import java.util.List;

public record UserDTO (
        Long id,
        String email,
        List<PaymentDTO> payments
) {
}
