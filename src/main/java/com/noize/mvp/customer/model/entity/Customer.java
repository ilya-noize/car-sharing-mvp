package com.noize.mvp.customer.model.entity;

import com.noize.mvp.booking.model.entity.Booking;
import com.noize.mvp.vehicle.model.entity.Vehicle;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "customer")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Customer extends CustomerEntity {

    @Column(unique = true)
    private String firstName;

    @Column(unique = true)
    private String lastName;

    @Column(unique = true)
    private LocalDate birthdate;

    @Column(unique = true)
    private String phoneNumber;

    @Column(unique = true)
    private String email;

    private String address;

    @Column(unique = true)
    private String citizenship;

    @Column(unique = true)
    private String languageCommunication;

    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    private Set<Booking> bookings;

    @ManyToMany(mappedBy = "favoriteCustomers", fetch = FetchType.LAZY)
    private Set<Vehicle> favoriteVehicles;

    @OneToMany(mappedBy = "owner", fetch = FetchType.LAZY)
    private Set<CustomerDocument> documents;

}
