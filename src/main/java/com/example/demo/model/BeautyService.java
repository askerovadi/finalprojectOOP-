package com.example.demo.model;

import java.util.Objects;

public class BeautyService {
    private int id;
    private String name;
    private int durationMinutes;
    private double price;

    public BeautyService() {}
    public BeautyService(int id, String name, int durationMinutes, double price) {
        this.id = id; this.name = name; this.durationMinutes = durationMinutes; this.price = price;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return id == ((BeautyService) o).id;
    }
    @Override
    public int hashCode() { return Objects.hash(id); }
    @Override
    public String toString() {
        return "BeautyService{id=" + id + ", name='" + name + "', durationMinutes=" + durationMinutes + ", price=" + price + "}";
    }
}