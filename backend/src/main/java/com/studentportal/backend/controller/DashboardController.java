package com.studentportal.backend.controller;

import com.studentportal.backend.dto.DashboardResponse;
import com.studentportal.backend.service.DashboardService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/count")
    public DashboardResponse getCounts() {
        return dashboardService.getCounts();
    }
}