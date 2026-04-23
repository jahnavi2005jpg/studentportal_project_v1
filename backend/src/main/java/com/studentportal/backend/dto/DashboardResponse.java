package com.studentportal.backend.dto;

public class DashboardResponse {

    private long students;
    private long teachers;
    private long leaves;
    private long nightouts;

    public DashboardResponse(long students, long teachers, long leaves, long nightouts) {
        this.students = students;
        this.teachers = teachers;
        this.leaves = leaves;
        this.nightouts = nightouts;
    }

    public long getStudents() {
        return students;
    }

    public long getTeachers() {
        return teachers;
    }

    public long getLeaves() {
        return leaves;
    }

    public long getNightouts() {
        return nightouts;
    }
}