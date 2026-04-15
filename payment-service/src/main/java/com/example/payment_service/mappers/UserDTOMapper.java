package com.example.payment_service.mappers;

import com.example.payment_service.DTO.PaymentDTO;
import com.example.payment_service.DTO.UserDTO;
import com.example.payment_service.entities.User;

import java.util.List;

public class UserDTOMapper {

    public static UserDTO convertUserMapper(User user) {
        List<PaymentDTO> paymentDTOS = user.getPayments()
                .stream().map(PaymentDTOMapper::convertPaymentMapper)
                .toList();
        return new UserDTO(user.getId(), user.getEmail(), paymentDTOS);
    }
}
