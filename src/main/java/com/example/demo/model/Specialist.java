package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Specialist {
    private int id;
    private String fullName;
    private String specialization;
    private List<BeautyService> services = new ArrayList<>();   // N:M

    public Specialist() {}
    public Specialist(int id, String fullName, String specialization) {
        this.id = id; this.fullName = fullName; this.specialization = specialization;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public List<BeautyService> getServices() { return services; }
    public void setServices(List<BeautyService> services) { this.services = services; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return id == ((Specialist) o).id;
    }
    @Override
    public int hashCode() { return Objects.hash(id); }
    @Override
    public String toString() {
        return "Specialist{id=" + id + ", fullName='" + fullName + "', specialization='" + specialization + "'}";
    }
}
