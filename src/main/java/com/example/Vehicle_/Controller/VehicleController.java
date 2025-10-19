package com.example.Vehicle_.controller;

import com.example.Vehicle_.entity.VehicleService;
import com.example.Vehicle_.service.VehicleServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleServiceService vehicleService;

    // Question 1: Get all vehicles serviced in a specific year
    @GetMapping("/year/{year}")
    public ResponseEntity<List<VehicleService>> getVehiclesByYear(@PathVariable Integer year) {
        List<VehicleService> vehicles = vehicleService.getVehiclesByYear(year);
        return ResponseEntity.ok(vehicles);
    }

    // Question 2: Get vehicle type by service ID
    @GetMapping("/{serviceId}/type")
    public ResponseEntity<?> getVehicleTypeById(@PathVariable Long serviceId) {
        String vehicleType = vehicleService.getVehicleTypeById(serviceId);
        if (vehicleType != null) {
            return ResponseEntity.ok("Vehicle Type: " + vehicleType);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Question 3: Delete all vehicle records for a given year
    @DeleteMapping("/year/{year}")
    public ResponseEntity<String> deleteVehiclesByYear(@PathVariable Integer year) {
        try {
            vehicleService.deleteVehiclesByYear(year);
            return ResponseEntity.ok("All vehicle service records for year " + year + " have been deleted successfully.");
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error deleting records: " + e.getMessage());
        }
    }

    // Additional endpoints for testing
    @GetMapping
    public List<VehicleService> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    @PostMapping
    public VehicleService createVehicle(@RequestBody VehicleService vehicleService) {
        return this.vehicleService.saveVehicle(vehicleService);
    }
}