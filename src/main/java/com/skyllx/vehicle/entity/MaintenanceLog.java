package com.skyllx.vehicle.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "maintenance_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaintenanceLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "vehicle_plate", nullable = false)
    private String vehiclePlate;

    @Column(name = "service_date", nullable = false)
    private String serviceDate;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private Double cost;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "hospital_code", nullable = false)
    private String hospitalCode;
}
