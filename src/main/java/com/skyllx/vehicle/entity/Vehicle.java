package com.skyllx.vehicle.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vehicles", uniqueConstraints = {
    @UniqueConstraint(name = "uq_vehicles_plate_hospital", columnNames = {"plate_number", "hospital_code"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "plate_number", nullable = false)
    private String plateNumber;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private String model;

    @Column(name = "driver_name", nullable = false)
    private String driverName;

    @Column(nullable = false)
    private String status;

    @Column(name = "insurance_expiry", nullable = false)
    private String insuranceExpiry;

    @Column(name = "puc_expiry", nullable = false)
    private String pucExpiry;

    @Column(name = "current_x", nullable = false)
    private Double currentX = 200.0;

    @Column(name = "current_y", nullable = false)
    private Double currentY = 150.0;

    @Column(name = "latitude", nullable = false)
    private Double latitude = 18.5204;

    @Column(name = "longitude", nullable = false)
    private Double longitude = 73.8567;

    @Column(nullable = false)
    private Double progress = 0.0;

    @Column(name = "assigned_emergency_code")
    private String assignedEmergencyCode;

    @Column(name = "hospital_code", nullable = false)
    private String hospitalCode;
}
