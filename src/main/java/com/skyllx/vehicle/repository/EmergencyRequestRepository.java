package com.skyllx.vehicle.repository;

import com.skyllx.vehicle.entity.EmergencyRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmergencyRequestRepository extends JpaRepository<EmergencyRequest, Long> {
    List<EmergencyRequest> findByHospitalCodeOrderByTimestampDesc(String hospitalCode);
    Optional<EmergencyRequest> findByEmergencyCodeAndHospitalCode(String emergencyCode, String hospitalCode);
}
