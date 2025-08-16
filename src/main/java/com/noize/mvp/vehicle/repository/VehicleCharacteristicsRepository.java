package com.noize.mvp.vehicle.repository;

import com.noize.mvp.vehicle.model.entity.VehicleCharacteristics;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleCharacteristicsRepository extends JpaRepository<VehicleCharacteristics, Long> {
}
