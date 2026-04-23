package com.studentportal.backend.model;

import jakarta.persistence.*;

@Entity
public class Mark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String subject;

    private int internal1;

    private int internal2;

    private int total;

    private String grade;


    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }


    public String getName() { return name; }

    public void setName(String name) { this.name = name; }


    public String getSubject() { return subject; }

    public void setSubject(String subject) { this.subject = subject; }


    public int getInternal1() { return internal1; }

    public void setInternal1(int internal1) { this.internal1 = internal1; }


    public int getInternal2() { return internal2; }

    public void setInternal2(int internal2) { this.internal2 = internal2; }


    public int getTotal() { return total; }

    public void setTotal(int total) { this.total = total; }


    public String getGrade() { return grade; }

    public void setGrade(String grade) { this.grade = grade; }

}