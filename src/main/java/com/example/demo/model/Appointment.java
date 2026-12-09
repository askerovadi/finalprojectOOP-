package com.example.demo.model;

public class Appointment {

    private int id;
    private String clientName;
    private String serviceType;
    private String appointmentDate;
    private double price;
    private String status;

    // Default constructor
    public Appointment() {
    }

    // Constructor with parameters
    public Appointment(int id, String clientName,
                       String serviceType, String appointmentDate,
                       double price, String status, int discount) {
        this.id = id;
        this.clientName = clientName;
        this.serviceType = serviceType;
        this.appointmentDate = appointmentDate;
        this.price = price;
        this.status = status;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;

    }
}
