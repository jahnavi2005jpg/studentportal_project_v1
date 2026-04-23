package com.studentportal.backend.repository;

import com.studentportal.backend.model.Fee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeeRepository
        extends JpaRepository<Fee, Long> {
}