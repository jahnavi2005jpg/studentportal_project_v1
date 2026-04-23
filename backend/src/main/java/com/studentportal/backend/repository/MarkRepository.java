package com.studentportal.backend.repository;

import com.studentportal.backend.model.Mark;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarkRepository
        extends JpaRepository<Mark, Long> {
}