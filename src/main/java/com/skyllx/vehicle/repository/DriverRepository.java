package com.skyllx.vehicle.repository;

import com.skyllx.vehicle.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    List<Driver> findByHospitalCode(String hospitalCode);
    Optional<Driver> findByLicenseNumberAndHospitalCode(String licenseNumber, String hospitalCode);
}
