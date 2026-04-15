package com.example.payment_service.repositories;

import com.example.payment_service.entities.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    @EntityGraph(attributePaths = "payments")
    @Query("SELECT u FROM User u")
    List<User> findAllUsersWidthPayments();

    boolean existsByEmail(String email);
}
