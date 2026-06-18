package com.skyllx.vehicle.repository;

import com.skyllx.vehicle.entity.TripRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TripRecordRepository extends JpaRepository<TripRecord, Long> {
    List<TripRecord> findByHospitalCodeOrderByTripDateDesc(String hospitalCode);
}
