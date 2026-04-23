package com.studentportal.backend.service;

import com.studentportal.backend.dto.DashboardResponse;
import com.studentportal.backend.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private LeaveRepository leaveRepository;

    @Autowired
    private NightOutRepository nightOutRepository;

    public DashboardResponse getCounts() {

        long students = studentRepository.count();
        long teachers = teacherRepository.count();
        long leaves = leaveRepository.count();
        long nightouts = nightOutRepository.count();

        return new DashboardResponse(
                students,
                teachers,
                leaves,
                nightouts
        );
    }
}