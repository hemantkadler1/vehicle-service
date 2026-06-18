package com.skyllx.vehicle.repository;

import com.skyllx.vehicle.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findByHospitalCode(String hospitalCode);
    Optional<Vehicle> findByPlateNumberAndHospitalCode(String plateNumber, String hospitalCode);
}
