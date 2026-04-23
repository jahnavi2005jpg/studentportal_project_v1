package com.studentportal.backend.repository;

import com.studentportal.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository
        extends JpaRepository<User, Long> {

    User findByUsernameAndPassword(
            String username,
            String password
    );
}