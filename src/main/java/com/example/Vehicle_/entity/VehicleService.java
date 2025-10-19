package com.example.Vehicle_.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicle_service")
public class VehicleService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long serviceId;

    private String vehicleType;
    private String vehicleModel;
    private Integer serviceYear;
    private String serviceDetails;

    // Constructors
    public VehicleService() {}

    public VehicleService(String vehicleType, String vehicleModel, Integer serviceYear, String serviceDetails) {
        this.vehicleType = vehicleType;
        this.vehicleModel = vehicleModel;
        this.serviceYear = serviceYear;
        this.serviceDetails = serviceDetails;
    }

    // Getters and Setters
    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getVehicleModel() {
        return vehicleModel;
    }

    public void setVehicleModel(String vehicleModel) {
        this.vehicleModel = vehicleModel;
    }

    public Integer getServiceYear() {
        return serviceYear;
    }

    public void setServiceYear(Integer serviceYear) {
        this.serviceYear = serviceYear;
    }

    public String getServiceDetails() {
        return serviceDetails;
    }

    public void setServiceDetails(String serviceDetails) {
        this.serviceDetails = serviceDetails;
    }
}