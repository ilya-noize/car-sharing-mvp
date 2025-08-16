package com.noize.mvp.vehicle.model.entity;

import com.noize.mvp.vehicle.model.enums.DriveType;
import com.noize.mvp.vehicle.model.enums.FuelType;
import com.noize.mvp.vehicle.model.enums.TransmissionType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehicleCharacteristics extends VehicleEntity {

    @OneToMany(
            mappedBy = "vehicleCharacteristics",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<Vehicle> vehicle = new HashSet<>();

    @Column(nullable = false)
    private String engineVolume;

    @Column(nullable = false)
    private String power;

    @Enumerated(EnumType.STRING)
    private FuelType fuel;

    @Enumerated(EnumType.STRING)
    private DriveType drive;

    @Enumerated(EnumType.STRING)
    private TransmissionType transmission;

    @Column(nullable = false)
    private Integer fuelConsumption;
}
