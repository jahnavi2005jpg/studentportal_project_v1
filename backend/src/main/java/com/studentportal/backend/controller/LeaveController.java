package com.studentportal.backend.controller;

import com.studentportal.backend.model.Leave;
import com.studentportal.backend.service.LeaveService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/leave")
public class LeaveController {

    @Autowired
    private LeaveService service;

    @PostMapping
    public Leave add(@RequestBody Leave l) {
        return service.add(l);
    }

    @GetMapping
    public List<Leave> getAll() {
        return service.getAll();
    }
}