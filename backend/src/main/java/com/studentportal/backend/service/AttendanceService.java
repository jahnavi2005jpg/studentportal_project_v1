package com.studentportal.backend.service;

import com.studentportal.backend.model.Attendance;
import com.studentportal.backend.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    public Attendance addAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    public List<Attendance> getAll() {
        return attendanceRepository.findAll();
    }

    public void delete(Long id) {
        attendanceRepository.deleteById(id);
    }
}