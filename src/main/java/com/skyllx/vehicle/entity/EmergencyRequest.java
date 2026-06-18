package com.skyllx.vehicle.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "emergency_requests", uniqueConstraints = {
    @UniqueConstraint(name = "uq_emergency_requests_code_hospital", columnNames = {"emergency_code", "hospital_code"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmergencyRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "emergency_code", nullable = false)
    private String emergencyCode;

    @Column(nullable = false)
    private String timestamp;

    @Column(nullable = false)
    private String location;

    @Column(name = "patient_name", nullable = false)
    private String patientName;

    @Column(name = "condition_desc", nullable = false)
    private String conditionDesc;

    @Column(nullable = false)
    private String status;

    @Column(name = "assigned_vehicle_id")
    private String assignedVehicleId;

    @Column(name = "assigned_driver")
    private String assignedDriver;

    @Column(name = "hospital_code", nullable = false)
    private String hospitalCode;
}
