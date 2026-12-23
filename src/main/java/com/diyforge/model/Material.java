package com.diyforge.model;

public class Material {
    private String id;
    private String name;
    private String category;
    private int stock;
    private String unit;
    private double price;
    private String status;
    private int reorderLevel;
    private String supplier;

    public Material() {}

    public Material(String id, String name, String category, int stock, String unit,
                    double price, String status, int reorderLevel, String supplier) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.stock = stock;
        this.unit = unit;
        this.price = price;
        this.status = status;
        this.reorderLevel = reorderLevel;
        this.supplier = supplier;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public int getReorderLevel() { return reorderLevel; }
    public void setReorderLevel(int reorderLevel) { this.reorderLevel = reorderLevel; }
    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }
}
