package com.studentportal.backend.service;

import com.studentportal.backend.model.Mark;
import com.studentportal.backend.repository.MarkRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarkService {

    @Autowired
    private MarkRepository repo;



    public Mark add(Mark m) {
        return repo.save(m);
    }



    public List<Mark> getAll() {
        return repo.findAll();
    }



    public void delete(Long id) {
        repo.deleteById(id);
    }

}