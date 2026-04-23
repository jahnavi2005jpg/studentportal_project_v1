package com.studentportal.backend.controller;

import com.studentportal.backend.model.NightOut;
import com.studentportal.backend.service.NightOutService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/nightout")
public class NightOutController {

    @Autowired
    private NightOutService service;

    @PostMapping
    public NightOut add(@RequestBody NightOut n) {
        return service.add(n);
    }

    @GetMapping
    public List<NightOut> getAll() {
        return service.getAll();
    }
}