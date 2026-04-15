package com.example.payment_service.types.requests.users;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record CreateUserRequest (
        @NotNull
        @Email
        String email
) {

}
