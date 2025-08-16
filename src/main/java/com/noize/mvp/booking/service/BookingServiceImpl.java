package com.noize.mvp.booking.service;

import com.noize.mvp.booking.exception.BookingStatusException;
import com.noize.mvp.booking.model.entity.Booking;
import com.noize.mvp.booking.model.enums.BookingStatus;
import com.noize.mvp.booking.repository.BookingRepository;
import com.noize.mvp.booking.service.validator.BookingValidator;
import com.noize.mvp.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;

import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepository;
    private final BookingValidator bookingValidator;

    @Override
    public Booking save(Booking booking) {
        Errors errors = new BeanPropertyBindingResult(booking, "booking");
        bookingValidator.validate(booking, errors);
        booking.setStatus(BookingStatus.PENDING);

        return bookingRepository.save(booking);
    }

    @Override
    public Booking update(Long id, Booking booking) {
        if (bookingRepository.existsById(id)) {
            log.error("No such Booking with id:{}", id);
            throw new NotFoundException("No such Booking with id:" + id);
        }
        Long bookingId = booking.getId();
        if (!id.equals(bookingId)) {
            String message = String.format("The booking IDs (ID1:%s <> ID2:%s) are not equal", id, bookingId);
            log.error(message);
            throw new NotFoundException(message);
        }
        Errors errors = new BeanPropertyBindingResult(booking, "booking");
        bookingValidator.validate(booking, errors);
        return bookingRepository.save(booking);
    }

    @Override
    public Map<String, String> confirm(Long id) {
        Booking booking = getById(id);
        BookingStatus status = booking.getStatus();
        if (status.equals(BookingStatus.CONFIRMED)) {
            throw new BookingStatusException("The booking with the ID:" + id + " has already been CONFIRMED");
        }
        if (status.equals(BookingStatus.COMPLETED)) {
            throw new BookingStatusException("The booking with the ID:" + id + " has already been COMPLETED");
        }
        booking.setStatus(BookingStatus.CONFIRMED);
        bookingRepository.save(booking);
        return Map.of(String.valueOf(id), "CONFIRMED");
    }

    @Override
    public Map<String, String> cancel(Long id) {
        Booking booking = getById(id);
        BookingStatus status = booking.getStatus();
        if (status.equals(BookingStatus.CANCELLED)) {
            throw new BookingStatusException("The booking with the ID:" + id + " has already been CANCELLED");
        }
        if (status.equals(BookingStatus.COMPLETED)) {
            throw new BookingStatusException("The booking with the ID:" + id + " has already been COMPLETED");
        }
        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);
        return Map.of(String.valueOf(id), "CONFIRMED");
    }

    @Override
    public Booking getById(Long id) {
        return bookingRepository.findById(id).orElseThrow(() -> {
                    log.error("No such Booking with id:{}", id);
                    return new NotFoundException("No such Booking with id:" + id);
                }
        );
    }
}
