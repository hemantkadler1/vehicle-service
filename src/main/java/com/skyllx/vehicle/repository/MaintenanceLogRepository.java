package com.skyllx.vehicle.repository;

import com.skyllx.vehicle.entity.MaintenanceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaintenanceLogRepository extends JpaRepository<MaintenanceLog, Long> {
    List<MaintenanceLog> findByHospitalCodeOrderByServiceDateDesc(String hospitalCode);
}
