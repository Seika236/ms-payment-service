package com.example.payment_service.services;

import com.example.payment_service.DTO.UserDTO;
import com.example.payment_service.entities.User;
import com.example.payment_service.interfaces.UserServiceInterface;
import com.example.payment_service.mappers.UserDTOMapper;
import com.example.payment_service.repositories.UserRepository;
import com.example.payment_service.types.requests.users.CreateUserRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class UserService implements UserServiceInterface {

    private final UserRepository userRepository;

    @Override
    @Transactional()
    public List<UserDTO> getAllUsers() {
        List<User> users = userRepository.findAllUsersWidthPayments();
        log.info("All users: {}", users.toString());
        return users.stream().map(UserDTOMapper::convertUserMapper).toList();
    }

    @Override
    @Transactional
    public UserDTO createUser(CreateUserRequest createUserRequest) {
        if (userRepository.existsByEmail(((createUserRequest.email())))) {
            throw new RuntimeException("user already exists");
        }
        User user = new User(createUserRequest.email());
        userRepository.save(user);
        log.info("User created: {}", user.toString());
        return UserDTOMapper.convertUserMapper(user);
    }

    @Override
    @Transactional
    public UserDTO getUserById(@PathVariable Long id) {
        User user = findUserByIdOrThrow(id);
        log.info("User found: {}", user.toString());
        return UserDTOMapper.convertUserMapper(user);
    }

    @Override
    public User getDBUserById(@PathVariable Long id) {
        return findUserByIdOrThrow(id);
    }

    private User findUserByIdOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }
}
