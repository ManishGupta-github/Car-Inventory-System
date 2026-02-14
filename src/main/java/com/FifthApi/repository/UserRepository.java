package com.FifthApi.repository;

import com.FifthApi.entity.Registrationf;
import com.FifthApi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User>findByEmail(String email);
}