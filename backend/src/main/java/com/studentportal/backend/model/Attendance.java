package com.studentportal.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "attendance")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentName;

    private String date;

    private String status; // Present / Absent

    private String username; // link to student login

    public Attendance() {}

    public Long getId() { return id; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDate() { return date; }
    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) {
        this.username = username;
    }
}