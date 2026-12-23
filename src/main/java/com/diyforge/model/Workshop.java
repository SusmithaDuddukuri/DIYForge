package com.diyforge.model;

import java.time.LocalDate;

public class Workshop {
    private String id;
    private String title;
    private LocalDate date;
    private String time;
    private String duration;
    private String instructor;
    private int capacity;
    private int registered;
    private String status;
    private double fee;
    private String location;

    public Workshop() {}

    public Workshop(String id, String title, LocalDate date, String time, String duration,
                    String instructor, int capacity, int registered, String status,
                    double fee, String location) {
        this.id = id;
        this.title = title;
        this.date = date;
        this.time = time;
        this.duration = duration;
        this.instructor = instructor;
        this.capacity = capacity;
        this.registered = registered;
        this.status = status;
        this.fee = fee;
        this.location = location;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public int getRegistered() { return registered; }
    public void setRegistered(int registered) { this.registered = registered; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getFee() { return fee; }
    public void setFee(double fee) { this.fee = fee; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
