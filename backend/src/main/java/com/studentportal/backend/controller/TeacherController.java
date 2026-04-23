package com.studentportal.backend.controller;

import com.studentportal.backend.model.Teacher;
import com.studentportal.backend.repository.TeacherRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher")
@CrossOrigin
public class TeacherController {

    @Autowired
    private TeacherRepository teacherRepository;

    @GetMapping("/all")
    public List<Teacher> getAll() {
        return teacherRepository.findAll();
    }

    @PostMapping("/add")
    public Teacher add(@RequestBody Teacher t) {
        return teacherRepository.save(t);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        teacherRepository.deleteById(id);
    }
}