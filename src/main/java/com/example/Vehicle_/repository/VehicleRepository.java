package com.example.Vehicle_.repository;

import com.example.Vehicle_.entity.VehicleService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<VehicleService, Long> {

    // Question 1: Find all vehicles by service year
    List<VehicleService> findByServiceYear(Integer serviceYear);

    // Question 2: Find vehicle type by service ID
    @Query("SELECT v.vehicleType FROM VehicleService v WHERE v.serviceId = :serviceId")
    String findVehicleTypeByServiceId(@Param("serviceId") Long serviceId);

    // Question 3: Delete all vehicles by service year
    void deleteByServiceYear(Integer serviceYear);
}