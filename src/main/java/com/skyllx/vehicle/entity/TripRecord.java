package com.skyllx.vehicle.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "trip_records")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TripRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "trip_date", nullable = false)
    private String tripDate;

    @Column(name = "vehicle_plate", nullable = false)
    private String vehiclePlate;

    @Column(name = "driver_name", nullable = false)
    private String driverName;

    @Column(nullable = false)
    private String origin;

    @Column(nullable = false)
    private String destination;

    @Column(nullable = false)
    private String purpose;

    @Column(name = "distance_km", nullable = false)
    private Double distanceKm;

    @Column(name = "fuel_used_l", nullable = false)
    private Double fuelUsedL;

    @Column(name = "hospital_code", nullable = false)
    private String hospitalCode;
}
