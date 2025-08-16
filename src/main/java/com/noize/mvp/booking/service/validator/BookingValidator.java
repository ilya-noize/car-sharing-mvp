package com.noize.mvp.booking.service.validator;


import com.noize.mvp.booking.model.entity.AdditionalService;
import com.noize.mvp.booking.model.entity.Booking;
import com.noize.mvp.booking.repository.AdditionalServiceRepository;
import com.noize.mvp.customer.model.enums.DocumentTypeName;
import com.noize.mvp.customer.repository.CustomerRepository;
import com.noize.mvp.vehicle.model.enums.AvailabilityStatus;
import com.noize.mvp.vehicle.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class BookingValidator implements Validator {
    private static final String NOT_EXISTS = "not exists";
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private final AdditionalServiceRepository additionalServiceRepository;

    @Override
    public boolean supports(Class<?> clazz) {
        return Booking.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        final Booking booking = (Booking) target;

        Long customerId = booking.getCustomer().getId();
        customerValidate(errors, customerId, booking);

        Long vehicleId = booking.getVehicle().getId();
        vehicleValidate(errors, vehicleId);

        List<AdditionalService> additionalServices = booking.getAdditionalServices();
        additionalServicesValidate(errors, additionalServices);

        bookingValidate(errors, booking);
    }

    private void customerValidate(Errors errors, Long customerId, Booking booking) {
        if (!customerRepository.existsById(customerId)) {
            errors.rejectValue("Customer.id", NOT_EXISTS);
        }
        if (!customerRepository.existsByIdAndBookings_Id(customerId, booking.getId())) {
            errors.rejectValue("Customer.id", "booking.invalid");
        }
        if(!customerRepository.existsByIdAndDocuments_TypeAndDocuments_IsValid(customerId, DocumentTypeName.DRIVING_LICENSE, true)) {
            errors.rejectValue("Customer.Driving_license", "valid.overdue");
        }
    }

    private void vehicleValidate(Errors errors, Long vehicleId) {
        if (!vehicleRepository.existsById(vehicleId)) {
            errors.rejectValue("Vehicle.id", NOT_EXISTS);
        }
        if (!vehicleRepository.existsByIdAndAvailabilityStatus(vehicleId, AvailabilityStatus.AVAILABLE)) {
            errors.rejectValue("Vehicle.availabilityStatus", "status.invalid");
        }
    }

    private void additionalServicesValidate(Errors errors, List<AdditionalService> additionalServices) {
        if (!additionalServices.isEmpty()) {
            additionalServices.forEach(additionalService -> {
                Long id = additionalService.getId();
                if (!additionalServiceRepository.existsById(id)) {
                    errors.rejectValue("AdditionalServices.id", NOT_EXISTS);
                }
            });
        }
    }

    private void bookingValidate(Errors errors, Booking booking) {
        LocalDateTime startRent = booking.getStartTime();
        LocalDateTime endRent = booking.getEndTime();
        if (startRent.isAfter(endRent)) {
            errors.rejectValue("endTime","date.invalid");
        }

    }
}
