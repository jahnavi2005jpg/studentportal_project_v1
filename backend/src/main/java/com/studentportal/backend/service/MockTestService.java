package com.studentportal.backend.service;

import com.studentportal.backend.model.MockTest;
import com.studentportal.backend.repository.MockTestRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MockTestService {

    @Autowired
    private MockTestRepository repo;

    public MockTest add(MockTest m) {
        return repo.save(m);
    }

    public List<MockTest> getAll() {
        return repo.findAll();
    }
}