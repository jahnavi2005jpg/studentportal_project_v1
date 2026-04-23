package com.studentportal.backend.service;

import com.studentportal.backend.model.Fee;
import com.studentportal.backend.repository.FeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeeService {

    @Autowired
    private FeeRepository repo;



    public Fee add(Fee f) {
        return repo.save(f);
    }



    public List<Fee> getAll() {
        return repo.findAll();
    }



    public void delete(Long id) {
        repo.deleteById(id);
    }

}