package com.example.demo.repository;

import com.example.demo.model.Personal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonalRepository extends JpaRepository<Personal, Long> {

    Optional<Personal> findByUsername(String username);

    boolean existsByUsername(String username);
}
