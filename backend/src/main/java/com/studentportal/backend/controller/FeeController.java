package com.studentportal.backend.controller;

import com.studentportal.backend.model.Fee;
import com.studentportal.backend.service.FeeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/fee")
public class FeeController {

    @Autowired
    private FeeService service;



    @PostMapping
    public Fee add(@RequestBody Fee f) {
        return service.add(f);
    }



    @GetMapping
    public List<Fee> getAll() {
        return service.getAll();
    }



    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

}