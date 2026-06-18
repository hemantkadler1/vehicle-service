package com.skyllx.vehicle.controller;

import com.skyllx.vehicle.entity.*;
import com.skyllx.vehicle.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicle")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleRepository vehicleRepository;
    private final DriverRepository driverRepository;
    private final EmergencyRequestRepository emergencyRequestRepository;
    private final TripRecordRepository tripRecordRepository;
    private final MaintenanceLogRepository maintenanceLogRepository;

    @GetMapping("/registry")
    public ResponseEntity<List<Vehicle>> getRegistry(@RequestHeader("X-Hospital-Code") String hospitalCode) {
        return ResponseEntity.ok(vehicleRepository.findByHospitalCode(hospitalCode));
    }

    @PostMapping("/registry")
    public ResponseEntity<Vehicle> addVehicle(
            @RequestBody Vehicle vehicle,
            @RequestHeader("X-Hospital-Code") String hospitalCode) {
        vehicle.setHospitalCode(hospitalCode);
        return ResponseEntity.ok(vehicleRepository.save(vehicle));
    }

    @GetMapping("/drivers")
    public ResponseEntity<List<Driver>> getDrivers(@RequestHeader("X-Hospital-Code") String hospitalCode) {
        return ResponseEntity.ok(driverRepository.findByHospitalCode(hospitalCode));
    }

    @PostMapping("/drivers")
    public ResponseEntity<Driver> addDriver(
            @RequestBody Driver driver,
            @RequestHeader("X-Hospital-Code") String hospitalCode) {
        driver.setHospitalCode(hospitalCode);
        return ResponseEntity.ok(driverRepository.save(driver));
    }

    @GetMapping("/emergencies")
    public ResponseEntity<List<EmergencyRequest>> getEmergencies(@RequestHeader("X-Hospital-Code") String hospitalCode) {
        return ResponseEntity.ok(emergencyRequestRepository.findByHospitalCodeOrderByTimestampDesc(hospitalCode));
    }

    @PostMapping("/emergencies")
    public ResponseEntity<EmergencyRequest> addEmergency(
            @RequestBody EmergencyRequest request,
            @RequestHeader("X-Hospital-Code") String hospitalCode) {
        request.setHospitalCode(hospitalCode);
        return ResponseEntity.ok(emergencyRequestRepository.save(request));
    }

    @PutMapping("/emergencies/{emergencyCode}/dispatch")
    public ResponseEntity<EmergencyRequest> dispatchAmbulance(
            @PathVariable String emergencyCode,
            @RequestParam String vehicleId,
            @RequestParam String driverName,
            @RequestHeader("X-Hospital-Code") String hospitalCode) {
        
        EmergencyRequest req = emergencyRequestRepository.findByEmergencyCodeAndHospitalCode(emergencyCode, hospitalCode)
                .orElseThrow(() -> new IllegalArgumentException("Emergency not found: " + emergencyCode));
        
        req.setStatus("Dispatched");
        req.setAssignedVehicleId(vehicleId);
        req.setAssignedDriver(driverName);
        emergencyRequestRepository.save(req);

        // Lock vehicle and reset telemetry coordinates to HQ (200, 150)
        Vehicle veh = vehicleRepository.findByPlateNumberAndHospitalCode(vehicleId, hospitalCode)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found: " + vehicleId));
        veh.setStatus("Dispatched");
        veh.setCurrentX(200.0);
        veh.setCurrentY(150.0);
        veh.setLatitude(18.5204);
        veh.setLongitude(73.8567);
        veh.setProgress(0.0);
        veh.setAssignedEmergencyCode(emergencyCode);
        vehicleRepository.save(veh);

        return ResponseEntity.ok(req);
    }

    @PutMapping("/emergencies/{emergencyCode}/resolve")
    public ResponseEntity<EmergencyRequest> resolveEmergency(
            @PathVariable String emergencyCode,
            @RequestHeader("X-Hospital-Code") String hospitalCode) {
        
        EmergencyRequest req = emergencyRequestRepository.findByEmergencyCodeAndHospitalCode(emergencyCode, hospitalCode)
                .orElseThrow(() -> new IllegalArgumentException("Emergency not found: " + emergencyCode));
        
        req.setStatus("Resolved");
        emergencyRequestRepository.save(req);

        // Release vehicle and reset telemetry coordinates to HQ (200, 150)
        if (req.getAssignedVehicleId() != null) {
            Vehicle veh = vehicleRepository.findByPlateNumberAndHospitalCode(req.getAssignedVehicleId(), hospitalCode)
                    .orElseThrow(() -> new IllegalArgumentException("Vehicle not found: " + req.getAssignedVehicleId()));
            veh.setStatus("Available");
            veh.setCurrentX(200.0);
            veh.setCurrentY(150.0);
            veh.setLatitude(18.5204);
            veh.setLongitude(73.8567);
            veh.setProgress(0.0);
            veh.setAssignedEmergencyCode(null);
            vehicleRepository.save(veh);
        }

        return ResponseEntity.ok(req);
    }

    @PutMapping("/registry/{plateNumber}/telemetry")
    public ResponseEntity<Vehicle> updateTelemetry(
            @PathVariable String plateNumber,
            @RequestParam Double currentX,
            @RequestParam Double currentY,
            @RequestParam(required = false) Double latitude,
            @RequestParam(required = false) Double longitude,
            @RequestParam Double progress,
            @RequestParam(required = false) String status,
            @RequestHeader("X-Hospital-Code") String hospitalCode) {
        
        Vehicle veh = vehicleRepository.findByPlateNumberAndHospitalCode(plateNumber, hospitalCode)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found: " + plateNumber));
        
        veh.setCurrentX(currentX);
        veh.setCurrentY(currentY);
        if (latitude != null) {
            veh.setLatitude(latitude);
        }
        if (longitude != null) {
            veh.setLongitude(longitude);
        }
        veh.setProgress(progress);
        if (status != null) {
            veh.setStatus(status);
        }
        
        return ResponseEntity.ok(vehicleRepository.save(veh));
    }

    @GetMapping("/trips")
    public ResponseEntity<List<TripRecord>> getTrips(@RequestHeader("X-Hospital-Code") String hospitalCode) {
        return ResponseEntity.ok(tripRecordRepository.findByHospitalCodeOrderByTripDateDesc(hospitalCode));
    }

    @PostMapping("/trips")
    public ResponseEntity<TripRecord> addTrip(
            @RequestBody TripRecord trip,
            @RequestHeader("X-Hospital-Code") String hospitalCode) {
        trip.setHospitalCode(hospitalCode);
        return ResponseEntity.ok(tripRecordRepository.save(trip));
    }

    @GetMapping("/maintenance")
    public ResponseEntity<List<MaintenanceLog>> getMaintenance(@RequestHeader("X-Hospital-Code") String hospitalCode) {
        return ResponseEntity.ok(maintenanceLogRepository.findByHospitalCodeOrderByServiceDateDesc(hospitalCode));
    }

    @PostMapping("/maintenance")
    public ResponseEntity<MaintenanceLog> addMaintenance(
            @RequestBody MaintenanceLog log,
            @RequestHeader("X-Hospital-Code") String hospitalCode) {
        log.setHospitalCode(hospitalCode);
        
        // Put vehicle under maintenance
        Vehicle veh = vehicleRepository.findByPlateNumberAndHospitalCode(log.getVehiclePlate(), hospitalCode)
                .orElse(null);
        if (veh != null) {
            veh.setStatus("Maintenance");
            vehicleRepository.save(veh);
        }

        return ResponseEntity.ok(maintenanceLogRepository.save(log));
    }
}
