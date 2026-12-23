package com.diyforge.model;

import java.time.LocalDate;
import java.util.List;

public class Member {
    private String id;
    private String name;
    private String role;
    private LocalDate joinDate;
    private int projects;
    private String status;
    private String email;
    private List<String> skills;

    public Member() {}

    public Member(String id, String name, String role, LocalDate joinDate, int projects,
                  String status, String email, List<String> skills) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.joinDate = joinDate;
        this.projects = projects;
        this.status = status;
        this.email = email;
        this.skills = skills;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }
    public int getProjects() { return projects; }
    public void setProjects(int projects) { this.projects = projects; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
}
