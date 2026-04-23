package com.studentportal.backend.service;

import com.studentportal.backend.model.NightOut;
import com.studentportal.backend.repository.NightOutRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NightOutService {

    @Autowired
    private NightOutRepository repo;

    public NightOut add(NightOut n) {
        return repo.save(n);
    }

    public List<NightOut> getAll() {
        return repo.findAll();
    }
}