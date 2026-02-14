package com.FifthApi.repository;

import com.FifthApi.entity.Registrationf;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FifthRepository extends JpaRepository<Registrationf,Long> {
    Optional<Registrationf> findByEmail(String em);
}
