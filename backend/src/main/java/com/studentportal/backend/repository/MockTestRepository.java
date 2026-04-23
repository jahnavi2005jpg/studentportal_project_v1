package com.studentportal.backend.repository;

import com.studentportal.backend.model.MockTest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MockTestRepository
        extends JpaRepository<MockTest, Long> {
}