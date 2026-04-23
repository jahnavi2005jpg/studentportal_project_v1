package com.studentportal.backend.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    @GetMapping("/dashboard")
    public String adminDashboard() {
        return "Welcome Admin";
    }

    @GetMapping("/manage-users")
    public String manageUsers() {
        return "Admin can manage all users";
    }

    @GetMapping("/mocktest")
    public String manageMockTest() {
        return "Admin can create and manage mock tests";
    }
}