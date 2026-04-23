package com.studentportal.backend.controller;

import com.studentportal.backend.model.Attendance;
import com.studentportal.backend.repository.AttendanceRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceRepository repo;

    // ADMIN + TEACHER → add
    @PostMapping
    public Attendance add(@RequestBody Attendance a) {
        return repo.save(a);
    }

    // ADMIN + TEACHER → view all
    @GetMapping
    public List<Attendance> getAll() {
        return repo.findAll();
    }

    // STUDENT → view own
    @GetMapping("/byUser/{username}")
    public List<Attendance> byUser(
            @PathVariable String username
    ) {
        return repo.findByUsername(username);
    }
}