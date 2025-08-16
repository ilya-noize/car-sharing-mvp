package com.noize.mvp.vehicle.model.entity;

import com.noize.mvp.booking.model.entity.Booking;
import com.noize.mvp.customer.model.entity.Customer;
import com.noize.mvp.vehicle.model.enums.AvailabilityStatus;
import com.noize.mvp.vehicle.model.enums.BodyType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle extends VehicleEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_characteristic_id")
    private VehicleCharacteristics vehicleCharacteristics;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "favorite_vehicle_customer",
            joinColumns = @JoinColumn(name = "vehicle_id"),
            inverseJoinColumns = @JoinColumn(name = "customer_id")
    )
    private Set<Customer> favoriteCustomers = new HashSet<>();

    @OneToMany(
            mappedBy = "vehicle",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Booking> bookings = new ArrayList<>();

    @OneToMany(
            mappedBy = "vehicles",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<VehicleImage> images = new ArrayList<>();

    @Column(nullable = false, unique = true)
    private String vin;

    @Column(nullable = false, unique = true)
    private String chassisNumber;

    @Column(nullable = false, unique = true)
    private String stateNumber;

    @Column(nullable = false)
    private String productionName;

    @Column(nullable = false)
    private String modelName;

    @Column(nullable = false)
    private String productionYear;

    @Column(nullable = false)
    private String color;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private BodyType bodyType;

    @Column(nullable = false)
    private AvailabilityStatus availabilityStatus;

    @Column(nullable = false)
    private String currentLocation;

    @Column(nullable = false)
    private String vehicleClass;

}
