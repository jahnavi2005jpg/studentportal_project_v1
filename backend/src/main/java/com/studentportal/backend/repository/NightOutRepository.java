package com.studentportal.backend.repository;

import com.studentportal.backend.model.NightOut;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NightOutRepository extends JpaRepository<NightOut, Long> {
}