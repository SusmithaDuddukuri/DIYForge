package com.diyforge.model;

import java.time.LocalDate;

public class Tool {
    private String id;
    private String name;
    private String category;
    private String status;
    private int quantity;
    private String location;
    private LocalDate lastMaintenance;
    private String condition;

    public Tool() {}

    public Tool(String id, String name, String category, String status, int quantity,
                String location, LocalDate lastMaintenance, String condition) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.status = status;
        this.quantity = quantity;
        this.location = location;
        this.lastMaintenance = lastMaintenance;
        this.condition = condition;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public LocalDate getLastMaintenance() { return lastMaintenance; }
    public void setLastMaintenance(LocalDate lastMaintenance) { this.lastMaintenance = lastMaintenance; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
}
