package com.example.Vehicle_.service;

import com.example.Vehicle_.entity.VehicleService;
import com.example.Vehicle_.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // ADD THIS IMPORT

import java.util.List;

@Service
public class VehicleServiceService {

    @Autowired
    private VehicleRepository vehicleRepository;

    public List<VehicleService> getVehiclesByYear(Integer year) {
        return vehicleRepository.findByServiceYear(year);
    }

    public String getVehicleTypeById(Long serviceId) {
        return vehicleRepository.findVehicleTypeByServiceId(serviceId);
    }

    // ADD @Transactional ANNOTATION HERE
    @Transactional
    public void deleteVehiclesByYear(Integer year) {
        vehicleRepository.deleteByServiceYear(year);
    }

    public List<VehicleService> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public VehicleService saveVehicle(VehicleService vehicleService) {
        return vehicleRepository.save(vehicleService);
    }
}