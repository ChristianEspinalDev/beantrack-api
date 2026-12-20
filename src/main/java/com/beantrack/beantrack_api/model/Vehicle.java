package com.beantrack.beantrack_api.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String numberPlate;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    private String model;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VehicleType type;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal loadCapacityKg;

    @Column(nullable = false)
    private boolean active = true;

    public Vehicle(String numberPlate, String brand, String model, VehicleType type, BigDecimal loadCapacityKg) {

        this.numberPlate = numberPlate;
        this.brand = brand;
        this.model = model;
        this.type = type;
        this.loadCapacityKg = loadCapacityKg;

    }
}
