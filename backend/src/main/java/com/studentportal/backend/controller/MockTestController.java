package com.studentportal.backend.controller;

import com.studentportal.backend.model.MockTest;
import com.studentportal.backend.service.MockTestService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/mocktest")
public class MockTestController {

    @Autowired
    private MockTestService service;

    @PostMapping
    public MockTest add(@RequestBody MockTest m) {
        return service.add(m);
    }

    @GetMapping
    public List<MockTest> getAll() {
        return service.getAll();
    }
}