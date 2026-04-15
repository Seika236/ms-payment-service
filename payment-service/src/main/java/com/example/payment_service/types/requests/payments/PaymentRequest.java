package com.example.payment_service.types.requests.payments;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;

import java.math.BigDecimal;

public record PaymentRequest (
        @Positive
        @NotNull
        BigDecimal amount,

        @Positive
        @NotNull
        @Getter
        Long userId
) {}
