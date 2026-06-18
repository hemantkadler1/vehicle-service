package com.skyllx.vehicle.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "drivers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "license_number", nullable = false, unique = true)
    private String licenseNumber;

    @Column(name = "license_validity", nullable = false)
    private String licenseValidity;

    @Column(nullable = false)
    private String shift;

    @Column(nullable = false)
    private String contact;

    @Column(nullable = false)
    private String status;

    @Column(name = "hospital_code", nullable = false)
    private String hospitalCode;
}
