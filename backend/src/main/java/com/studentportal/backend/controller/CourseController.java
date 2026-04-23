package com.studentportal.backend.controller;

import com.studentportal.backend.model.Course;
import com.studentportal.backend.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping("/add")
    public Course add(@RequestBody Course c) {
        return courseService.addCourse(c);
    }

    @GetMapping("/all")
    public List<Course> getAll() {
        return courseService.getAll();
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        courseService.delete(id);
        return "Deleted";
    }
}