package com.labscheduler.model;

public class Schedule {
    private int id;
    private String lab;
    private String date;
    private String time;
    private String faculty;
    private String subject;

    public Schedule() {}

    public Schedule(int id, String lab, String date, String time, String faculty, String subject) {
        this.id = id;
        this.lab = lab;
        this.date = date;
        this.time = time;
        this.faculty = faculty;
        this.subject = subject;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLab() { return lab; }
    public void setLab(String lab) { this.lab = lab; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
}
