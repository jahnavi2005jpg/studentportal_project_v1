package com.studentportal.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "mock_test")
public class MockTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String subject;
    private String marks;
    private String result;

    public MockTest() {}

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getSubject() { return subject; }

    public void setSubject(String subject) { this.subject = subject; }

    public String getMarks() { return marks; }

    public void setMarks(String marks) { this.marks = marks; }

    public String getResult() { return result; }

    public void setResult(String result) { this.result = result; }
}