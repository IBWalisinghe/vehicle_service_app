package com.example.Vehicle_.config;

import com.example.Vehicle_.entity.VehicleService;
import com.example.Vehicle_.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Override
    public void run(String... args) throws Exception {
        // Clear existing data
        vehicleRepository.deleteAll();

        // Add sample data - CORRECTED VERSION
        vehicleRepository.save(new VehicleService("Car", "Toyota Corolla", 2023, "Oil change and tire rotation"));
        vehicleRepository.save(new VehicleService("Van", "Honda Odyssey", 2023, "Brake pad replacement"));
        vehicleRepository.save(new VehicleService("Truck", "Ford F-150", 2024, "Engine diagnostics"));
        vehicleRepository.save(new VehicleService("Bike", "Yamaha R15", 2024, "Chain lubrication"));
        vehicleRepository.save(new VehicleService("Car", "Honda Civic", 2023, "Air filter replacement"));
        vehicleRepository.save(new VehicleService("Van", "Toyota Hiace", 2024, "Transmission service"));

        System.out.println("Sample data loaded successfully!");
        System.out.println("Total records: " + vehicleRepository.count());
    }
}