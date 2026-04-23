package com.studentportal.backend.controller;

import com.studentportal.backend.model.Mark;
import com.studentportal.backend.service.MarkService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/marks")
public class MarkController {

    @Autowired
    private MarkService service;



    @PostMapping
    public Mark add(@RequestBody Mark m) {
        return service.add(m);
    }



    @GetMapping
    public List<Mark> getAll() {
        return service.getAll();
    }



    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

}