package com.studentportal.backend.controller;

import com.studentportal.backend.model.Student;
import com.studentportal.backend.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repo;

    // ✅ GET ALL (Admin + Teacher)
    @GetMapping
    public List<Student> getAll() {
        return repo.findAll();
    }

    // ✅ GET BY USERNAME (Student → own data only)
    @GetMapping("/byUser/{username}")
    public List<Student> byUser(@PathVariable String username) {
        return repo.findByUsername(username);
    }

    // ✅ ADD STUDENT (Admin only - controlled from frontend)
    @PostMapping
    public Student add(@RequestBody Student s) {
        return repo.save(s);
    }

    // ✅ DELETE (optional - for admin later)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }

    // ✅ UPDATE (optional - for admin later)
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id,
                          @RequestBody Student s) {

        Student existing = repo.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(s.getName());
            existing.setEmail(s.getEmail());
            existing.setDepartment(s.getDepartment());
            existing.setUsername(s.getUsername());

            return repo.save(existing);
        }

        return null;
    }
}