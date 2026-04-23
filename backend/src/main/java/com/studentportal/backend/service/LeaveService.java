package com.studentportal.backend.service;

import com.studentportal.backend.model.Leave;
import com.studentportal.backend.repository.LeaveRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository repo;

    public Leave add(Leave l) {
        return repo.save(l);
    }

    public List<Leave> getAll() {
        return repo.findAll();
    }
}