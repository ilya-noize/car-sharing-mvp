package com.noize.mvp.vehicle.service;

import com.noize.mvp.exception.NotFoundException;
import com.noize.mvp.vehicle.model.entity.Vehicle;
import com.noize.mvp.vehicle.model.entity.VehicleCharacteristics;
import com.noize.mvp.vehicle.repository.VehicleCharacteristicsRepository;
import com.noize.mvp.vehicle.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {
    private static final String NO_SUCH_VEHICLE_WITH_ID = "No such vehicle with id:";
    private final VehicleRepository vehicleRepository;
    private final VehicleCharacteristicsRepository vehicleCharacteristicsRepository;

    @Override
    public List<Vehicle> getAllVehicles() {
        List<Vehicle> vehicles = vehicleRepository.findAll();
        if (vehicles.isEmpty()) {
            return List.of();
        }
        return vehicles;
    }

    @Override
    public Vehicle getVehicleById(Long id) {
        Optional<Vehicle> optionalVehicle = vehicleRepository.findById(id);
        if (optionalVehicle.isPresent()) {
            return optionalVehicle.get();
        } else {
            invalidId(id);
            return null;
        }
    }

    @Override
    public Vehicle createVehicle(Vehicle vehicle) {
        Long id = vehicle.getVehicleCharacteristics().getId();
        if (id == null) {
            VehicleCharacteristics vehicleCharacteristics = vehicleCharacteristicsRepository.save(vehicle.getVehicleCharacteristics());
            vehicle.setVehicleCharacteristics(vehicleCharacteristics);
        } else {
            validateVehicleCharacteristicsId(id);
        }
        return vehicleRepository.save(vehicle);
    }

    @Override
    public Vehicle updateVehicle(Long id, Vehicle vehicle) {
        validateId(id);
        return vehicleRepository.save(vehicle);
    }

    @Override
    public void deleteVehicle(Long id) {
        validateId(id);
        vehicleRepository.deleteById(id);
    }

    private void validateId(Long id) {
        if (!vehicleRepository.existsById(id)) {
            invalidId(id);
        }
    }

    private void validateVehicleCharacteristicsId(Long id) {
        if (!vehicleCharacteristicsRepository.existsById(id)) {
            StringBuilder error = new StringBuilder("No such vehicle characteristics with id:");
            log.error(error.append(id).toString());
            throw new NotFoundException(error.append(id).toString());
        }
    }

    private static void invalidId(Long id) {
        log.error(NO_SUCH_VEHICLE_WITH_ID + "{}", id);
        throw new NotFoundException(NO_SUCH_VEHICLE_WITH_ID + id);
    }
}
