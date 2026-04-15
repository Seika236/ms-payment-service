package com.example.payment_service.interfaces;

import com.example.payment_service.DTO.UserDTO;
import com.example.payment_service.entities.User;
import com.example.payment_service.types.requests.users.CreateUserRequest;

import java.util.List;

public interface UserServiceInterface {
    User getDBUserById(Long id);
    List<UserDTO> getAllUsers();
    UserDTO createUser(CreateUserRequest userDTO);
    UserDTO getUserById(Long id);
}
