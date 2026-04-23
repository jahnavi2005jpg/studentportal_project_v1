package com.studentportal.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "night_out")
public class NightOut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String reason;
    private String date;
    private String status;

    public NightOut() {}

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getReason() { return reason; }

    public void setReason(String reason) { this.reason = reason; }

    public String getDate() { return date; }

    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
}