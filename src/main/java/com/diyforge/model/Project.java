package com.diyforge.model;

import java.time.LocalDate;

public class Project {
    private String id;
    private String name;
    private String category;
    private String status;
    private String difficulty;
    private String owner;
    private LocalDate startDate;
    private LocalDate dueDate;
    private int progress;
    private double budget;
    private double materialsCost;
    private String description;

    public Project() {}

    public Project(String id, String name, String category, String status, String difficulty,
                   String owner, LocalDate startDate, LocalDate dueDate, int progress,
                   double budget, double materialsCost, String description) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.status = status;
        this.difficulty = difficulty;
        this.owner = owner;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.progress = progress;
        this.budget = budget;
        this.materialsCost = materialsCost;
        this.description = description;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public int getProgress() { return progress; }
    public void setProgress(int progress) { this.progress = progress; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public double getMaterialsCost() { return materialsCost; }
    public void setMaterialsCost(double materialsCost) { this.materialsCost = materialsCost; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
