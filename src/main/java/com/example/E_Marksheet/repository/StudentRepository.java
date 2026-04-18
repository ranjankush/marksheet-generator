package com.example.E_Marksheet.repository;

import com.example.E_Marksheet.model.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface StudentRepository extends JpaRepository<Students, Long> {
    Optional<Students> findByRollNumber(String rollNumber);

    Optional<Students> findByEmail(String identifier);
}

