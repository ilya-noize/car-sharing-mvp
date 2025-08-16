package com.noize.mvp.vehicle.repository;

import com.noize.mvp.vehicle.model.entity.Vehicle;
import com.noize.mvp.vehicle.model.enums.AvailabilityStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    boolean existsByIdAndAvailabilityStatus(Long id, AvailabilityStatus availabilityStatus);
}
